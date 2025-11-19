package _27834.q3;

import java.time.LocalDate;

public class Payment extends TaxAssessment {
    private LocalDate paymentDate;
    private double paymentAmount;

    // Constructor: ID is fixed as 27834
    public Payment(LocalDate createdDate, LocalDate updatedDate,
                   String authorityName, String region, String email,
                   String categoryName, double rate, String code,
                   String tin, String taxpayerName, String address,
                   String employerName, String employerTIN, String contact,
                   String employeeName, double salary, String employeeTIN,
                   String declarationMonth, double totalIncome,
                   LocalDate assessmentDate, double assessedTax,
                   LocalDate paymentDate, double paymentAmount) {
        super(27834, createdDate, updatedDate, authorityName, region, email, categoryName, rate, code, tin, taxpayerName, address,
                employerName, employerTIN, contact, employeeName, salary, employeeTIN, declarationMonth, totalIncome, assessmentDate, assessedTax);
        this.paymentDate = paymentDate;
        this.paymentAmount = paymentAmount;
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDate paymentDate) {
        this.paymentDate = paymentDate;
    }

    public double getPaymentAmount() {
        return paymentAmount;
    }

    public void setPaymentAmount(double paymentAmount) {
        if (paymentAmount <= 0) {
            System.out.println("Payment amount must be greater than 0");
            return;
        }
        this.paymentAmount = paymentAmount;
    }

    // Optional main method to test
    public static void main(String[] args) {
        Payment payment = new Payment(
                LocalDate.now(), LocalDate.now(),
                "Authority", "Region", "email@example.com",
                "Category", 0.15, "C123",
                "123456789", "TaxpayerName", "Address",
                "EmployerName", "987654321", "0789123456",
                "John Doe", 2500.0, "123456789",
                "November", 5000.0,
                LocalDate.now(), 750.0,
                LocalDate.now(), 750.0
        );

        System.out.println("ID: " + payment.getId()); // Always 27834
        System.out.println("Payment Date: " + payment.getPaymentDate());
        System.out.println("Payment Amount: " + payment.getPaymentAmount());
    }
}
