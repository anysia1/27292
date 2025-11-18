package _27292.q2;

import java.time.LocalDate;

public class Flight extends Airline {
    private String flightNumber;
    private String departure;
    private String destination;
    private double baseFare;

    public Flight(int id, LocalDate c, LocalDate u, String airportName, String code, String location,
                  String airlineName, String airlineCode, String contactEmail,
                  String flightNumber, String departure, String destination, double baseFare) {
        super(id, c, u, airportName, code, location, airlineName, airlineCode, contactEmail);
        if (flightNumber == null || departure == null || destination == null || baseFare <= 0) throw new IllegalArgumentException("fields invalid");
        this.flightNumber = flightNumber;
        this.departure = departure;
        this.destination = destination;
        this.baseFare = baseFare;
    }

    public double getBaseFare() { return baseFare; }
    public String getFlightNumber() { return flightNumber; }
}
