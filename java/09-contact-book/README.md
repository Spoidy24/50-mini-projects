# Contact Book

A contact manager with phone/email validation and instant search.

## Features

- Add contacts with 10-digit phone and email regex validation
- Duplicate-phone detection
- Search across name, phone, email and group
- Alphabetical listing and delete

## How to Run

```bash
cd 09-contact-book
javac ContactBook.java
java ContactBook          # interactive mode
java ContactBook --demo   # non-interactive demo with sample data
```

Requires JDK 17 or newer (developed and tested on OpenJDK 21). No external libraries.

## Concepts Used

Records, regex validation, Streams, Comparator sorting.
