# Shopping Cart

An e-commerce cart with catalogue, coupons, delivery rules and a GST bill.

## Features

- Product catalogue with SKUs
- Add/remove items and quantities
- Coupons: STUDENT10, FEST20, FIRST5
- Free delivery over Rs.999, else Rs.49
- Itemised bill with 18% GST and checkout

## How to Run

```bash
cd 17-shopping-cart
javac ShoppingCart.java
java ShoppingCart          # interactive mode
java ShoppingCart --demo   # non-interactive demo with sample data
```

Requires JDK 17 or newer (developed and tested on OpenJDK 21). No external libraries.

## Concepts Used

Records, LinkedHashMap cart, discount/tax calculations.
