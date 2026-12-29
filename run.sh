#!/usr/bin/env bash
# Compile and run the Java Task Manager (interactive menu, or --demo).
set -e
cd "$(dirname "$0")"
mkdir -p out
javac -d out $(find src/main/java -name '*.java')
java -cp out com.nawaf.taskmanager.Main "$@"
