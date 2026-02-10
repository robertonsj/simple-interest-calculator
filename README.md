# Simple Interest Calculator

A Java project implementing a simple interest calculator with a clean, testable design.

## Overview

This project calculates the total amount after applying simple interest:

Total = principal + (principal × interest × years)

The implementation focuses on immutability and separation of concerns.

## Project Structure

- `Money.java`  
  Represents monetary values.

- `SimpleInterestCalculator.java`  
  Stateless calculator that performs the interest calculation.

- `test/`  
  JUnit tests covering domain logic.

## Design Goals

- No mutable state in the calculator
- Clear separation between domain logic and representation
- Easily testable with clean unit tests

## Testing

JUnit tests verify:
- Correct interest calculation
- Stateless behavior of the calculator

## Technologies

- Java
- JUnit
