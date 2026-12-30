# Przenosi światy, ustawienia i inne rzeczy gracza z Valhelsii 5 do tej paczki.
# Uruchamiaj przez Przenies-z-Valhelsii-5.bat. Starej instancji skrypt niczego nie zmienia, tylko z niej czyta.
# Działa w Windows PowerShell 5.1, dlatego plik musi mieć kodowanie UTF-8 z BOM.
param(
    [string]$Zrodlo,          # folder starej instancji, z pominięciem pytania
    [string]$Cel,             # folder gry tej paczki, domyślnie folder nad skryptem
    [switch]$Probnie,         # tylko pokazuje, co by zrobił
    [switch]$BezPytan         # przyjmuje domyślne odpowiedzi
)
Set-StrictMode -Version 2
$ErrorActionPreference = 'Stop'
$ProgressPreference = 'SilentlyContinue'
Add-Type -AssemblyName System.IO.Compression.FileSystem

$Utf8 = New-Object System.Text.UTF8Encoding($false)
$Ordinal = [StringComparer]::Ordinal
$NaWindows = [Environment]::OSVersion.Platform -eq 'Win32NT'
$Raport = New-Object System.Collections.Generic.List[string]
$Uwagi = New-Object System.Collections.Generic.List[string]

function Pisz([string]$Tekst, [string]$Kolor = 'Gray') {
    Write-Host $Tekst -ForegroundColor $Kolor
    $Raport.Add($Tekst)
}
function Uwaga([string]$Tekst) { $Uwagi.Add($Tekst) }
function Zapytaj([string]$Pytanie, [bool]$Domyslnie) {
    if ($BezPytan) { return $Domyslnie }
    $opcje = if ($Domyslnie) { '[T/n]' } else { '[t/N]' }
    while ($true) {
        $odp = (Wczytaj "$Pytanie $opcje").ToLowerInvariant()
        if ($odp -eq '') { return $Domyslnie }
        if ($odp -in 't', 'tak', 'y') { return $true }
        if ($odp -in 'n', 'nie') { return $false }
    }
}
function Wczytaj([string]$Pytanie) { ([string](Read-Host $Pytanie)).Trim() }
function Zlacz([string]$A, [string]$B) { [IO.Path]::Combine($A, $B.Replace('/', [IO.Path]::DirectorySeparatorChar)) }
function Jest-Plik([string]$P) { [IO.File]::Exists($P) }
function Jest-Folder([string]$P) { [IO.Directory]::Exists($P) }
function Podfoldery([string]$P) { if (Jest-Folder $P) { @(Get-ChildItem -LiteralPath $P -Directory -Force) } else { @() } }
function Pliki([string]$P) { if (Jest-Folder $P) { @(Get-ChildItem -LiteralPath $P -File -Force) } else { @() } }
function Czytaj([string]$P) { [IO.File]::ReadAllText($P, $Utf8) }
function Linie([string]$P) { , @((Czytaj $P) -split "`r?`n") }
function Rozmiar([string]$P) {
    $suma = [long]0
    Get-ChildItem -LiteralPath $P -Recurse -File -Force -ErrorAction SilentlyContinue | ForEach-Object { $suma += $_.Length }
    $suma
}
function Ladnie([long]$Bajty) {
    if ($Bajty -ge 1GB) { '{0:N1} GB' -f ($Bajty / 1GB) } else { '{0:N0} MB' -f [Math]::Ceiling($Bajty / 1MB) }
}

# --- Zapis: każdy plik, który już jest w paczce, trafia najpierw do kopii ---

function Zachowaj([string]$Wzgledna) {
    $z = Zlacz $Cel $Wzgledna
    $do = Zlacz $Kopia $Wzgledna
    if ($Probnie) { return }
    if ((Jest-Plik $z) -and -not (Jest-Plik $do)) {
        [void][IO.Directory]::CreateDirectory([IO.Path]::GetDirectoryName($do))
        [IO.File]::Copy($z, $do)
    } elseif (Jest-Folder $z) {
        Kopiuj-Folder $z $do
    }
}
function Zapisz([string]$Wzgledna, [string]$Tresc) {
    if ($Probnie) { return }
    Zachowaj $Wzgledna
    $do = Zlacz $Cel $Wzgledna
    [void][IO.Directory]::CreateDirectory([IO.Path]::GetDirectoryName($do))
    [IO.File]::WriteAllText($do, $Tresc, $Utf8)
}
function Kopiuj-Plik([string]$Z, [string]$Wzgledna) {
    if ($Probnie) { return }
    Zachowaj $Wzgledna
    $do = Zlacz $Cel $Wzgledna
    [void][IO.Directory]::CreateDirectory([IO.Path]::GetDirectoryName($do))
    [IO.File]::Copy($Z, $do, $true)
}
# Dodaje tylko pliki, których nie ma w folderze docelowym. Niczego nie nadpisuje.
function Kopiuj-Folder([string]$Z, [string]$Do) {
    if ($Probnie) { return }
    if ($NaWindows) {
        # robocopy radzi sobie ze ścieżkami dłuższymi niż 260 znaków. Kody poniżej 8 to sukces.
        & robocopy.exe $Z $Do /E /XC /XN /XO /XJ /R:2 /W:1 /XF session.lock /NFL /NDL /NJH /NJS /NP | Out-Null
        if ($LASTEXITCODE -ge 8) { throw "Nie udało się skopiować folderu $Z (robocopy $LASTEXITCODE)." }
        $global:LASTEXITCODE = 0
        return
    }
    [void][IO.Directory]::CreateDirectory($Do)
    foreach ($f in (Pliki $Z)) {
        $cel1 = [IO.Path]::Combine($Do, $f.Name)
        if ($f.Name -ne 'session.lock' -and -not (Jest-Plik $cel1)) { [IO.File]::Copy($f.FullName, $cel1) }
    }
    foreach ($d in (Podfoldery $Z)) { Kopiuj-Folder $d.FullName ([IO.Path]::Combine($Do, $d.Name)) }
}

