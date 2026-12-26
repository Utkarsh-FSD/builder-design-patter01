package com.travel;

public class TravelBooking {
    private String sourceCity;
    private String destinationCity;
    private int numberOfPassengers;
    private String travelClass;

    public TravelBooking(String sourceCity, String destinationCity, int numberOfPassengers, String travelClass) {
        this.sourceCity = sourceCity;
        this.destinationCity = destinationCity;
        this.numberOfPassengers = numberOfPassengers;
        this.travelClass = travelClass;
    }

    @Override
    public String toString() {
        return "TravelBooking {" +
                "from='" + sourceCity + '\'' +
                ", to='" + destinationCity + '\'' +
                ", passengers=" + numberOfPassengers +
                ", class='" + travelClass + '\'' +
                '}';
    }
}
