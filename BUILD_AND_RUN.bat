@echo off
REM Grama-Waste Tracker - One-Click Builder & Runner
REM This script builds and runs the app on your emulator/device

echo.
echo ╔════════════════════════════════════════════════════════════╗
echo ║   GRAMA-WASTE TRACKER - BUILD & RUN SCRIPT                ║
echo ╚════════════════════════════════════════════════════════════╝
echo.

REM Check if emulator is running
echo Checking for connected devices/emulators...
adb devices > nul 2>&1

REM Build the app
echo.
echo Building APK... (this may take 1-2 minutes)
call gradlew.bat clean
call gradlew.bat assembleDebug

if errorlevel 1 (
    echo.
    echo ❌ Build failed! Please check the error above.
    pause
    exit /b 1
)

echo.
echo ✅ Build successful!
echo.

REM Install on device/emulator
echo Installing app on device/emulator...
call gradlew.bat installDebug

if errorlevel 1 (
    echo.
    echo ❌ Installation failed!
    echo.
    echo Make sure you have:
    echo   1. Emulator running (or physical device connected with USB)
    echo   2. USB debugging enabled (on physical device)
    echo.
    pause
    exit /b 1
)

echo.
echo ✅ App installed successfully!
echo.
echo 🎉 App should now launch on your device!
echo.
pause
