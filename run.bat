@echo off
setlocal
chcp 65001 >nul
where java >nul 2>nul
if errorlevel 1 (
  echo Java 21 or newer is required. Install a JDK and add java to PATH.
  exit /b 1
)
call "%~dp0mvnw.cmd" -q compile
if errorlevel 1 exit /b %errorlevel%
java -cp "%~dp0target\classes" kz.passguard.Main
