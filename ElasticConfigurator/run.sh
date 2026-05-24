#!/usr/bin/env bash
# Elastic Configurator - Unix/Linux Run Script
# This script runs the Elastic Configurator jar with configuration from config/config.ini

SCRIPT_DIR="$(cd "$(dirname "$0")" && pwd)"
ROOT_DIR="$SCRIPT_DIR"
JAR="$ROOT_DIR/build/libs/elastic-configurator-1.0.jar"
CONFIG="$ROOT_DIR/config/config.ini"
# Set application home for logging and other runtime files
APP_HOME="$ROOT_DIR"

if [ ! -f "$JAR" ]; then
    echo "Error: JAR file not found at $JAR"
    echo "Please build the project first using: gradle build"
    exit 1
fi

if [ ! -f "$CONFIG" ]; then
    echo "Warning: Config file not found at $CONFIG"
    echo "Using default configuration"
fi

echo ""
echo "========================================"
echo "Elastic Configurator"
echo "========================================"
echo ""
echo "JAR: $JAR"
echo "Config: $CONFIG"
echo "Arguments: $@"
echo ""

# Ensure logs directory exists
mkdir -p "$APP_HOME/logs"

# Start JVM with log4j2 configuration from config/logconfig
java -Dapp.home="$APP_HOME" -Dlog4j.configurationFile="$ROOT_DIR/config/logconfig/log4j2.xml" -jar "$JAR" --config="$CONFIG" "$@"

exit_code=$?
if [ $exit_code -ne 0 ]; then
    echo ""
    echo "Error: Execution failed with exit code $exit_code"
    exit $exit_code
fi

exit 0

