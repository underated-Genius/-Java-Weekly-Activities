#!/bin/bash
echo "Running all programs..."
echo ""

echo "1. Vacation Cost:"
cd Methods
java VacationCost
cd ..
echo ""

echo "2. Coffee Order:"
cd ClassesAndObjects
java CoffeeOrder
cd ..
echo ""

echo "3. Vehicle Demo:"
cd Inheritance
java VehicleDemo
cd ..
echo ""

echo "4. Array Demo:"
cd Arrays
java ArrayDemo
cd ..
echo ""

echo "For interactive programs, run manually:"
echo "cd Methods; java FitnessApp"
echo "cd ClassesAndObjects; java Product"
echo "cd ClassesAndObjects; java StudentGrade"
echo "cd Inheritance; java BankAccountDemo"
echo "cd Inheritance; java EmployeeDemo"
