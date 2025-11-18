package _27292.q2;

import java.time.LocalDate;

public class Pilot extends Flight {
    private String pilotName;
    private String licenseNumber;
    private int experienceYears;

    public Pilot(int id, LocalDate c, LocalDate u, String airportName, String code, String location,
                 String airlineName, String airlineCode, String contactEmail,
                 String flightNumber, String departure, String destination, double baseFare,
                 String pilotName, String licenseNumber, int experienceYears) {
        super(id, c, u, airportName, code, location, airlineName, airlineCode, contactEmail, flightNumber, departure, destination, baseFare);
        if (licenseNumber == null || licenseNumber.trim().isEmpty()) throw new IllegalArgumentException("license not empty");
        if (experienceYears < 2) throw new IllegalArgumentException("years >= 2");
        this.pilotName = pilotName;
        this.licenseNumber = licenseNumber;
        this.experienceYears = experienceYears;
    }
}
