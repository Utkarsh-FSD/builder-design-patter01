# builder-design-patter01
Java Maven project demonstrating the Builder Design Pattern by constructing TravelBooking objects step by step using method chaining without modifying the original class.

# Builder Design Pattern — Travel Booking

A Java Maven project demonstrating the **Builder Design Pattern**. It constructs `TravelBooking` objects step by step using method chaining without modifying the original `TravelBooking` class.

## Problem Statement
An existing travel application contains a `TravelBooking` class with the following properties:
- Source city
- Destination city
- Number of passengers
- Travel class

Because other modules depend on it, `TravelBooking` must remain unchanged. This project introduces a separate supporting class (`TravelBookingBuilder`) so developers can configure booking details in a readable sequence and generate multiple distinct `TravelBooking` objects cleanly.

## How to Run

1. **Clone the repository:**
   ```bash
   git clone [https://github.com/Utkarsh-FSD/builder-design-patter01.git](https://github.com/Utkarsh-FSD/builder-design-patter01.git)


## Project Structure
```text
builder design patter01/
├── pom.xml
├── .gitignore
├── README.md
└── src/
    └── main/
        └── java/
            └── com/
                └── travel/
                    ├── TravelBooking.java
                    ├── TravelBookingBuilder.java
                    └── Main.java
