Number Array Analyzer
Description

This is a simple Java program that takes numbers from the user and performs different operations on an array.

Features
Reads numbers from the user.
Calculates the sum of array elements.
Calculates the average.
Finds the largest number.
Finds the smallest number.
Sorts the array in ascending order.
Handles an empty array.
Uses printf() for aligned output.
Technologies Used
Java
Scanner class
Arrays class
Methods
For loop
How to Run the Program

Step 1: Save the program as Main.java.

Step 2: Compile the program:

bash
javac Main.java


Step 3: Run the program:

bash
java Main


Step 4: Enter the array size and numbers when prompted.

Example Output
text
Enter array size: 5
Enter array elements:
10
20
5
40
15

Calculation Results
--------------------------------
Sum                     90
Average              18.00
Largest                 40
Smallest                 5
Sorted Array: 5 10 15 20 40

Methods Used
Method	Purpose
sum()	Calculates the sum
average()	Calculates the average
largest()	Finds the largest number
smallest()	Finds the smallest number
sort()	Sorts the array
Empty Array Handling

If the user enters 0 as the array size, the program displays:

text
Array is empty.
