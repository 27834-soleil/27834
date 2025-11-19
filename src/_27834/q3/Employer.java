package _27834.q3;

import java.time.LocalDate;

public class Employer extends Taxpayer {
    private String employerName;
    private String employerTIN;
    private String contact;

    // Constructor: ID is fixed as 27834
    public Employer(LocalDate createdDate, LocalDate updatedDate,
                    String authorityName, String region, String email,
                    String categoryName, double rate, String code,
                    String tin, String taxpayerName, String address,
                    String employerName, String employerTIN, String contact) {
        super(27834, createdDate, updatedDate, authorityName, region, email,
                categoryName, rate, code, tin, taxpayerName, address);
        this.employerName = employerName;
        this.employerTIN = employerTIN;
        this.contact = contact;
    }

    public String getEmployerName() {
        return employerName;
    }

    public void setEmployerName(String employerName) {
        this.employerName = employerName;
    }

    public String getEmployerTIN() {
        return employerTIN;
    }

    public void setEmployerTIN(String employerTIN) {
        if (employerTIN == null || !employerTIN.matches("\\d{9}")) {
            System.out.println("Employer TIN must be exactly 9 digits");
            return;
        }
        this.employerTIN = employerTIN;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        if (contact == null || !contact.matches("\\d{10}")) {
            System.out.println("Contact must be exactly 10 digits");
            return;
        }
        this.contact = contact;
    }

    // Test main method
    public static void main(String[] args) {
        Employer emp = new Employer(
                LocalDate.now(), LocalDate.now(),
                "Authority", "Region", "email@example.com",
                "Category", 100.0, "C123",
                "123456789", "TaxpayerName", "Address",
                "EmployerName", "987654321", "0789123456"
        );

        System.out.println("ID: " + emp.getId()); // Always 27834
        System.out.println("Employer Name: " + emp.getEmployerName());
        System.out.println("Employer TIN: " + emp.getEmployerTIN());
        System.out.println("Contact: " + emp.getContact());

        emp.setEmployerTIN("123");     // Validation test
        emp.setContact("12345");       // Validation test
    }
}

