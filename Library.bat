
@echo off
cd /d "C:\skachki\apache-tomcat-9.0.124\bin"

start "Tomcat" cmd /k "catalina.bat run"

timeout /t 5 /nobreak >nul

start "" "http://localhost:8080/library-1.0-SNAPSHOT/books"
