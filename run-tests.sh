#!/usr/bin/env bash
# Compile and run the self-contained test suite.
set -e
cd "$(dirname "$0")"
mkdir -p out
javac -d out $(find src/main/java src/test/java -name '*.java')
java -cp out com.nawaf.taskmanager.TaskManagerTest
