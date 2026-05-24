@echo off
REM Elastic Configurator - Windows Run Script
REM This script runs the Elastic Configurator jar with configuration from config/config.ini

SET SCRIPT_DIR=%~dp0
SET ROOT_DIR=%SCRIPT_DIR%
SET JAR=%ROOT_DIR%build\libs\elastic-configurator-1.0.jar
SET CONFIG=%ROOT_DIR%config\config.ini
REM Set application home for logging and other runtime files
SET APP_HOME=%ROOT_DIR%

if not exist "%JAR%" (
    echo Error: JAR file not found at %JAR%
    echo Please build the project first using: gradle build
    pause
    exit /b 1
)

if not exist "%CONFIG%" (
    echo Warning: Config file not found at %CONFIG%
    echo Using default configuration
)

echo.
echo ========================================
echo Elastic Configurator
echo ========================================
echo.
echo JAR: %JAR%
echo Config: %CONFIG%
echo Arguments: %*
echo.

REM Ensure logs directory exists
if not exist "%APP_HOME%logs\" (
    mkdir "%APP_HOME%logs\"
)

REM Start JVM with log4j2 configuration from config/logconfig
java -Dapp.home="%APP_HOME%" -Dlog4j.configurationFile="%ROOT_DIR%config\logconfig\log4j2.xml" -jar "%JAR%" --config="%CONFIG%" %*

if errorlevel 1 (
    echo.
    echo Error: Execution failed with exit code %errorlevel%
    pause
    exit /b %errorlevel%
)

exit /b 0

