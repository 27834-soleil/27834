package _27834.q3;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        TaxRecord record = new TaxRecord(
                LocalDate.now(), LocalDate.now(),
                "RRA", "Kigali", "contact@rra.gov.rw",
                "Income Tax", 0.15, "ITX",
                "123456789", "John Doe", "Kigali",
                "Employer Ltd", "987654321", "0789123456",
                "Alice Smith", 3000.0, "987654321",
                "November", 5000.0,
                LocalDate.now(), 450.0,
                LocalDate.now(), 450.0,
                "REC-001", 450.0, 50.0
        );

        record.generateTaxRecord();
    }
}

