
@echo off
cd /d "%~dp0"

set "MAVEN=C:\Program Files\JetBrains\IntelliJ IDEA 2026.2.3\plugins\maven-plugin\lib\maven3\bin\mvn.cmd"
set "TOMCAT=C:\skachki\apache-tomcat-9.0.124"

call "%MAVEN%" package

if errorlevel 1 (
    echo BUILD FAILED
    pause
    exit /b 1
)

copy /Y "target\library-1.0-SNAPSHOT.war" "%TOMCAT%\webapps\"

if errorlevel 1 (
    echo DEPLOY FAILED
    pause
    exit /b 1
)

echo.
echo BUILD AND DEPLOY SUCCESS
pause
