package _27834.q1;

import java.time.LocalDate;

public class Product extends Supplier {
    private String productName;
    private double unitPrice;
    private int stockLimit;

    public Product(int id, LocalDate createdDate, LocalDate updatedDate,
                   String warehouseName, String location, String contactNumber,
                   String categoryName, String categoryCode,
                   String supplierName, String supplierEmail, String supplierPhone,
                   String productName, double unitPrice, int stockLimit) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber, categoryName, categoryCode,
                supplierName, supplierEmail, supplierPhone);
        this.productName = productName;
        this.unitPrice = unitPrice;
        this.stockLimit = stockLimit;
    }

    public String getProductName() { return productName; }

    public void setProductName(String productName) { this.productName = productName; }

    public double getUnitPrice() { return unitPrice; }

    public void setUnitPrice(double unitPrice) {
        if (unitPrice <= 0) {
            System.out.println("Unit price must be greater than 0 -- 27834");
            return;
        }
        this.unitPrice = unitPrice;
    }

    public int getStockLimit() { return stockLimit; }

    public void setStockLimit(int stockLimit) {
        if (stockLimit < 0) {
            System.out.println("Stock limit cannot be negative -- 27834");
            return;
        }
        this.stockLimit = stockLimit;
    }


    public static void main(String[] args) {
        Product p = new Product(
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
                "0791756444",
                "laptop",
                500.0,
                100
        );

        System.out.println("ID: " + p.getId());
        System.out.println("Created Date: " + p.getCreatedDate());
        System.out.println("Updated Date: " + p.getUpdatedDate());
        System.out.println("Warehouse Name: " + p.getWarehouseName());
        System.out.println("Location: " + p.getLocation());
        System.out.println("Contact Number: " + p.getContactNumber());
        System.out.println("Category Name: " + p.getCategoryName());
        System.out.println("Category Code: " + p.getCategoryCode());
        System.out.println("Supplier Name: " + p.getSupplierName());
        System.out.println("Supplier Email: " + p.getSupplierEmail());
        System.out.println("Supplier Phone: " + p.getSupplierPhone());
        System.out.println("Product Name: " + p.getProductName());
        System.out.println("Unit Price: " + p.getUnitPrice());
        System.out.println("Stock Limit: " + p.getStockLimit());

        p.setUnitPrice(-5);
        p.setStockLimit(-10);
    }
}
