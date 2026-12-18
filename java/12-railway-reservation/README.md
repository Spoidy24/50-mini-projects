# Railway Reservation System

Train booking with PNRs, seat classes, waitlists and automatic promotion.

## Features

- 3 trains with SL/3AC/2AC classes and fares
- PNR generation and status lookup
- Waitlist when a class fills up
- Cancellation with 90% refund and waitlist promotion

## How to Run

```bash
cd 12-railway-reservation
javac RailwayReservation.java
java RailwayReservation          # interactive mode
java RailwayReservation --demo   # non-interactive demo with sample data
```

Requires JDK 17 or newer (developed and tested on OpenJDK 21). No external libraries.

## Concepts Used

Queue (waitlist), HashMap, records, state transitions.
