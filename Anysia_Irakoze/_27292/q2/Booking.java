package _27292.q2;

import java.time.LocalDate;

public class Booking extends Passenger {
    private LocalDate bookingDate;
    private String seatNumber;
    private String travelClass;

    public Booking(int id, LocalDate c, LocalDate u, String airportName, String code, String location,
                   String airlineName, String airlineCode, String contactEmail,
                   String flightNumber, String departure, String destination, double baseFare,
                   String pilotName, String licenseNumber, int experienceYears,
                   String crewName, String role, String shift,
                   String passengerName, int age, String gender, String contact,
                   LocalDate bookingDate, String seatNumber, String travelClass) {
        super(id, c, u, airportName, code, location, airlineName, airlineCode, contactEmail, flightNumber, departure, destination, baseFare, pilotName, licenseNumber, experienceYears, crewName, role, shift, passengerName, age, gender, contact);
        if (!("Economy".equalsIgnoreCase(travelClass) || "Business".equalsIgnoreCase(travelClass) || "First".equalsIgnoreCase(travelClass)))
            throw new IllegalArgumentException("class invalid");
        this.bookingDate = bookingDate;
        this.seatNumber = seatNumber;
        this.travelClass = travelClass;
    }

    public double calculateFare() {
        double fare = getBaseFare();
        double tax = fare * 0.15;
        double discount = 0.0;
        if ("Business".equalsIgnoreCase(travelClass)) discount = fare * 0.05;
        if ("First".equalsIgnoreCase(travelClass)) discount = fare * 0.10;
        return fare + tax - discount;
    }
}
