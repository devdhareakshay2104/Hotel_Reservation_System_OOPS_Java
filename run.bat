@echo off
echo Hotel Reservation System
echo ========================
echo.

echo Compiling Java files...
javac *.java

if %errorlevel% neq 0 (
    echo Compilation failed! Please check for errors.
    pause
    exit /b 1
)

echo.
echo Compilation successful!
echo.
echo Starting Hotel Reservation System...
echo.

java HotelReservationSystem

echo.
echo System closed.
pause 