# --- Szukanie instancji ---

function Folder-Gry([string]$P) {
    foreach ($n in '', 'minecraft', '.minecraft') {
        $g = if ($n) { [IO.Path]::Combine($P, $n) } else { $P }
        if ((Jest-Folder ([IO.Path]::Combine($g, 'mods'))) -and (Jest-Folder ([IO.Path]::Combine($g, 'config')))) { return $g }
    }
}
function Czy-Stara-Paczka([string]$Gra) {
    $mody = [IO.Path]::Combine($Gra, 'mods')
    (@(Get-ChildItem -LiteralPath $mody -Filter 'valhelsia_structures*1.19.2*' -Force).Count -gt 0) -and
    (@(Get-ChildItem -LiteralPath $mody -Filter 'dryguy_essentials*' -Force).Count -eq 0)
}
function Szukaj-Instancji {
    $foldery = New-Object System.Collections.Generic.List[string]
    # Instancja obok tej: ...\instances\<nazwa>\minecraft
    $rodzic = [IO.Path]::GetDirectoryName($Cel)
    if ($rodzic) {
        $foldery.Add($rodzic)
        $dziadek = [IO.Path]::GetDirectoryName($rodzic)
        if ($dziadek) { $foldery.Add($dziadek) }
    }
    if ($env:APPDATA) {
        foreach ($n in 'PrismLauncher', 'PolyMC') {
            $baza = [IO.Path]::Combine($env:APPDATA, $n)
            $foldery.Add([IO.Path]::Combine($baza, 'instances'))
            $cfg = [IO.Path]::Combine($baza, $n.ToLowerInvariant() + '.cfg')
            if (Jest-Plik $cfg) {
                $m = [regex]::Match((Czytaj $cfg), '(?m)^InstanceDir=(.+?)\r?$')
                if ($m.Success) { $foldery.Add([IO.Path]::Combine($baza, $m.Groups[1].Value.Trim('"').Replace('\\', '\'))) }
            }
        }
        foreach ($n in 'ModrinthApp\profiles', 'com.modrinth.theseus\profiles', 'ATLauncher\instances', 'gdlauncher_next\instances') {
            $foldery.Add([IO.Path]::Combine($env:APPDATA, $n))
        }
    }
    if ($env:USERPROFILE) {
        foreach ($n in 'curseforge\minecraft\Instances', 'Documents\curseforge\minecraft\Instances', 'Twitch\Minecraft\Instances') {
            $foldery.Add([IO.Path]::Combine($env:USERPROFILE, $n))
        }
    }
    $widziane = New-Object 'System.Collections.Generic.HashSet[string]' ([StringComparer]::OrdinalIgnoreCase)
    foreach ($f in $foldery) {
        if (-not (Jest-Folder $f)) { continue }
        foreach ($i in (Get-ChildItem -LiteralPath $f -Directory -Force -ErrorAction SilentlyContinue)) {
            $gra = Folder-Gry $i.FullName
            if (-not $gra -or $gra -eq $Cel -or -not $widziane.Add($gra)) { continue }
            if (-not (Czy-Stara-Paczka $gra)) { continue }
            $log = [IO.Path]::Combine($gra, 'logs/latest.log')
            [pscustomobject]@{
                Nazwa   = $i.Name
                Gra     = $gra
                Swiaty  = @(Swiaty-W $gra).Count
                Ostatnio = if (Jest-Plik $log) { [IO.File]::GetLastWriteTime($log) } else { [DateTime]::MinValue }
            }
        }
    }
}
function Swiaty-W([string]$Gra) {
    foreach ($d in (Podfoldery ([IO.Path]::Combine($Gra, 'saves')))) {
        if (Jest-Plik ([IO.Path]::Combine($d.FullName, 'level.dat'))) { $d }
    }
}
function Wskaz-Folder {
    if ($BezPytan -or -not $NaWindows) { return $null }
    Write-Host 'Wskaż folder starej instancji w oknie, które się otworzyło (może być za innymi oknami).' -ForegroundColor Yellow
    Add-Type -AssemblyName System.Windows.Forms
    $okno = New-Object System.Windows.Forms.FolderBrowserDialog
    $okno.Description = 'Wskaż folder instancji Valhelsia 5'
    $okno.ShowNewFolderButton = $false
    $wlasciciel = New-Object System.Windows.Forms.Form -Property @{ TopMost = $true }
    if ($okno.ShowDialog($wlasciciel) -eq 'OK') { return $okno.SelectedPath }
}
function Wybierz-Zrodlo {
    $lista = @(Szukaj-Instancji | Sort-Object Ostatnio -Descending)
    if ($BezPytan) { if ($lista.Count -eq 1) { return $lista[0].Gra } else { throw 'Podaj folder starej instancji w parametrze -Zrodlo.' } }
    if ($lista.Count -eq 0) {
        Write-Host 'Nie znalazłem na tym komputerze instancji Valhelsia 5.'
        return Wskaz-Folder
    }
    Write-Host 'Znalezione instancje Valhelsia 5:'
    for ($i = 0; $i -lt $lista.Count; $i++) {
        $kiedy = if ($lista[$i].Ostatnio -eq [DateTime]::MinValue) { 'nieuruchamiana' } else { 'ostatnio ' + $lista[$i].Ostatnio.ToString('yyyy-MM-dd') }
        Write-Host ('  {0}. {1}   (światy: {2}, {3})' -f ($i + 1), $lista[$i].Nazwa, $lista[$i].Swiaty, $kiedy) -ForegroundColor White
        Write-Host ('     {0}' -f $lista[$i].Gra) -ForegroundColor DarkGray
    }
    Write-Host '  0. inny folder'
    while ($true) {
        $odp = Wczytaj 'Z której przenieść? Wpisz numer (Enter = 1)'
        if ($odp -eq '') { $odp = '1' }
        $n = 0
        if ([int]::TryParse($odp, [ref]$n)) {
            if ($n -eq 0) { return Wskaz-Folder }
            if ($n -ge 1 -and $n -le $lista.Count) { return $lista[$n - 1].Gra }
        }
    }
}
function Gra-Dziala([string]$Gra) {
    foreach ($s in (Swiaty-W $Gra)) {
        $blokada = [IO.Path]::Combine($s.FullName, 'session.lock')
        if (-not (Jest-Plik $blokada)) { continue }
        try {
            $p = [IO.File]::Open($blokada, 'Open', 'Read', 'ReadWrite')
            try { [void]$p.ReadByte() } finally { $p.Dispose() }
        } catch { return $true }
    }
    if ($NaWindows) {
        $inst = [IO.Path]::GetDirectoryName($Gra)
        # Prism podaje w poleceniu ścieżkę do natives, CurseForge do folderu gry.
        foreach ($p in @(Get-CimInstance Win32_Process -Filter "Name LIKE 'java%'" -ErrorAction SilentlyContinue)) {
            if (-not $p.CommandLine) { continue }
            $polecenie = $p.CommandLine.Replace('/', '\')
            foreach ($f in $Gra, [IO.Path]::Combine($inst, 'natives')) {
                if ($polecenie.IndexOf($f, [StringComparison]::OrdinalIgnoreCase) -ge 0) { return $true }
            }
        }
    }
    $false
}

# --- Pliki ustawień ---

# Słownik "sekcja|klucz" -> @{ Nr; Przed; Wartosc }. Wartości na kilka linii pomija.
function Czytaj-Toml([string[]]$L) {
    $w = New-Object 'System.Collections.Generic.Dictionary[string,object]' ($Ordinal)
    $sekcja = ''
    for ($i = 0; $i -lt $L.Count; $i++) {
        $t = $L[$i].Trim()
        if ($t -eq '' -or $t[0] -eq '#') { continue }
        if ($t -match '^\[+([^\[\]=]+)\]+$') { $sekcja = $Matches[1].Trim(); continue }
        $m = [regex]::Match($L[$i], '^(\s*("[^"]*"|[^="\s][^=]*?)\s*=\s*)(.*?)\s*$')
        if (-not $m.Success) { continue }
        $wart = $m.Groups[3].Value
        if ($wart.StartsWith('[') -and -not $wart.EndsWith(']')) {
            while ($i -lt $L.Count - 1 -and -not $L[$i].Trim().EndsWith(']')) { $i++ }
            continue
        }
        $w["$sekcja|" + $m.Groups[2].Value.Trim('"')] = @{ Nr = $i; Przed = $m.Groups[1].Value; Wartosc = $wart }
    }
    , $w
}
function Rodzaj([string]$W) {
    if ($W -match '^(true|false)$') { 'logiczna' }
    elseif ($W -match '^[-+]?[0-9.][0-9.eE_+-]*$') { 'liczba' }
    elseif ($W.StartsWith('[')) { 'lista' }
    else { 'tekst' }
}
function Rowne([string]$A, [string]$B) {
    if ($A -ceq $B) { return $true }
    $x = 0.0; $y = 0.0
    $k = [Globalization.CultureInfo]::InvariantCulture
    [double]::TryParse($A, 'Float', $k, [ref]$x) -and [double]::TryParse($B, 'Float', $k, [ref]$y) -and $x -eq $y
}
function Wzorzec([string]$Grupa, [string]$Nazwa) {
    $g = $Domyslne.$Grupa
    if ($g.PSObject.Properties[$Nazwa]) { $g.PSObject.Properties[$Nazwa].Value }
}
function Na-Slownik($Obiekt) {
    $w = New-Object 'System.Collections.Generic.Dictionary[string,string]' ($Ordinal)
    foreach ($p in $Obiekt.PSObject.Properties) { $w[$p.Name] = [string]$p.Value }
    , $w
}
# Przenosi tylko wartości, które gracz zmienił względem Valhelsii 5 i które paczka nadal ma.
function Przenies-Toml([string]$Plik, $Wzor) {
    $stary = Zlacz $Zrodlo $Plik
    $nowy = Zlacz $Cel $Plik
    if (-not (Jest-Plik $stary) -or -not (Jest-Plik $nowy)) { return 0 }
    $byly = Czytaj-Toml (Linie $stary)
    $linie = Linie $nowy
    $sa = Czytaj-Toml $linie
    $dom = Na-Slownik $Wzor
    $ile = 0
    foreach ($k in $byly.Keys) {
        if (-not $dom.ContainsKey($k) -or -not $sa.ContainsKey($k)) { continue }
        $w = $byly[$k].Wartosc
        if ((Rowne $w $dom[$k]) -or (Rowne $w $sa[$k].Wartosc) -or (Rodzaj $w) -ne (Rodzaj $sa[$k].Wartosc)) { continue }
        $linie[$sa[$k].Nr] = $sa[$k].Przed + $w
        $ile++
    }
    if ($ile) { Zapisz $Plik ($linie -join "`r`n") }
    $ile
}
function Czytaj-Dwukropki([string[]]$L) {
    $w = New-Object 'System.Collections.Generic.Dictionary[string,string]' ($Ordinal)
    foreach ($x in $L) {
        $p = $x.IndexOf(':')
        if ($p -gt 0) { $w[$x.Substring(0, $p)] = $x.Substring($p + 1) }
    }
    , $w
}

# --- Lista serwerów (servers.dat, NBT bez kompresji) ---

function Nbt-Tekst([byte[]]$B, [ref]$P) {
    $n = $B[$P.Value] * 256 + $B[$P.Value + 1]
    $t = $Utf8.GetString($B, $P.Value + 2, $n)
    $P.Value += 2 + $n
    $t
}
function Nbt-Int([byte[]]$B, [ref]$P) {
    $n = ([int]$B[$P.Value] -shl 24) -bor ([int]$B[$P.Value + 1] -shl 16) -bor ([int]$B[$P.Value + 2] -shl 8) -bor [int]$B[$P.Value + 3]
    $P.Value += 4
    $n
}
function Nbt-Pomin([byte[]]$B, [ref]$P, [int]$Typ) {
    switch ($Typ) {
        1 { $P.Value += 1 }
        2 { $P.Value += 2 }
        { $_ -in 3, 5 } { $P.Value += 4 }
        { $_ -in 4, 6 } { $P.Value += 8 }
        7 { $n = Nbt-Int $B $P; $P.Value += $n }
        8 { [void](Nbt-Tekst $B $P) }
        9 {
            $t = $B[$P.Value]; $P.Value++
            $n = Nbt-Int $B $P
            for ($i = 0; $i -lt $n; $i++) { Nbt-Pomin $B $P $t }
        }
        10 {
            while ($true) {
                $t = $B[$P.Value]; $P.Value++
                if ($t -eq 0) { break }
                [void](Nbt-Tekst $B $P)
                Nbt-Pomin $B $P $t
            }
        }
        11 { $n = Nbt-Int $B $P; $P.Value += 4 * $n }
        12 { $n = Nbt-Int $B $P; $P.Value += 8 * $n }
        default { throw "Nieznany znacznik $Typ w servers.dat" }
    }
}
function Serwery-Z([string]$Plik) {
    $b = [IO.File]::ReadAllBytes($Plik)
    $p = 0
    if ($b[0] -ne 10) { throw 'servers.dat ma nieznany format' }
    $p = 1
    [void](Nbt-Tekst $b ([ref]$p))
    while ($b[$p] -ne 0) {
        $typ = $b[$p]; $p++
        $nazwa = Nbt-Tekst $b ([ref]$p)
        if ($typ -ne 9 -or $nazwa -cne 'servers') { Nbt-Pomin $b ([ref]$p) $typ; continue }
        $wTyp = $b[$p]; $p++
        $n = Nbt-Int $b ([ref]$p)
        if ($wTyp -ne 10) { return }
        for ($i = 0; $i -lt $n; $i++) {
            $start = $p
            $ip = ''; $ukryty = $false
            while ($true) {
                $t = $b[$p]; $p++
                if ($t -eq 0) { break }
                $k = Nbt-Tekst $b ([ref]$p)
                if ($t -eq 8 -and $k -ceq 'ip') { $ip = Nbt-Tekst $b ([ref]$p) }
                else {
                    if ($t -eq 1 -and $k -ceq 'hidden') { $ukryty = $b[$p] -ne 0 }
                    Nbt-Pomin $b ([ref]$p) $t
                }
            }
            $dane = New-Object byte[] ($p - $start)
            [Array]::Copy($b, $start, $dane, 0, $dane.Length)
            [pscustomobject]@{ Ip = $ip; Ukryty = $ukryty; Dane = $dane }
        }
    }
}
function Zapisz-Serwery($Lista, [string]$Wzgledna) {
    if ($Probnie) { return }
    Zachowaj $Wzgledna
    $m = New-Object IO.MemoryStream
    $m.Write([byte[]](10, 0, 0, 9, 0, 7), 0, 6)
    $m.Write($Utf8.GetBytes('servers'), 0, 7)
    $n = $Lista.Count
    $m.Write([byte[]](10, (($n -shr 24) -band 255), (($n -shr 16) -band 255), (($n -shr 8) -band 255), ($n -band 255)), 0, 5)
    foreach ($s in $Lista) { $m.Write($s.Dane, 0, $s.Dane.Length) }
    $m.WriteByte(0)
    [IO.File]::WriteAllBytes((Zlacz $Cel $Wzgledna), $m.ToArray())
}

# --- Kolejne kroki ---

function Krok-Swiaty {
    $swiaty = @(Swiaty-W $Zrodlo)
    if ($swiaty.Count -eq 0) { Pisz 'Światy: w starej instancji nie ma żadnego.'; return }
    $zrobione = New-Object System.Collections.Generic.List[object]
    foreach ($s in $swiaty) {
        $stan1 = $Stan.swiaty | Where-Object { $_.zrodlo -eq $s.FullName } | Select-Object -Last 1
        if ($stan1 -and (Jest-Folder (Zlacz $Cel ('saves/' + $stan1.cel)))) {
            Pisz "Świat `"$($s.Name)`": przeniesiony wcześniej jako `"$($stan1.cel)`", pomijam."
        } else {
            $zrobione.Add([pscustomobject]@{ Nazwa = $s.Name; Zrodlo = $s.FullName; Rozmiar = (Rozmiar $s.FullName) })
        }
    }
    if ($zrobione.Count -eq 0) { return }
    Write-Host ''
    Write-Host 'Światy do przeniesienia:'
    for ($i = 0; $i -lt $zrobione.Count; $i++) { Write-Host ('  {0}. {1} ({2})' -f ($i + 1), $zrobione[$i].Nazwa, (Ladnie $zrobione[$i].Rozmiar)) -ForegroundColor White }
    $wybrane = $zrobione.ToArray()
    if (-not $BezPytan) {
        while ($true) {
            $odp = Wczytaj 'Enter = wszystkie, numery po przecinku = tylko te, 0 = żaden'
            if ($odp -eq '') { break }
            $nr = @($odp -split '[,;\s]+' | Where-Object { $_ })
            if (@($nr | Where-Object { $_ -notmatch '^\d{1,4}$' -or [int]$_ -gt $zrobione.Count }).Count) { continue }
            $wybrane = @($nr | ForEach-Object { [int]$_ } | Where-Object { $_ -gt 0 } | Select-Object -Unique | ForEach-Object { $zrobione[$_ - 1] })
            break
        }
    }
    if ($wybrane.Count -eq 0) { Pisz 'Światy: nie wybrano żadnego.'; return }
    $suma = [long]0
    foreach ($s in $wybrane) { $suma += $s.Rozmiar }
    $wolne = (New-Object IO.DriveInfo ([IO.Path]::GetPathRoot($Cel))).AvailableFreeSpace
    if ($wolne -lt $suma + 1GB) { throw "Za mało miejsca na dysku: światy zajmują $(Ladnie $suma), a wolne jest $(Ladnie $wolne). Niczego jeszcze nie przeniosłem." }

    $tmp = Zlacz $Cel 'migracja/tmp'
    if (-not $Probnie) {
        if (Jest-Folder $tmp) { Remove-Item -LiteralPath $tmp -Recurse -Force }
        [void][IO.Directory]::CreateDirectory($tmp)
        [void][IO.Directory]::CreateDirectory((Zlacz $Cel 'saves'))
    }
    foreach ($s in $wybrane) {
        $nowa = $s.Nazwa
        for ($i = 1; Jest-Folder (Zlacz $Cel "saves/$nowa"); $i++) {
            $nowa = if ($i -eq 1) { "$($s.Nazwa) (stara paczka)" } else { "$($s.Nazwa) (stara paczka $i)" }
        }
        Write-Host "Kopiuję świat `"$($s.Nazwa)`" ($(Ladnie $s.Rozmiar))..."
        if (-not $Probnie) {
            # Najpierw do folderu tymczasowego, żeby przerwana kopia nie pokazała się w grze jako świat.
            Kopiuj-Folder $s.Zrodlo (Zlacz $tmp $nowa)
            if (-not (Jest-Plik (Zlacz $tmp "$nowa/level.dat"))) { throw "Kopia świata $($s.Nazwa) jest niepełna." }
            [IO.Directory]::Move((Zlacz $tmp $nowa), (Zlacz $Cel "saves/$nowa"))
            $Stan.swiaty = @($Stan.swiaty) + [pscustomobject]@{ zrodlo = $s.Zrodlo; nazwa = $s.Nazwa; cel = $nowa }
            Zapisz-Stan
        }
        $dopisek = if ($nowa -cne $s.Nazwa) { " jako `"$nowa`", bo świat o tej nazwie już tu był" } else { '' }
        Pisz "Świat `"$($s.Nazwa)`": przeniesiony$dopisek." 'Green'
        Mapa-Swiata $s.Nazwa $nowa
    }
    if (-not $Probnie) { Remove-Item -LiteralPath $tmp -Recurse -Force }
}

# Xaero trzyma mapę i punkty w folderze o nazwie świata, ze znakami zamienionymi na kody.
# Minimapa i mapa świata mają inne kody, a nowsze wersje zamieniają też nawiasy.
function Nazwy-Xaero([string]$Folder, [string]$Swiat) {
    $a = $Swiat.Replace('_', $(if ($Folder -match 'world-?map') { '^us^' } else { '%us%' }))
    $a.Replace('[', '%lb%').Replace(']', '%rb%')
    $a
    $Swiat
}
$FolderyXaero = @(
    @{ Stare = 'XaeroWaypoints'; Nowe = 'xaero/minimap' }, @{ Stare = 'XaeroWorldMap'; Nowe = 'xaero/world-map' },
    @{ Stare = 'xaero/minimap'; Nowe = 'xaero/minimap' }, @{ Stare = 'xaero/world-map'; Nowe = 'xaero/world-map' })
function Mapa-Swiata([string]$Stara, [string]$Nowa) {
    foreach ($x in $FolderyXaero) {
        $s = @(Nazwy-Xaero $x.Stare $Stara); $n = @(Nazwy-Xaero $x.Nowe $Nowa)
        for ($i = 0; $i -lt $s.Count; $i++) {
            $z = Zlacz $Zrodlo ($x.Stare + '/' + $s[$i])
            if (Jest-Folder $z) { Kopiuj-Folder $z (Zlacz $Cel ($x.Nowe + '/' + $n[$i])); break }
        }
    }
    # Wyciszone dźwięki i kotwice z Extreme Sound Muffler
    $z = Zlacz $Zrodlo "ESM/$Stara"
    if (Jest-Folder $z) { Kopiuj-Folder $z (Zlacz $Cel "ESM/$Nowa") }
}
function Krok-Mapy-Serwerow {
    $ile = @{}
    foreach ($x in $FolderyXaero) {
        foreach ($d in (Podfoldery (Zlacz $Zrodlo $x.Stare))) {
            if ($d.Name -notmatch '^(Multiplayer|Realms)_') { continue }
            Kopiuj-Folder $d.FullName (Zlacz $Cel ($x.Nowe + '/' + $d.Name))
            $ile[$d.Name] = 1
        }
    }
    $z = Zlacz $Zrodlo 'ESM/ServerWorld'
    if (Jest-Folder $z) { Kopiuj-Folder $z (Zlacz $Cel 'ESM/ServerWorld') }
    if ($ile.Count) { Pisz "Mapy i punkty Xaero z serwerów: $($ile.Count)." 'Green' }
}
function Krok-Foldery {
    foreach ($f in @(
            @('screenshots', 'Zrzuty ekranu'), @('schematics', 'Schematy Create'), @('blueprints', 'Plany budowli MineColonies'),
            @('music_sheets', 'Nuty z Music Maker'), @('config/quark_emotes', 'Własne gesty Quark'), @('map exports', 'Wyeksportowane mapy'))) {
        $z = Zlacz $Zrodlo $f[0]
        if (-not (Jest-Folder $z)) { continue }
        $do = Zlacz $Cel $f[0]
        $nowe = 0
        $dlugosc = $z.Length + 1
        foreach ($p in @(Get-ChildItem -LiteralPath $z -Recurse -File -Force -ErrorAction SilentlyContinue)) {
            if (-not (Jest-Plik ([IO.Path]::Combine($do, $p.FullName.Substring($dlugosc))))) { $nowe++ }
        }
        if ($nowe -eq 0) { continue }
        Kopiuj-Folder $z $do
        Pisz "$($f[1]), liczba plików: $nowe." 'Green'
    }
}
function Krok-Serwery {
    $z = Zlacz $Zrodlo 'servers.dat'
    if (-not (Jest-Plik $z)) { return }
    try {
        $stare = @(Serwery-Z $z)
        $sa = if (Jest-Plik (Zlacz $Cel 'servers.dat')) { @(Serwery-Z (Zlacz $Cel 'servers.dat')) } else { @() }
        $dodane = @($stare | Where-Object { $ip = $_.Ip; -not $_.Ukryty -and @($sa | Where-Object { $_.Ip -eq $ip }).Count -eq 0 })
        if ($dodane.Count -eq 0) { return }
        Zapisz-Serwery (@($sa) + $dodane) 'servers.dat'
        Pisz "Lista serwerów: dodane $($dodane.Count)." 'Green'
        Uwaga 'Na serwer ze starą paczką wejdziesz tylko starą instancją. Ta paczka działa z serwerem tej paczki.'
    } catch { Uwaga "Lista serwerów nie została przeniesiona: $($_.Exception.Message)" }
}
function Krok-Paczki-Zasobow {
    $stare = Zlacz $Zrodlo 'resourcepacks'
    if (-not (Jest-Folder $stare)) { return @() }
    $wlasne = @()
    foreach ($p in @(Get-ChildItem -LiteralPath $stare -Force)) {
        if ($p.Name -in $Domyslne.paczkiZasobow -or $p.Name -like '*.txt') { continue }
        if (-not $p.PSIsContainer -and $p.Extension -ne '.zip') { continue }
        $wlasne += $p.Name
        $do = 'resourcepacks/' + $p.Name
        if ((Jest-Plik (Zlacz $Cel $do)) -or (Jest-Folder (Zlacz $Cel $do))) { continue }
        if ($p.PSIsContainer) { Kopiuj-Folder $p.FullName (Zlacz $Cel $do) } else { Kopiuj-Plik $p.FullName $do }
        Pisz "Paczka zasobów: $($p.Name)." 'Green'
    }
    $wlasne
}
function Krok-Opcje([string[]]$Paczki) {
    $plik = Zlacz $Zrodlo 'options.txt'
    if (-not (Jest-Plik $plik)) { return }
    $byly = Czytaj-Dwukropki (Linie $plik)
    $dom = Na-Slownik $Domyslne.opcje
    $linie = Linie (Zlacz $Cel 'options.txt')
    $pomijane = 'version', 'lastServer', 'resourcePacks', 'incompatibleResourcePacks'
    $opcje = 0; $klawisze = 0
    for ($i = 0; $i -lt $linie.Count; $i++) {
        $p = $linie[$i].IndexOf(':')
        if ($p -lt 1) { continue }
        $k = $linie[$i].Substring(0, $p); $w = $linie[$i].Substring($p + 1)
        if (-not $byly.ContainsKey($k)) { continue }
        $b = $byly[$k]
        if ($k -in 'resourcePacks', 'incompatibleResourcePacks') {
            # Paczka zostaje przy swojej liście, a włączone paczki gracza trafiają na jej koniec, czyli na wierzch.
            try {
                $sa = @(ConvertFrom-Json $w | ForEach-Object { $_ })
                $dodaj = @(ConvertFrom-Json $b | ForEach-Object { $_ } | Where-Object { $_ -like 'file/*' -and $_.Substring(5) -in $Paczki -and $_ -notin $sa })
                if ($dodaj.Count) { $linie[$i] = "${k}:" + (ConvertTo-Json -Compress -InputObject @($sa + $dodaj)) }
            } catch { Uwaga 'Nie udało się włączyć Twoich paczek zasobów. Włącz je w grze: Options, Resource Packs.' }
            continue
        }
        if ($k -in $pomijane) { continue }
        if ($k.StartsWith('key_')) {
            $b = $b -replace ':NONE$', ''; $w = $w -replace ':NONE$', ''
        }
        if (-not $dom.ContainsKey($k) -and $k.StartsWith('key_')) { continue }
        if (($dom.ContainsKey($k) -and (Rowne $b $dom[$k])) -or (Rowne $b $w)) { continue }
        $linie[$i] = "${k}:$b"
        if ($k.StartsWith('key_')) { $klawisze++ } else { $opcje++ }
    }
    Zapisz 'options.txt' ($linie -join "`r`n")
    Pisz "Ustawienia gry: $opcje, klawisze: $klawisze (tylko te, które były zmienione)." 'Green'
}
function Krok-Ustawienia-Modow {
    $zmian = 0; $plikow = 0
    foreach ($p in $Domyslne.toml.PSObject.Properties) {
        try { $n = Przenies-Toml $p.Name $p.Value } catch { Uwaga "Pominięte ustawienia $($p.Name): $($_.Exception.Message)"; continue }
        if ($n) { $zmian += $n; $plikow++ }
    }
    # Pliki, których nie da się łączyć po kluczach, idą w całości, o ile gracz je zmienił.
    foreach ($p in $Domyslne.pliki.PSObject.Properties) {
        $z = Zlacz $Zrodlo $p.Name
        if (-not (Jest-Plik $z)) { continue }
        if ((Skrot-Tresci $z) -eq $p.Value) { continue }
        if ((Jest-Plik (Zlacz $Cel $p.Name)) -and (Skrot-Tresci $z) -eq (Skrot-Tresci (Zlacz $Cel $p.Name))) { continue }
        Kopiuj-Plik $z $p.Name
        $zmian++; $plikow++
    }
    # Xaero przerabia stary plik ustawień tylko wtedy, gdy nie ma jeszcze swojego folderu w config/xaero.
    foreach ($x in @(@('config/xaerominimap.txt', 'config/xaero/minimap', 'config/xaerohud.txt'), @('config/xaeroworldmap.txt', 'config/xaero/world-map', $null))) {
        $n = 0
        $nowyFormat = Jest-Folder (Zlacz $Zrodlo $x[1])
        if ($nowyFormat) { $n = 1 }
        elseif (Jest-Plik (Zlacz $Zrodlo $x[0])) {
            $dom = Na-Slownik $Domyslne.dwukropki.PSObject.Properties[$x[0]].Value
            $byly = Czytaj-Dwukropki (Linie (Zlacz $Zrodlo $x[0]))
            $n = @($byly.Keys | Where-Object { $dom.ContainsKey($_) -and -not (Rowne $byly[$_] $dom[$_]) }).Count
        }
        if (-not $n) { continue }
        $zmian += $n; $plikow++
        if ($Probnie) { continue }
        foreach ($u in $x[1], $x[2]) {
            if (-not $u) { continue }
            $c = Zlacz $Cel $u
            if ((Jest-Folder $c) -or (Jest-Plik $c)) { Zachowaj $u; Remove-Item -LiteralPath $c -Recurse -Force }
        }
        if ($nowyFormat) {
            Kopiuj-Folder (Zlacz $Zrodlo $x[1]) (Zlacz $Cel $x[1])
            if ($x[2] -and (Jest-Plik (Zlacz $Zrodlo $x[2]))) { Kopiuj-Plik (Zlacz $Zrodlo $x[2]) $x[2] }
        } else { Kopiuj-Plik (Zlacz $Zrodlo $x[0]) $x[0] }
    }
    Pisz "Ustawienia modów: $zmian, w plikach: $plikow." 'Green'
    foreach ($f in 'patchouli_data.json', 'hotbar.nbt', 'cherishedworlds-favorites.dat', 'ESM/soundsMuffled.dat', 'emi.json') {
        $z = Zlacz $Zrodlo $f; $c = Zlacz $Cel $f
        if (-not (Jest-Plik $z)) { continue }
        # Świeże pliki, które gra sama tworzy przy pierwszym starcie, są prawie puste.
        if ((Jest-Plik $c) -and (New-Object IO.FileInfo $c).Length -gt 2048) { continue }
        if ((New-Object IO.FileInfo $z).Length -le 2) { continue }
        Kopiuj-Plik $z $f
    }
}
function Skrot-Tresci([string]$P) {
    $sha = [Security.Cryptography.SHA256]::Create()
    try { [BitConverter]::ToString($sha.ComputeHash($Utf8.GetBytes(((Czytaj $P) -replace '\s', '')))).Replace('-', '').ToLowerInvariant() } finally { $sha.Dispose() }
}
function Mod-Z-Jara([string]$P) {
    try {
        $zip = [IO.Compression.ZipFile]::OpenRead($P)
        try {
            $w = $zip.GetEntry('META-INF/mods.toml')
            if (-not $w) { return }
            $r = New-Object IO.StreamReader($w.Open(), $Utf8)
            try { $t = $r.ReadToEnd() } finally { $r.Dispose() }
            $m = [regex]::Match($t, '(?ms)^\s*\[\[mods\]\].*?^\s*modId\s*=\s*["'']([^"'']+)')
            if ($m.Success) { $m.Groups[1].Value }
        } finally { $zip.Dispose() }
    } catch { }
}
function Krok-Wlasne-Mody {
    $nowe = @(Pliki (Zlacz $Cel 'mods') | Where-Object { $_.Extension -eq '.jar' } | ForEach-Object { Mod-Z-Jara $_.FullName })
    $obce = @(foreach ($j in (Pliki (Zlacz $Zrodlo 'mods') | Where-Object { $_.Extension -eq '.jar' })) {
            $id = Mod-Z-Jara $j.FullName
            if ($id -and $id -notin $Domyslne.mody -and $id -notin $nowe) { $j.Name }
        })
    if ($obce.Count) {
        Uwaga ("Te mody były dodane do starej instancji i nie są przenoszone. Jeśli świat ich używa, ich bloki i przedmioty znikną przy pierwszym wejściu. Zapytaj najpierw o nie autora paczki:`r`n    " + ($obce -join "`r`n    "))
    }
    $shadery = @(Get-ChildItem -LiteralPath (Zlacz $Zrodlo '.') -Force | Where-Object { $_.Name -eq 'shaderpacks' } | ForEach-Object { Get-ChildItem -LiteralPath $_.FullName -Force } |
            Where-Object { $_.Extension -ne '.txt' -and $_.Name -notin $Domyslne.shadery })
    if ($shadery.Count) { Uwaga 'Shadery nie są przenoszone, bo ta paczka ich nie obsługuje.' }
}
function Zapisz-Stan {
    if ($Probnie) { return }
    [IO.File]::WriteAllText($PlikStanu, (ConvertTo-Json -Depth 5 -InputObject $Stan), $Utf8)
}

# --- Start ---

$kod = 0
$Kopia = $null
try {
    if (-not $Cel) { $Cel = [IO.Path]::GetDirectoryName($PSScriptRoot) }
    $Cel = [IO.Path]::GetFullPath($Cel).TrimEnd('\', '/')
    $Domyslne = ConvertFrom-Json (Czytaj ([IO.Path]::Combine($PSScriptRoot, 'ustawienia-5.3.0.json')))
    $teraz = Get-Date -Format 'yyyy-MM-dd_HH-mm-ss'
    $Kopia = Zlacz $Cel "migracja/kopie/$teraz"
    $PlikStanu = Zlacz $Cel 'migracja/stan.json'

    Write-Host ''
    Write-Host '=== Przenoszenie z Valhelsii 5 ===' -ForegroundColor Cyan
    Write-Host 'Skrypt kopiuje światy, mapy, zrzuty ekranu, serwery i Twoje ustawienia.'
    Write-Host 'Stara instancja zostaje bez zmian.'
    if ($Probnie) { Write-Host 'Tryb próbny: niczego nie zapisuję.' -ForegroundColor Yellow }
    Write-Host ''

    if (@(Get-ChildItem -Path ([Management.Automation.WildcardPattern]::Escape((Zlacz $Cel 'mods'))) -Filter 'dryguy_essentials*' -ErrorAction SilentlyContinue).Count -eq 0) {
        throw "To nie jest folder tej paczki: $Cel"
    }
    if (-not (Jest-Plik (Zlacz $Cel 'options.txt')) -or -not (Jest-Folder (Zlacz $Cel 'config/xaero'))) {
        throw 'Najpierw uruchom raz nową paczkę, poczekaj na menu główne i zamknij grę. Potem uruchom ten skrypt ponownie.'
    }
    if (-not $Zrodlo) { $Zrodlo = Wybierz-Zrodlo }
    if (-not $Zrodlo) { throw 'Nie wybrano starej instancji.' }
    $podane = $Zrodlo
    $Zrodlo = Folder-Gry ([IO.Path]::GetFullPath($Zrodlo).TrimEnd('\', '/'))
    if (-not $Zrodlo) { throw "W tym folderze nie ma instancji z modami: $podane" }
    if ($Zrodlo -eq $Cel) { throw 'To jest folder tej paczki, a nie starej instancji.' }
    if (-not (Czy-Stara-Paczka $Zrodlo)) {
        if (-not (Zapytaj 'Ta instancja nie wygląda na Valhelsię 5. Czy na pewno z niej przenieść?' $false)) { throw 'Przerwane.' }
    }
    while ((Gra-Dziala $Zrodlo) -or (Gra-Dziala $Cel)) {
        if ($BezPytan) { throw 'Zamknij grę i uruchom skrypt ponownie.' }
        [void](Read-Host 'Gra jest włączona. Zamknij ją i naciśnij Enter')
    }

    $Stan = [pscustomobject]@{ ustawienia = $null; swiaty = @() }
    if (Jest-Plik $PlikStanu) {
        $s = ConvertFrom-Json (Czytaj $PlikStanu)
        $Stan.ustawienia = $s.ustawienia
        $Stan.swiaty = @($s.swiaty)
    }
    Pisz "Z: $Zrodlo"
    Pisz "Do: $Cel"

    Krok-Swiaty
    Krok-Mapy-Serwerow
    Krok-Foldery
    Krok-Serwery
    $paczki = @(Krok-Paczki-Zasobow)
    if (-not $Stan.ustawienia -or (Zapytaj "Ustawienia były już przeniesione $($Stan.ustawienia). Przenieść je jeszcze raz?" $false)) {
        Krok-Opcje $paczki
        Krok-Ustawienia-Modow
        $Stan.ustawienia = $teraz
        Zapisz-Stan
    } else { Pisz 'Ustawienia: przeniesione wcześniej, pomijam.' }
    Krok-Wlasne-Mody

    if (@($Stan.swiaty).Count) {
        Uwaga 'Świata otwartego w tej paczce nie da się już bezpiecznie otworzyć w Valhelsii 5. Oryginał jest nadal w starej instancji.'
    }
    if ($Uwagi.Count) {
        Pisz ''
        Pisz 'Warto wiedzieć:' 'Yellow'
        foreach ($u in $Uwagi) { Pisz "- $u" 'Yellow' }
    }
    Pisz ''
    if ($Probnie) { Pisz 'To była próba. Niczego nie zapisałem.' 'Cyan' } else {
        Pisz 'Gotowe. Możesz uruchomić grę.' 'Cyan'
        if (Jest-Folder $Kopia) { Pisz "Poprzednie wersje zmienionych plików: $Kopia" }
    }
} catch {
    $kod = 1
    Pisz ''
    Pisz "BŁĄD: $($_.Exception.Message)" 'Red'
    if ($_.InvocationInfo -and $_.Exception -isnot [Management.Automation.RuntimeException]) { $Raport.Add($_.InvocationInfo.PositionMessage) }
    $Raport.Add($_.ScriptStackTrace)
}
if (-not $Probnie -and $Cel -and (Jest-Folder (Zlacz $Cel 'migracja'))) {
    [IO.File]::WriteAllText((Zlacz $Cel 'migracja/raport.txt'), ($Raport -join "`r`n"), $Utf8)
}
exit $kod
