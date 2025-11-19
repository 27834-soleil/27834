package _27834.q3;

import java.time.LocalDate;

public class Employee extends Employer {
    private String employeeName;
    private double salary;
    private String employeeTIN;

    // Constructor: ID is fixed as 27834
    public Employee(LocalDate createdDate, LocalDate updatedDate,
                    String authorityName, String region, String email,
                    String categoryName, double rate, String code,
                    String tin, String taxpayerName, String address,
                    String employerName, String employerTIN, String contact,
                    String employeeName, double salary, String employeeTIN) {
        super(27834, createdDate, updatedDate, authorityName, region, email,
                categoryName, rate, code, tin, taxpayerName, address,
                employerName, employerTIN, contact);
        this.employeeName = employeeName;
        this.salary = salary;
        this.employeeTIN = employeeTIN;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        if (salary <= 0) {
            System.out.println("Salary must be greater than 0");
            return;
        }
        this.salary = salary;
    }

    public String getEmployeeTIN() {
        return employeeTIN;
    }

    public void setEmployeeTIN(String employeeTIN) {
        if (employeeTIN == null || !employeeTIN.matches("\\d{9}")) {
            System.out.println("Employee TIN must be exactly 9 digits");
            return;
        }
        this.employeeTIN = employeeTIN;
    }

    // Test main method: all results show ID = 27834
    public static void main(String[] args) {
        Employee emp = new Employee(
                LocalDate.now(), LocalDate.now(),
                "Authority", "Region", "email@example.com",
                "Category", 100.0, "C123",
                "123456789", "TaxpayerName", "Address",
                "EmployerName", "987654321", "Contact",
                "John Doe", 2500.0, "123456789"
        );

        System.out.println("ID: " + emp.getId()); // Always 27834
        System.out.println("Employee Name: " + emp.getEmployeeName());
        System.out.println("Salary: " + emp.getSalary());
        System.out.println("TIN: " + emp.getEmployeeTIN());

        emp.setSalary(-500);       // Validation test
        emp.setEmployeeTIN("123"); // Validation test
    }
}
