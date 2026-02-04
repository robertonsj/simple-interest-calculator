# Simple Interest Calculator

A small Java project implementing a simple interest calculator with a clean, testable design.

## Overview

This project calculates the total amount after applying simple interest:

Total = principal + (principal × interest × years)

The implementation focuses on immutability, separation of concerns, and configurable rounding behavior.

## Project Structure

- `Money.java`  
  Represents monetary values and handles rounding behavior.

- `SimpleInterestCalculator.java`  
  Stateless calculator that performs the interest calculation.

- `test/`  
  JUnit tests covering domain logic and rounding behavior.

## Design Goals

- No mutable state in the calculator
- Clear separation between domain logic and representation
- Rounding behavior is injected, not hard-coded
- Easily testable with clean unit tests

## Rounding Strategy

Rounding behavior is configurable and injected into the calculator, allowing different strategies without modifying domain logic.

## Testing

JUnit tests verify:
- Correct interest calculation
- Correct application of rounding strategies
- Stateless behavior of the calculator

## Technologies

- Java
- JUnit
