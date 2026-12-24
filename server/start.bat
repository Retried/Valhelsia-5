@echo off
rem Uruchamia serwer. Pamiec ustawisz w user_jvm_args.txt.
cd /d "%~dp0"
if not defined JAVA set "JAVA=java"
if not exist .installer\forge-version.txt (
    echo Najpierw uruchom update.bat
    pause
    exit /b 1
)
set /p FORGE=<.installer\forge-version.txt
"%JAVA%" @user_jvm_args.txt @libraries/net/minecraftforge/forge/%FORGE%/win_args.txt nogui
pause
