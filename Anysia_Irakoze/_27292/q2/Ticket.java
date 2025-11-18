package _27292.q2;

import java.time.LocalDate;
import java.util.Scanner;

public final class Ticket extends Payment {
    private String ticketNumber;
    private LocalDate issueDate;

    public Ticket(int id, LocalDate c, LocalDate u, String airportName, String code, String location,
                  String airlineName, String airlineCode, String contactEmail,
                  String flightNumber, String departure, String destination, double baseFare,
                  String pilotName, String licenseNumber, int experienceYears,
                  String crewName, String role, String shift,
                  String passengerName, int age, String gender, String contact,
                  LocalDate bookingDate, String seatNumber, String travelClass,
                  LocalDate paymentDate, String paymentMethod, double amountPaid,
                  String ticketNumber, LocalDate issueDate) {
        super(id, c, u, airportName, code, location, airlineName, airlineCode, contactEmail, flightNumber, departure, destination, baseFare, pilotName, licenseNumber, experienceYears, crewName, role, shift, passengerName, age, gender, contact, bookingDate, seatNumber, travelClass, paymentDate, paymentMethod, amountPaid);
        this.ticketNumber = ticketNumber;
        this.issueDate = issueDate;
    }

    public double calculateFare() {
        // alternative calculation for final ticket if needed
        return super.calculateFare();
    }

    public static void main(String[] args) {
        // sample ticket
        Ticket t = new Ticket(1, LocalDate.now(), LocalDate.now(), "Kigali Intl", "KGL", "Kigali", "RwandAir", "RW", "info@rwandair.com", "RA200", "KGL", "JNB", 400.0, "Captain", "LIC123", 5, "Crew1", "Attendant", "Day", "Alice", 28, "F", "0788123456", LocalDate.now(), "12A", "Economy", LocalDate.now(), "Card", 460.0, "TICK-0001", LocalDate.now());
        System.out.println("Ticket fare (calc) : " + t.calculateFare() + " 27292");
    }
}
