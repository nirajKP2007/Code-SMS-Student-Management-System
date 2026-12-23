
#!/bin/bash

mkdir -p out

javac -cp "dbms/mysql-connector-j-26.10.0.jar" -d out src/*.java

if [ $? -ne 0 ]; then
    exit 1
fi

java -cp "out:dbms/mysql-connector-j-26.10.0.jar" App
