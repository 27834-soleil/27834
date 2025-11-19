package _27834.q3;

import java.time.LocalDate;

public class TaxAssessment extends TaxDeclaration {
    private LocalDate assessmentDate;
    private double assessedTax;

    // Constructor: ID is fixed as 27834
    public TaxAssessment(LocalDate createdDate, LocalDate updatedDate,
                         String authorityName, String region, String email,
                         String categoryName, double rate, String code,
                         String tin, String taxpayerName, String address,
                         String employerName, String employerTIN, String contact,
                         String employeeName, double salary, String employeeTIN,
                         String declarationMonth, double totalIncome,
                         LocalDate assessmentDate, double assessedTax) {
        super(27834, createdDate, updatedDate, authorityName, region, email,
                categoryName, rate, code, tin, taxpayerName, address,
                employerName, employerTIN, contact, employeeName, salary, employeeTIN,
                declarationMonth, totalIncome);
        this.assessmentDate = assessmentDate;
        this.assessedTax = assessedTax;
    }

    public LocalDate getAssessmentDate() {
        return assessmentDate;
    }

    public void setAssessmentDate(LocalDate assessmentDate) {
        this.assessmentDate = assessmentDate;
    }

    public double getAssessedTax() {
        return assessedTax;
    }

    public void setAssessedTax(double assessedTax) {
        if (assessedTax < 0) {
            System.out.println("Assessed tax cannot be negative");
            return;
        }
        this.assessedTax = assessedTax;
    }

    // Optional main method to test
    public static void main(String[] args) {
        TaxAssessment ta = new TaxAssessment(
                LocalDate.now(), LocalDate.now(),
                "Authority", "Region", "email@example.com",
                "Category", 0.15, "C123",
                "123456789", "TaxpayerName", "Address",
                "EmployerName", "987654321", "0789123456",
                "John Doe", 2500.0, "123456789",
                "November", 5000.0,
                LocalDate.now(), 750.0
        );

        System.out.println("ID: " + ta.getId()); // Always 27834
        System.out.println("Assessment Date: " + ta.getAssessmentDate());
        System.out.println("Assessed Tax: " + ta.getAssessedTax());
    }
}

