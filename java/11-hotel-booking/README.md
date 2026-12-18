# Hotel Booking System

Book hotel rooms by type with GST billing and cancellation.

## Features

- Single/Double/Deluxe/Suite rooms
- Availability listing and search by type + max price
- Booking bill with 12% GST breakdown
- Cancellation frees the room

## How to Run

```bash
cd 11-hotel-booking
javac HotelBooking.java
java HotelBooking          # interactive mode
java HotelBooking --demo   # non-interactive demo with sample data
```

Requires JDK 17 or newer (developed and tested on OpenJDK 21). No external libraries.

## Concepts Used

OOP modelling, Stream filtering, formatted billing.
