@echo off
REM Windows batch script to compile and run the HabitQuest Application
REM Make sure mysql-connector-java-X.X.XX.jar is in the same directory

echo ==========================================
echo HabitQuest - Login + Habit Tracker
echo ==========================================
echo.

REM Check if JAR file exists
if not exist mysql-connector-java123.jar (
    echo ERROR: MySQL connector JAR file not found!
    echo Please download mysql-connector-java JAR and place it in this directory
    echo Download from: https://dev.mysql.com/downloads/connector/j/
    pause
    exit /b 1
)

echo [1] Compiling Java files...
javac -cp mysql-connector-java123.jar *.java

if %errorlevel% neq 0 (
    echo ERROR: Compilation failed!
    pause
    exit /b 1
)

echo Compilation successful!
echo.
echo [2] Starting HabitQuest Application...
echo.

java -cp .;mysql-connector-java123.jar LoginUI

pause
