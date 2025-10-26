
#!/usr/bin/env bash
set -euo pipefail
mkdir -p bin
find . -name "*.java" > sources.txt
javac -d bin @sources.txt
echo "Build successful. Classes in ./bin"
