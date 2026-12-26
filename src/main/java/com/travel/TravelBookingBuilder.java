package com.travel;

public class TravelBookingBuilder {
    private String sourceCity;
    private String destinationCity;
    private int numberOfPassengers;
    private String travelClass;

    public TravelBookingBuilder setSourceCity(String sourceCity) {
        this.sourceCity = sourceCity;
        return this;
    }

    public TravelBookingBuilder setDestinationCity(String destinationCity) {
        this.destinationCity = destinationCity;
        return this;
    }

    public TravelBookingBuilder setNumberOfPassengers(int numberOfPassengers) {
        this.numberOfPassengers = numberOfPassengers;
        return this;
    }

    public TravelBookingBuilder setTravelClass(String travelClass) {
        this.travelClass = travelClass;
        return this;
    }

    public TravelBooking build() {
        return new TravelBooking(sourceCity, destinationCity, numberOfPassengers, travelClass);
    }
}
