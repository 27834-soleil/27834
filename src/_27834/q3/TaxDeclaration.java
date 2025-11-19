package _27834.q3;

import java.time.LocalDate;

public class TaxDeclaration extends Employee {
    private String declarationMonth;
    private double totalIncome;

    // Constructor: ID is fixed as 27834
    public TaxDeclaration(LocalDate createdDate, LocalDate updatedDate,
                          String authorityName, String region, String email,
                          String categoryName, double rate, String code,
                          String tin, String taxpayerName, String address,
                          String employerName, String employerTIN, String contact,
                          String employeeName, double salary, String employeeTIN,
                          String declarationMonth, double totalIncome) {
        super(createdDate, updatedDate, authorityName, region, email, categoryName, rate, code,
                tin, taxpayerName, address, employerName, employerTIN, contact, employeeName, salary, employeeTIN);
        this.declarationMonth = declarationMonth;
        this.totalIncome = totalIncome;
    }

    public String getDeclarationMonth() {
        return declarationMonth;
    }

    public void setDeclarationMonth(String declarationMonth) {
        this.declarationMonth = declarationMonth;
    }

    public double getTotalIncome() {
        return totalIncome;
    }

    public void setTotalIncome(double totalIncome) {
        if (totalIncome < 0) {
            System.out.println("Total income cannot be negative");
            return;
        }
        this.totalIncome = totalIncome;
    }

    // Optional main method for testing
    public static void main(String[] args) {
        TaxDeclaration td = new TaxDeclaration(
                LocalDate.now(), LocalDate.now(),
                "Authority", "Region", "email@example.com",
                "Category", 0.15, "C123",
                "123456789", "TaxpayerName", "Address",
                "EmployerName", "987654321", "0789123456",
                "John Doe", 2500.0, "123456789",
                "November", 5000.0
        );

        System.out.println("ID: " + td.getId()); // Always 27834
        System.out.println("Declaration Month: " + td.getDeclarationMonth());
        System.out.println("Total Income: " + td.getTotalIncome());
    }
}
