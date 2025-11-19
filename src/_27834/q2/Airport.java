package _27834.q2;

import java.time.LocalDate;

public class Airport extends Entity {
    private String airportName;
    private String code;
    private String location;

    public Airport(int id, LocalDate createdDate, LocalDate updatedDate,
                   String airportName, String code, String location) {
        super(id, createdDate, updatedDate);
        this.airportName = airportName;
        this.code = code;
        this.location = location;
    }

    public String getAirportName() {
        return airportName;
    }

    public void setAirportName(String airportName) {
        this.airportName = airportName;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        if (code == null || code.length() != 3 || !code.equals(code.toUpperCase())) {
            System.out.println("Code must be 3 uppercase letters -- 27834");
            return;
        }
        this.code = code;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}
