package _27834.q1;

import java.time.LocalDate;

public class Supplier extends Category {
    private String supplierName;
    private String supplierEmail;
    private String supplierPhone;

    public Supplier(int id, LocalDate createdDate, LocalDate updatedDate,
                    String warehouseName, String location, String contactNumber,
                    String categoryName, String categoryCode,
                    String supplierName, String supplierEmail, String supplierPhone) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber, categoryName, categoryCode);
        this.supplierName = supplierName;
        this.supplierEmail = supplierEmail;
        this.supplierPhone = supplierPhone;
    }

    public String getSupplierName() { return supplierName; }
    public void setSupplierName(String supplierName) { this.supplierName = supplierName; }

    public String getSupplierEmail() { return supplierEmail; }
    public void setSupplierEmail(String supplierEmail) {
        if (supplierEmail == null || !supplierEmail.contains("@")) {
            System.out.println("Invalid email format -- 27834");
            return;
        }
        this.supplierEmail = supplierEmail;
    }

    public String getSupplierPhone() { return supplierPhone; }
    public void setSupplierPhone(String supplierPhone) {
        if (supplierPhone == null || supplierPhone.length() != 10) {
            System.out.println("Supplier phone must be exactly 10 digits -- 27834");
            return;
        }
        this.supplierPhone = supplierPhone;
    }

    public static void main(String[] args) {
        Supplier sup = new Supplier(
                27834,
                LocalDate.now(),
                LocalDate.now(),
                "Central Warehouse",
                "Kigali",
                "0791756444",
                "Electronics",
                "EL245",
                "Tech Supplier",
                "supplier@example.com",
                "0791756444"
        );

        System.out.println("ID: " + sup.getId());
        System.out.println("Created Date: " + sup.getCreatedDate());
        System.out.println("Updated Date: " + sup.getUpdatedDate());
        System.out.println("Warehouse Name: " + sup.getWarehouseName());
        System.out.println("Location: " + sup.getLocation());
        System.out.println("Contact Number: " + sup.getContactNumber());
        System.out.println("Category Name: " + sup.getCategoryName());
        System.out.println("Category Code: " + sup.getCategoryCode());
        System.out.println("Supplier Name: " + sup.getSupplierName());
        System.out.println("Supplier Email: " + sup.getSupplierEmail());
        System.out.println("Supplier Phone: " + sup.getSupplierPhone());

        // Test invalid values
        sup.setSupplierEmail("invalidemail");
        sup.setSupplierPhone("245");
    }
}
