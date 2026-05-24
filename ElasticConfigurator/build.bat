@echo off

echo ================================
echo Building Elastic Configurator
echo ================================

call gradlew clean bootJar

if %ERRORLEVEL% neq 0 (
    echo Build failed!
    exit /b %ERRORLEVEL%
)

echo.
echo Preparing build folder...

if exist build\deploy (
    rmdir /s /q build\deploy
)

mkdir build\deploy

echo.
echo Copying JAR...

copy build\libs\elastic-configurator-1.0.jar build\deploy\Elasticconfigurator.jar

echo.
echo Copying config folder...

xcopy config build\deploy\config /E /I /Y

echo.
echo Copying templates folder...

xcopy templates build\deploy\templates /E /I /Y

echo.
echo Creating run.bat...

(
echo @echo off
echo java -jar Elasticconfigurator.jar --spring.config.location=./config/
echo pause
) > build\deploy\run.bat

echo.
echo Creating run.sh...

(
echo #!/bin/bash
echo java -jar Elasticconfigurator.jar --spring.config.location=./config/
) > build\deploy\run.sh

echo.
echo =====================================
echo Build completed successfully!
echo =====================================
echo.
echo Generated files:
echo.
echo build\deploy\
echo   Elasticconfigurator.jar
echo   run.bat
echo   run.sh
echo   config\
echo   templates\
echo.