#!/bin/bash

# LogTurismo - Build and Run Script (Linux/Mac)
# This script compiles all Java sources and runs the application

set -e

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
cd "$SCRIPT_DIR"

echo ""
echo "========================================"
echo " LogTurismo - Build and Run"
echo "========================================"
echo ""

# Check if JDK is available
if ! command -v java &> /dev/null; then
    echo "ERROR: Java not found. Please install JDK 21 or newer."
    exit 1
fi

echo "[1] Compiling Java sources..."
rm -rf bin
mkdir -p bin

# Find and compile all Java files
find src -name "*.java" -print0 | xargs -0 javac -d bin -sourcepath src 2>build_errors.txt || {
    echo "COMPILATION FAILED. See build_errors.txt for details."
    cat build_errors.txt
    exit 1
}
echo "[OK] Compilation successful"

echo ""
echo "[2] Creating JAR file..."
if [ ! -f manifest.txt ]; then
    cat > manifest.txt <<EOF
Main-Class: com.logturismo.Main

EOF
fi

jar cfm LogTurismo.jar manifest.txt -C bin . 2>jar_errors.txt || {
    echo "JAR creation failed. See jar_errors.txt for details."
    cat jar_errors.txt
    exit 1
}
echo "[OK] JAR created: LogTurismo.jar"

echo ""
echo "[3] Running application..."
echo ""

java -jar LogTurismo.jar
