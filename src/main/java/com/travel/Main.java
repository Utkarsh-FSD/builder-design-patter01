package com.travel;

public class Main {
    public static void main(String[] args) {
        // First booking using method chaining
        TravelBooking booking1 = new TravelBookingBuilder()
                .setSourceCity("Hyderabad")
                .setDestinationCity("Bengaluru")
                .setNumberOfPassengers(2)
                .setTravelClass("Business")
                .build();

        // Second booking with different values
        TravelBooking booking2 = new TravelBookingBuilder()
                .setSourceCity("Delhi")
                .setDestinationCity("Mumbai")
                .setNumberOfPassengers(4)
                .setTravelClass("Economy")
                .build();

        System.out.println("Booking 1: " + booking1);
        System.out.println("Booking 2: " + booking2);
    }
}
