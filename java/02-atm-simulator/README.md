# ATM Simulator

Simulates an ATM with PIN login (demo PIN: 1234), balance, deposit, withdrawal and mini-statement.

## Features

- PIN login with 3-attempt card block
- Balance enquiry, deposit and withdrawal
- Withdrawal rules: multiples of Rs.100, Rs.20,000 daily limit
- Mini-statement of all transactions

## How to Run

```bash
cd 02-atm-simulator
javac AtmSimulator.java
java AtmSimulator          # interactive mode
java AtmSimulator --demo   # non-interactive demo with sample data
```

Requires JDK 17 or newer (developed and tested on OpenJDK 21). No external libraries.

## Concepts Used

Encapsulation, validation logic, List-based transaction history, formatted output.
