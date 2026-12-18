# Inventory System

Stock management for a small electronics store with low-stock alerts.

## Features

- SKU-based catalogue with prices and reorder levels
- Sell and restock with stock checks
- Low-stock flags and automatic reorder list
- Total units and stock-value report

## How to Run

```bash
cd 10-inventory-system
javac InventorySystem.java
java InventorySystem          # interactive mode
java InventorySystem --demo   # non-interactive demo with sample data
```

Requires JDK 17 or newer (developed and tested on OpenJDK 21). No external libraries.

## Concepts Used

HashMap by SKU, Streams aggregation, business-rule validation.
