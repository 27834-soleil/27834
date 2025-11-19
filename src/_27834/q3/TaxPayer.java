package _27834.q3;

import java.time.LocalDate;

public class Taxpayer extends TaxCategory {
    private String tin;
    private String taxpayerName;
    private String address;

    // Constructor: ID is fixed as 27834
    public Taxpayer(LocalDate createdDate, LocalDate updatedDate,
                    String authorityName, String region, String email,
                    String categoryName, double rate, String code,
                    String tin, String taxpayerName, String address) {
        super(createdDate, updatedDate, authorityName, region, email, categoryName, rate, code);
        this.tin = tin;
        this.taxpayerName = taxpayerName;
        this.address = address;
    }

    public String getTin() {
        return tin;
    }

    public void setTin(String tin) {
        if (tin == null || !tin.matches("\\d{9}")) {
            System.out.println("TIN must be exactly 9 digits");
            return;
        }
        this.tin = tin;
    }

    public String getTaxpayerName() {
        return taxpayerName;
    }

    public void setTaxpayerName(String taxpayerName) {
        if (taxpayerName == null || taxpayerName.trim().isEmpty()) {
            System.out.println("Taxpayer name cannot be empty");
            return;
        }
        this.taxpayerName = taxpayerName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        if (address == null || address.trim().isEmpty()) {
            System.out.println("Address cannot be empty");
            return;
        }
        this.address = address;
    }

    // Optional main method for testing
    public static void main(String[] args) {
        Taxpayer tp = new Taxpayer(
                LocalDate.now(), LocalDate.now(),
                "RRA", "Kigali", "contact@rra.gov.rw",
                "Income Tax", 0.15, "ITX",
                "123456789", "John Doe", "Kigali, Rwanda"
        );

        System.out.println("ID: " + tp.getId()); // Always 27834
        System.out.println("TIN: " + tp.getTin());
        System.out.println("Taxpayer Name: " + tp.getTaxpayerName());
        System.out.println("Address: " + tp.getAddress());
    }
}

