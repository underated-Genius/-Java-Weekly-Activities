#!/bin/bash
echo "Compiling all Java files..."

# Compile each directory separately
cd Methods
javac *.java
cd ..

cd ClassesAndObjects
javac *.java
cd ..

cd Inheritance
javac *.java
cd ..

cd Arrays
javac *.java
cd ..

echo "✅ Compilation done!"
