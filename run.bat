@echo off

if not exist out mkdir out

javac -cp "dbms\mysql-connector-j-26.10.0.jar" -d out src\*.java

if errorlevel 1 exit /b 1

java -cp "out;dbms\mysql-connector-j-26.10.0.jar" App