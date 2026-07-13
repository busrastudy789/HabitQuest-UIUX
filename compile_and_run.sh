#!/bin/bash

# Mac/Linux shell script to compile and run the HabitQuest Application
# Make sure mysql-connector-java-X.X.XX.jar is in the same directory

echo "=========================================="
echo "HabitQuest - Login + Habit Tracker"
echo "=========================================="
echo ""

# Check if JAR file exists
if ! ls mysql-connector-java*.jar 1> /dev/null 2>&1; then
    echo "ERROR: MySQL connector JAR file not found!"
    echo "Please download mysql-connector-java JAR and place it in this directory"
    echo "Download from: https://dev.mysql.com/downloads/connector/j/"
    exit 1
fi

JAR_FILE=$(ls mysql-connector-java*.jar | head -n 1)
echo "Using JAR: $JAR_FILE"
echo ""

echo "[1] Compiling Java files..."
javac -cp "$JAR_FILE" *.java

if [ $? -ne 0 ]; then
    echo "ERROR: Compilation failed!"
    exit 1
fi

echo "Compilation successful!"
echo ""
echo "[2] Starting HabitQuest Application..."
echo ""

java -cp ".:$JAR_FILE" LoginUI

echo ""
echo "Application closed."
