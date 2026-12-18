# Currency Converter

Converts between 10 currencies using offline indicative rates via INR cross-rates.

## Features

- INR, USD, EUR, GBP, JPY, AUD, CAD, AED, SGD, CNY
- Any-to-any conversion through an INR base
- Full rate table for a given INR amount
- Note: rates are sample/offline, not live market data

## How to Run

```bash
cd 14-currency-converter
javac CurrencyConverter.java
java CurrencyConverter          # interactive mode
java CurrencyConverter --demo   # non-interactive demo with sample data
```

Requires JDK 17 or newer (developed and tested on OpenJDK 21). No external libraries.

## Concepts Used

LinkedHashMap, cross-rate maths, exception handling.
