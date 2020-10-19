#!/bin/bash

# This script is for testing Duck.class

# Compile all classes
if ! javac ../src/main/java/*.java
then
  echo "********** BUILD FAILURE **********"
  exit 1
fi

# delete output from previous run
if [ -e "./ACTUAL.TXT" ]
then
    rm ACTUAL.TXT
fi

# Run java program and feed the program with input.txt and record output to ACTUAL.txt
java -classpath ../src/main/java Duke < input.txt > ACTUAL.txt

# Change encoding of ACTUAL.txt
iconv -f ascii -t utf-8  ACTUAL.txt -o ACTUAL.txt

# Remove white spaces from the files
#tr -d " \t\n\r" < ACTUAL.txt > ACTUAL_WITHOUT_WHITESPACE.txt
#tr -d " \t\n\r" < EXPECTED.txt > EXPECTED_WITHOUT_WHITESPACE.txt

diff ACTUAL.txt EXPECTED.txt

if [ $? -eq 0 ]
then
    echo "Test result: PASSED"
    exit 0
else
    echo "Test result: FAILED"
    exit 1
fi