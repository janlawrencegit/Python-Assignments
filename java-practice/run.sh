#!/bin/bash
set -e
cd "$(dirname "$0")/src"
javac *.java
java PracticeTest
