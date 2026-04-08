# Advanced Programming Final Project

## Student Information
- Name: Mohamed Ashraf Ramdan
- ID: 241008282
- Course: Advanced Programming

## Project Description
This project is a simple student grade processing system written in Java. It reads student data from multiple text files, processes grades using threads, validates data using custom exceptions, calculates class statistics, and writes reports to output files.

## Features Implemented
- [] Encapsulation and OOP relationships
- [] Abstraction and polymorphism
- [] Custom exception handling
- [] Multi-threading and synchronization
- [] File input/output operations
- [] Thread safety and deadlock prevention

## How to Compile and Run
### Option 1: Terminal
```bash
mkdir -p out
javac -d out src/Main.java src/model/*.java src/processor/*.java src/exception/*.java src/thread/*.java src/io/*.java
java -cp out Main
```

### Option 2: Build Script
```bash
./build.sh
```

## Sample Output
The program loads students, prints the class report, prints per-student analysis, runs threaded calculations, and generates report files in the reports folder.

Students loaded: 9
Class Average: 79.00

Course Report:
Course: CS244 - Advanced Programming
Total Students: 9
Class Average: 79.00

S001 - Ahmed Mohamed - Average: 86.60 - Letter: B
S002 - Sara Ali - Average: 86.40 - Letter: B
S003 - Omar Hassan - Average: 92.20 - Letter: A
S004 - Fatima Ibrahim - Average: 70.00 - Letter: C
S005 - Abdullah Khan - Average: 50.00 - Letter: F
S006 - Mariam Ahmed - Average: 95.00 - Letter: A
S007 - Youssef Mahmoud - Average: 80.80 - Letter: B
S008 - Zeinab Tarek - Average: 90.00 - Letter: A
S009 - Malak Hossam - Average: 60.00 - Letter: D

Detailed Grade Analysis:
S001 -> Highest: 92.00, Lowest: 78.00, Average: 86.60, Std Dev: 4.88
S002 -> Highest: 95.00, Lowest: 76.00, Average: 86.40, Std Dev: 6.28
S003 -> Highest: 96.00, Lowest: 88.00, Average: 92.20, Std Dev: 2.71
S004 -> Highest: 75.00, Lowest: 65.00, Average: 70.00, Std Dev: 3.41
S005 -> Highest: 55.00, Lowest: 45.00, Average: 50.00, Std Dev: 3.41
S006 -> Highest: 98.00, Lowest: 92.00, Average: 95.00, Std Dev: 2.00
S007 -> Highest: 85.00, Lowest: 78.00, Average: 80.80, Std Dev: 2.48
S008 -> Highest: 94.00, Lowest: 86.00, Average: 90.00, Std Dev: 2.83
S009 -> Highest: 65.00, Lowest: 55.00, Average: 60.00, Std Dev: 3.41

Results from GradeCalculationTask threads:
S003 - Omar Hassan | Average: 92.20 | Letter: A
S001 - Ahmed Mohamed | Average: 86.60 | Letter: B
S006 - Mariam Ahmed | Average: 95.00 | Letter: A
S005 - Abdullah Khan | Average: 50.00 | Letter: F
S004 - Fatima Ibrahim | Average: 70.00 | Letter: C
S002 - Sara Ali | Average: 86.40 | Letter: B
S007 - Youssef Mahmoud | Average: 80.80 | Letter: B
S008 - Zeinab Tarek | Average: 90.00 | Letter: A
S009 - Malak Hossam | Average: 60.00 | Letter: D

Deadlock can happen if one thread locks gradeLock then reportLock,
while another thread locks reportLock then gradeLock.
We prevent that by always locking in the same order.
Locked gradeLock
Locked reportLock
Safe operation completed without deadlock

Reports generated inside the reports folder.

## Challenges Faced
- Reading multiple files at the same time
- Validating grades safely
- Keeping shared student data thread-safe
- Preventing deadlock by using one lock order

