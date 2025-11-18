package _27292.q2;

import java.time.LocalDate;

public class CabinCrew extends Pilot {
    private String crewName;
    private String role;
    private String shift;

    public CabinCrew(int id, LocalDate c, LocalDate u, String airportName, String code, String location,
                     String airlineName, String airlineCode, String contactEmail,
                     String flightNumber, String departure, String destination, double baseFare,
                     String pilotName, String licenseNumber, int experienceYears,
                     String crewName, String role, String shift) {
        super(id, c, u, airportName, code, location, airlineName, airlineCode, contactEmail, flightNumber, departure, destination, baseFare, pilotName, licenseNumber, experienceYears);
        if (role == null || role.trim().isEmpty()) throw new IllegalArgumentException("role not empty");
        if (!"Day".equalsIgnoreCase(shift) && !"Night".equalsIgnoreCase(shift)) throw new IllegalArgumentException("shift = Day/Night");
        this.crewName = crewName;
        this.role = role;
        this.shift = shift;
    }
}
