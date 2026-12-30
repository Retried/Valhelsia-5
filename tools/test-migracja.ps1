# Sprawdza migracja/przenies.ps1 na sztucznych instancjach w folderze tymczasowym.
# Uruchamiaj na Windowsie w Windows PowerShell 5.1: powershell -ExecutionPolicy Bypass -File tools\test-migracja.ps1
$ErrorActionPreference = 'Stop'
Add-Type -AssemblyName System.IO.Compression, System.IO.Compression.FileSystem
$u = New-Object Text.UTF8Encoding($false)
$repo = Split-Path $PSScriptRoot
$baza = Join-Path ([IO.Path]::GetTempPath()) "migracja test Żółw $PID"
$S = Join-Path $baza 'instances/Valhelsia 5 [stara]/minecraft'
$N = Join-Path $baza 'instances/Nowa & inna/minecraft'
$script:bledy = 0
function Plik($p, $t) { [void][IO.Directory]::CreateDirectory([IO.Path]::GetDirectoryName($p)); [IO.File]::WriteAllText($p, $t, $u) }
function Jar($p, $id) {
    [void][IO.Directory]::CreateDirectory([IO.Path]::GetDirectoryName($p))
    $z = [IO.Compression.ZipFile]::Open($p, 'Create')
    $w = New-Object IO.StreamWriter($z.CreateEntry('META-INF/mods.toml').Open())
    $w.Write("[[mods]]`nmodId=`"$id`"`n[[dependencies.$id]]`nmodId=`"forge`"`n"); $w.Dispose(); $z.Dispose()
}
function Serwery($p, $lista) {
    $m = New-Object IO.MemoryStream
    $txt = { param($s) $b = $u.GetBytes($s); $m.WriteByte([Math]::Floor($b.Length / 256)); $m.WriteByte($b.Length % 256); $m.Write($b, 0, $b.Length) }
    $m.WriteByte(10); & $txt ''; $m.WriteByte(9); & $txt 'servers'; $m.WriteByte(10); $m.Write([byte[]](0, 0, 0, $lista.Count), 0, 4)
    foreach ($s in $lista) { $m.WriteByte(8); & $txt 'name'; & $txt $s[0]; $m.WriteByte(8); & $txt 'ip'; & $txt $s[1]; $m.WriteByte(8); & $txt 'icon'; & $txt ('A' * 40000); $m.WriteByte(0) }
    $m.WriteByte(0); [IO.File]::WriteAllBytes($p, $m.ToArray())
}
function Spis($p) {
    $x = @{}
    foreach ($f in [IO.Directory]::GetFiles($p, '*', 'AllDirectories')) { $x[$f.Substring($p.Length + 1).Replace('\', '/')] = (Get-FileHash -LiteralPath $f).Hash }
    $x
}
function Roznice($a, $b) { @(@($a.Keys) + @($b.Keys) | Select-Object -Unique | Where-Object { $a[$_] -ne $b[$_] } | Sort-Object) }
function Ma($opis, $warunek) { if ($warunek) { Write-Host "ok    $opis" } else { Write-Host "BLAD  $opis" -ForegroundColor Red; $script:bledy++ } }
function Tresc($p) { [IO.File]::ReadAllText($p, $u) }
$powloka = (Get-Process -Id $PID).Path
function Migruj { & $powloka -NoProfile -ExecutionPolicy Bypass -File (Join-Path $N 'migracja/przenies.ps1') -BezPytan @args | Out-Host; $LASTEXITCODE }

try {
    $wzor = ConvertFrom-Json (Tresc (Join-Path $repo 'migracja/ustawienia-5.3.0.json'))
    # Stara instancja
    Jar "$S/mods/valhelsia_structures-forge-1.19.2-1.0.4.jar" 'valhelsia_structures'
    Jar "$S/mods/moj mod.jar" 'mojmod'
    foreach ($w in 'New World', 'Moj_swiat [1]', 'Żółw', 'Długi') { Plik "$S/saves/$w/level.dat" $w; Plik "$S/saves/$w/session.lock" 'x'; Plik "$S/saves/$w/region/r.0.0.mca" ('r' * 5000) }
    # Prawdziwe światy mają foldery o ścieżkach dłuższych niż 260 znaków
    $dlugi = "$S/saves/Długi/" + (@(1..9 | ForEach-Object { 'folder_o_dlugiej_nazwie_' + $_ }) -join '/')
    $dlugiCel = "$N/saves/Długi/" + (@(1..9 | ForEach-Object { 'folder_o_dlugiej_nazwie_' + $_ }) -join '/')
    $pre = if ([Environment]::OSVersion.Platform -eq 'Win32NT') { '\\?\' } else { '' }
    $sciezka = { param($p) if ($pre) { $pre + $p.Replace('/', '\') } else { $p } }
    if ($pre) { & cmd.exe /c "mkdir `"$(& $sciezka $dlugi)`"" }
    else { [void][IO.Directory]::CreateDirectory($dlugi) }
    & { param($p) if ($pre) { & cmd.exe /c "echo x> `"$p`"" } else { Plik $p 'x' } } (& $sciezka "$dlugi/plik.dat")
    [void][IO.Directory]::CreateDirectory("$S/saves/bez-swiata")
    Plik "$S/XaeroWaypoints/New World/dim%0/waypoints.txt" 'punkt'
    Plik "$S/XaeroWaypoints/Moj%us%swiat [1]/dim%0/waypoints.txt" 'punkt'
    Plik "$S/XaeroWaypoints/Multiplayer_1.2.3.4/dim%0/waypoints.txt" 'punkt'
    Plik "$S/XaeroWorldMap/Moj^us^swiat [1]/null/0_0.zip" 'mapa'
    Plik "$S/XaeroWorldMap/Multiplayer_1.2.3.4/null/0_0.zip" 'stara mapa'
    Plik "$S/screenshots/a.png" 'stary'; Plik "$S/screenshots/b.png" 'b'
    Plik "$S/schematics/uploaded/Igor/x.nbt" 's'
    Plik "$S/resourcepacks/Moja [paczka].zip" 'z'; Plik "$S/resourcepacks/Wylaczona.zip" 'z'; Plik "$S/resourcepacks/Valhelsia UI.zip" 'z'
    $w = $wzor.opcje
    Plik "$S/options.txt" (@('version:3120', 'fov:0.5', 'lang:pl_pl', "guiScale:$($w.guiScale)", "mipmapLevels:$($w.mipmapLevels)", 'lastServer:1.2.3.4',
            'resourcePacks:["vanilla","file/Valhelsia UI.zip","file/Moja [paczka].zip"]', 'incompatibleResourcePacks:["file/Moja [paczka].zip"]',
            'key_key.forward:key.keyboard.up', 'key_key.jump:key.keyboard.space', 'key_key.mekanism.mode:key.keyboard.k:CONTROL', 'key_key.jakis.mod:key.keyboard.p') -join "`r`n")
    Plik "$S/config/create-client.toml" "[client]`r`n`tignoreFabulousWarning = true`r`n`tnieznany = 5`r`n"
    $minimapa = $wzor.dwukropki.'config/xaerominimap.txt'
    Plik "$S/config/xaerominimap.txt" ((@($minimapa.PSObject.Properties | ForEach-Object { "$($_.Name):$($_.Value)" }) -join "`n") -replace '(?m)^northIsUp:.*|^lockNorth:.*', 'lockNorth:true')
    Serwery "$S/servers.dat" @(@('Dom Żółć', '1.2.3.4'), @('Drugi', 'b.pl:1'))
    # Nowa paczka po pierwszym uruchomieniu
    [void][IO.Directory]::CreateDirectory($N)
    Copy-Item -LiteralPath (Join-Path $repo 'migracja') -Destination $N -Recurse
    Jar "$N/mods/dryguy_essentials-1.0.0.jar" 'dryguy_essentials'
    Plik "$N/saves/New World/level.dat" 'inny swiat'
    Plik "$N/screenshots/a.png" 'nowy'
    Plik "$N/xaero/world-map/Multiplayer_1.2.3.4/null/0_0.zip" 'nowa mapa'
    Plik "$N/config/xaero/minimap/client.cfg" 'x'; Plik "$N/config/xaero/world-map/client.cfg" 'x'; Plik "$N/config/xaerohud.txt" 'x'
    Plik "$N/config/create-client.toml" "#komentarz`r`n[client]`r`n`t#opis`r`n`tignoreFabulousWarning = false`r`n`tnowy = 1`r`n"
    Plik "$N/config/xaerominimap.txt" "nowyKlucz:1`nlockNorth:false`n"
    Plik "$N/options.txt" (@('version:3120', 'fov:0.0', 'lang:en_us', 'guiScale:2', 'mipmapLevels:4', 'lastServer:', 'resourcePacks:["vanilla","file/Pack UI.zip"]', 'incompatibleResourcePacks:[]',
            'key_key.forward:key.keyboard.w', 'key_key.jump:key.keyboard.space', 'key_key.mekanism.mode:key.keyboard.n', 'key_key.nowy.mod:key.keyboard.p') -join "`r`n")
    Serwery "$N/servers.dat" @(, @('Nowy', '1.2.3.4'))

    $s0 = Spis $S; $n0 = Spis $N
    Ma 'tryb próbny kończy się bez błędu' ((Migruj -Probnie) -eq 0)
    Ma 'tryb próbny niczego nie zapisuje' ((Roznice $n0 (Spis $N)).Count -eq 0)
    Ma 'migracja kończy się bez błędu' ((Migruj) -eq 0)
    $n1 = Spis $N
    Ma 'stara instancja bez zmian' ((Roznice $s0 (Spis $S)).Count -eq 0)
    Ma 'świat o zajętej nazwie nie nadpisuje' ((Tresc "$N/saves/New World/level.dat") -eq 'inny swiat')
    Ma 'świat o zajętej nazwie jest obok' ((Tresc "$N/saves/New World (stara paczka)/level.dat") -eq 'New World')
    Ma 'świat z nawiasami i polskimi znakami' ([IO.File]::Exists("$N/saves/Moj_swiat [1]/region/r.0.0.mca") -and [IO.File]::Exists("$N/saves/Żółw/level.dat"))
    Ma 'bez session.lock' (-not [IO.File]::Exists("$N/saves/Żółw/session.lock"))
    $jest = if ($pre) { (& cmd.exe /c "if exist `"$(& $sciezka "$dlugiCel/plik.dat")`" echo tak") -eq 'tak' } else { [IO.File]::Exists("$dlugiCel/plik.dat") }
    Ma 'ścieżki dłuższe niż 260 znaków' $jest
    Ma 'folder bez level.dat pominięty' (-not [IO.Directory]::Exists("$N/saves/bez-swiata"))
    Ma 'punkty Xaero idą za nazwą świata' ([IO.File]::Exists("$N/xaero/minimap/New World (stara paczka)/dim%0/waypoints.txt") -and [IO.File]::Exists("$N/xaero/minimap/Moj%us%swiat [1]/dim%0/waypoints.txt"))
    Ma 'mapa świata' ([IO.File]::Exists("$N/xaero/world-map/Moj^us^swiat [1]/null/0_0.zip"))
    Ma 'mapa serwera nie nadpisuje nowszej' ((Tresc "$N/xaero/world-map/Multiplayer_1.2.3.4/null/0_0.zip") -eq 'nowa mapa' -and [IO.File]::Exists("$N/xaero/minimap/Multiplayer_1.2.3.4/dim%0/waypoints.txt"))
    Ma 'zrzuty i schematy' ((Tresc "$N/screenshots/a.png") -eq 'nowy' -and [IO.File]::Exists("$N/screenshots/b.png") -and [IO.File]::Exists("$N/schematics/uploaded/Igor/x.nbt"))
    $o = (Tresc "$N/options.txt") -split "`r`n"
    Ma 'opcje zmienione przez gracza' ($o -contains 'fov:0.5' -and $o -contains 'lang:pl_pl')
    Ma 'opcje domyślne zostają z nowej paczki' ($o -contains 'guiScale:2' -and $o -contains 'mipmapLevels:4' -and $o -contains 'lastServer:')
    Ma 'klawisze' ($o -contains 'key_key.forward:key.keyboard.up' -and $o -contains 'key_key.mekanism.mode:key.keyboard.k:CONTROL' -and $o -contains 'key_key.nowy.mod:key.keyboard.p' -and -not ($o -like 'key_key.jakis*'))
    $rp = @(ConvertFrom-Json (@($o -like 'resourcePacks:*')[0].Substring(14)) | ForEach-Object { $_ })
    Ma 'paczki zasobów włączone na wierzchu' (($rp -join '|') -eq 'vanilla|file/Pack UI.zip|file/Moja [paczka].zip')
    $rp = @(ConvertFrom-Json (@($o -like 'incompatible*')[0].Substring(26)) | ForEach-Object { $_ })
    Ma 'paczki niezgodne' (($rp -join '|') -eq 'file/Moja [paczka].zip')
    Ma 'paczki Valhelsii pominięte' (-not [IO.File]::Exists("$N/resourcepacks/Valhelsia UI.zip") -and [IO.File]::Exists("$N/resourcepacks/Wylaczona.zip"))
    Ma 'ustawienia moda' ((Tresc "$N/config/create-client.toml") -eq "#komentarz`r`n[client]`r`n`t#opis`r`n`tignoreFabulousWarning = true`r`n`tnowy = 1`r`n")
    Ma 'ustawienia Xaero' ((Tresc "$N/config/xaerominimap.txt") -match 'lockNorth:true' -and -not [IO.Directory]::Exists("$N/config/xaero/minimap") -and -not [IO.File]::Exists("$N/config/xaerohud.txt") -and [IO.Directory]::Exists("$N/config/xaero/world-map"))
    Ma 'serwery dopisane bez powtórek' ((New-Object IO.FileInfo "$N/servers.dat").Length -gt 80000 -and (New-Object IO.FileInfo "$N/servers.dat").Length -lt 81000)
    $k = @([IO.Directory]::GetDirectories("$N/migracja/kopie"))[0]
    Ma 'kopie nadpisanych plików' ((Get-FileHash -LiteralPath "$k/options.txt").Hash -eq $n0['options.txt'] -and (Get-FileHash -LiteralPath "$k/config/xaero/minimap/client.cfg").Hash -eq $n0['config/xaero/minimap/client.cfg'])
    Ma 'obcy mod w raporcie' ((Tresc "$N/migracja/raport.txt") -match 'moj mod\.jar')
    Ma 'drugie uruchomienie bez błędu' ((Migruj) -eq 0)
    $r = @(Roznice $n1 (Spis $N))
    Ma "drugie uruchomienie zmienia tylko raport: $r" (($r -join '|') -eq 'migracja/raport.txt')
    if ($pre) {
        # Gra trzyma blokadę na session.lock
        $f = [IO.File]::Open("$S/saves/Żółw/session.lock", 'Open', 'ReadWrite', 'ReadWrite'); $f.Lock(0, 1)
        Ma 'włączona gra zatrzymuje skrypt' ((Migruj) -eq 1)
        $f.Dispose()
        [IO.Directory]::Delete("$N/saves/Żółw", $true)
        Push-Location $env:TEMP
        cmd.exe /c "(echo.& echo.& echo.) | `"$N\migracja\Przenies-z-Valhelsii-5.bat`"" | Out-Host
        Pop-Location
        Ma 'plik .bat przenosi brakujący świat' ([IO.File]::Exists("$N/saves/Żółw/level.dat"))
    }
} finally {
    if ([Environment]::OSVersion.Platform -eq 'Win32NT') { & cmd.exe /c "rd /s /q `"\\?\$baza`"" } else { Remove-Item -LiteralPath $baza -Recurse -Force }
}
if ($script:bledy) { Write-Host "Błędy: $script:bledy" -ForegroundColor Red; exit 1 }
Write-Host 'Wszystko w porządku.' -ForegroundColor Green
