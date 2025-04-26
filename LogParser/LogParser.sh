#!/bin/bash
mvn compile
mvn exec:java -Dexec.mainClass="sjsu.shamathmika.LogParser" -Dexec.args="$@"