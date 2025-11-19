package _27834.q3;

import java.time.LocalDate;

public class TaxCategory extends TaxAuthority {
    private String categoryName;
    private double rate;
    private String code;

    // Constructor: ID is fixed as 27834
    public TaxCategory(LocalDate createdDate, LocalDate updatedDate,
                       String authorityName, String region, String email,
                       String categoryName, double rate, String code) {
        super(createdDate, updatedDate, authorityName, region, email);
        this.categoryName = categoryName;
        this.rate = rate;
        this.code = code;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        if (rate <= 0) {
            System.out.println("Rate must be greater than 0");
            return;
        }
        this.rate = rate;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        if (code == null || code.length() < 3) {
            System.out.println("Code must be at least 3 characters");
            return;
        }
        this.code = code;
    }

    // Optional main method to test
    public static void main(String[] args) {
        TaxCategory tc = new TaxCategory(
                LocalDate.now(), LocalDate.now(),
                "Rwanda Revenue Authority", "Kigali", "contact@rra.gov.rw",
                "Income Tax", 0.15, "ITX"
        );

        System.out.println("ID: " + tc.getId()); // Always 27834
        System.out.println("Category Name: " + tc.getCategoryName());
        System.out.println("Rate: " + tc.getRate());
        System.out.println("Code: " + tc.getCode());
    }
}

