# Bank Account System

Savings and current accounts with transfers and interest, built on inheritance.

## Features

- Abstract Account class with Savings/Current subclasses
- Different interest rates and minimum balances per type
- Account creation, deposit, withdrawal
- Inter-account transfers with balance checks
- Interest application and per-account logs

## How to Run

```bash
cd 06-bank-account-system
javac BankAccountSystem.java
java BankAccountSystem          # interactive mode
java BankAccountSystem --demo   # non-interactive demo with sample data
```

Requires JDK 17 or newer (developed and tested on OpenJDK 21). No external libraries.

## Concepts Used

Inheritance, abstract classes, polymorphism, HashMap, method overriding.
