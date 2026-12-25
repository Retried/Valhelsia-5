# Instaluje albo aktualizuje serwer paczki: Forge, mody i konfiguracje.
# Uruchamiaj przez update.bat, przy wylaczonym serwerze.
# Swiat, server.properties i user_jvm_args.txt zostaja bez zmian.
# Bez polskich znakow, bo Windows PowerShell 5.1 zle je odczytuje.
$ErrorActionPreference = 'Stop'
$ProgressPreference = 'SilentlyContinue'
[Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12
Set-Location $PSScriptRoot

# Java 17. Mozesz podac pelna sciezke w zmiennej srodowiskowej JAVA.
$Java = if ($env:JAVA) { $env:JAVA } else { 'java' }
# Wersja paczki: galaz, tag albo commit. Musi odpowiadac wersji, ktora maja gracze.
$PackRef = if ($env:PACK_REF) { $env:PACK_REF } else { 'main' }
$PackUrl = if ($env:PACK_URL) { $env:PACK_URL } else { "https://raw.githubusercontent.com/Retried/Valhelsia-5/$PackRef/pack.toml" }

$BootstrapUrl = 'https://github.com/packwiz/packwiz-installer-bootstrap/releases/download/v0.0.3/packwiz-installer-bootstrap.jar'
$BootstrapSha256 = 'a8fbb24dc604278e97f4688e82d3d91a318b98efc08d5dbfcbcbcab6443d116c'
$InstallerUrl = 'https://github.com/packwiz/packwiz-installer/releases/download/v0.5.14/packwiz-installer.jar'
$InstallerSha256 = 'c9f646908d340d84773948a9a7d98bc1dae250d35e1016dc6e2b8459760b5598'

function Fail($Message) {
    Write-Host "BLAD: $Message" -ForegroundColor Red
    exit 1
}

function Fetch($Url, $File) {
    try {
        Invoke-WebRequest -UseBasicParsing -Uri $Url -OutFile "$File.part"
        Move-Item -Force "$File.part" $File
    } catch {
        Fail "Nie udalo sie pobrac ${Url}: $($_.Exception.Message)"
    }
}

function Fetch-Checked($Url, $File, $Sha256) {
    if (-not (Test-Path $File)) { Fetch $Url $File }
    if ((Get-FileHash -Algorithm SHA256 $File).Hash -ne $Sha256) {
        Remove-Item $File
        Fail "Zla suma kontrolna pliku $File. Uruchom skrypt ponownie."
    }
}

# Java pisze wersje na stderr, a PowerShell 5.1 uznalby to za blad.
$ErrorActionPreference = 'Continue'
$JavaVersion = try { (& $Java -version 2>&1 | Out-String) } catch { '' }
$ErrorActionPreference = 'Stop'
if ($JavaVersion -notmatch 'version "17\.') { Fail 'Potrzebna jest Java 17. Zainstaluj ja albo ustaw zmienna JAVA na sciezke do java.exe.' }

New-Item -ItemType Directory -Force .installer | Out-Null
Fetch $PackUrl '.installer/pack.toml'
$Pack = Get-Content -Raw '.installer/pack.toml'
$Minecraft = [regex]::Match($Pack, '(?m)^minecraft\s*=\s*"([0-9.]+)"').Groups[1].Value
$ForgeOnly = [regex]::Match($Pack, '(?m)^forge\s*=\s*"([0-9.]+)"').Groups[1].Value
if (-not $Minecraft -or -not $ForgeOnly) { Fail "Nie znam wersji Forge z $PackUrl" }
$Forge = "$Minecraft-$ForgeOnly"

if (-not (Test-Path "libraries/net/minecraftforge/forge/$Forge/win_args.txt")) {
    Write-Host "Instaluje Forge $Forge"
    Fetch "https://maven.minecraftforge.net/net/minecraftforge/forge/$Forge/forge-$Forge-installer.jar" '.installer/forge-installer.jar'
    & $Java -jar .installer/forge-installer.jar --installServer . | Out-File .installer/forge.log
    if ($LASTEXITCODE -ne 0) { Fail 'Instalacja Forge nie powiodla sie, zobacz .installer/forge.log' }
    Remove-Item -ErrorAction SilentlyContinue .installer/forge-installer.jar, forge-installer.jar.log, run.sh, run.bat
}

Fetch-Checked $BootstrapUrl '.installer/packwiz-installer-bootstrap.jar' $BootstrapSha256
Fetch-Checked $InstallerUrl '.installer/packwiz-installer.jar' $InstallerSha256

Write-Host "Pobieram mody i konfiguracje ($PackRef)"
& $Java -jar .installer/packwiz-installer-bootstrap.jar --bootstrap-no-update --bootstrap-main-jar .installer/packwiz-installer.jar -g -s server $PackUrl
if ($LASTEXITCODE -ne 0) {
    Fail "Instalacja nie powiodla sie.`nJesli wyzej jest napis `"must be downloaded manually`", pobierz plik z podanego adresu, wloz go do folderu mods i uruchom skrypt ponownie."
}

# Zwykly plik na liscie packwiz nie moze miec strony "client", a te dodatki dzialaja tylko u gracza.
Remove-Item -ErrorAction SilentlyContinue mods/fancymenufix-*.jar, mods/tradelistfix-*.jar, mods/multiblocklistfix-*.jar, mods/vividcolors-*.jar

Set-Content -Encoding ascii .installer/forge-version.txt $Forge
Write-Host 'Gotowe. Uruchom serwer: start.bat'
