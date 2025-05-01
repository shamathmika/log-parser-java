#!/bin/bash

mvn compile exec:java \
  -Dexec.mainClass="sjsu.shamathmika.core.LogParser" \
  -Dexec.args="$*"