# Fuel Efficiency Analyzer (Java)

## Overview
This Java application compares the fuel efficiency of multiple vehicles and determines the most efficient one.

The program demonstrates clean object-oriented design and user input validation.

## Features
- Supports comparison of multiple cars
- Input validation (no negative or zero values)
- Calculates miles per gallon (MPG)
- Identifies the most fuel-efficient vehicle
- Clean, formatted console output

## Technologies Used
- Java
- Object-Oriented Programming (OOP)
- Scanner for user input
- Formatted output using printf

## Design Decisions
- Separated calculation logic into `CompareEfficiency` class.
- Kept user interaction in `TestMain`.
- Used loops to allow scalability beyond two vehicles.
- Added validation to prevent runtime errors or unrealistic values.

## Example Output

How many cars do you want to compare? 3

--- Car 1 ---
Distance: 300
Fuel: 10
Car 1 Efficiency: 30.00 MPG

Most Fuel Efficient: Car 1 (30.00 MPG)
