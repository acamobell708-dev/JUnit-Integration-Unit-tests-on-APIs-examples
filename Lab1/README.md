# CSC3056 – Lab 1
Java Refresher, TDD, and Unit Testing Basics

## Overview
This project is a simple command-line banking system developed for Lab 1 of CSC3056 (Software Testing).

The aim of this lab was to:
- Refresh Java and OOP concepts
- Practice Test-Driven Development (TDD)
- Write automated tests without JUnit
- Understand production code vs test code
- Perform basic refactoring

## System Description
The system includes:

- User
- Account
- Transaction
- SimpleBankingApp (main class)

The application:
- Stores users and accounts
- Allows deposits and withdrawals
- Calculates account balances
- Prints results to the console

## Project Structure

src/
  model/      -> User, Account, Transaction
  app/        -> SimpleBankingApp
  tests/      -> Test classes
  utils/      -> TestUtils

## Testing
Unit tests were written for:
- User
- Account
- Transaction
- SimpleBankingApp

Testing methods used:
- if/else verification
- Java assert statements (run with -ea)

## How to Run

Run the main application:
SimpleBankingApp.java

Run test classes individually:
UserTest.java
AccountTest.java
TransactionTest.java
SimpleBankingAppTest.java

Enable assertions if needed:
-ea

## Author
Name:
Student ID:
Group:
