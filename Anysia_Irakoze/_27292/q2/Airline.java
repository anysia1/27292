package _27292.q2;

import java.time.LocalDate;

public class Airline extends Airport {
    private String airlineName;
    private String airlineCode;
    private String contactEmail;

    public Airline(int id, LocalDate c, LocalDate u, String airportName, String code, String location,
                   String airlineName, String airlineCode, String contactEmail) {
        super(id, c, u, airportName, code, location);
        if (airlineCode == null || !airlineCode.matches("[A-Za-z]{2,4}")) throw new IllegalArgumentException("code 2-4 letters");
        if (contactEmail == null || !contactEmail.matches("^\\S+@\\S+\\.\\S+$")) throw new IllegalArgumentException("invalid email");
        this.airlineName = airlineName;
        this.airlineCode = airlineCode;
        this.contactEmail = contactEmail;
    }

    public String getAirlineName() { return airlineName; }
    public String getAirlineCode() { return airlineCode; }
}
