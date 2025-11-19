package _27834.q1;

import java.time.LocalDate;

public class StockItem extends Product {
    private int quantityAvailable;
    private int reorderLevel;


    public StockItem(int id, LocalDate createdDate, LocalDate updatedDate,
                     String warehouseName, String location, String contactNumber,
                     String categoryName, String categoryCode,
                     String supplierName, String supplierEmail, String supplierPhone,
                     String productName, double unitPrice, int stockLimit,
                     int quantityAvailable, int reorderLevel) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber,
                categoryName, categoryCode, supplierName, supplierEmail, supplierPhone,
                productName, unitPrice, stockLimit);
        this.quantityAvailable = quantityAvailable;
        this.reorderLevel = reorderLevel;
    }


    public int getQuantityAvailable() { return quantityAvailable; }

    public void setQuantityAvailable(int quantityAvailable) {
        if (quantityAvailable < 0) {
            System.out.println("Quantity available cannot be negative -- 27834");
            return;
        }
        this.quantityAvailable = quantityAvailable;
    }

    public int getReorderLevel() { return reorderLevel; }

    public void setReorderLevel(int reorderLevel) {
        if (reorderLevel < 0) {
            System.out.println("Reorder level cannot be negative -- 27834");
            return;
        }
        this.reorderLevel = reorderLevel;
    }

    public static void main(String[] args) {
        StockItem item = new StockItem(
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
                "Laptop",
                500.0,
                100,
                50,
                10
        );

        System.out.println("ID: " + item.getId());
        System.out.println("Created Date: " + item.getCreatedDate());
        System.out.println("Updated Date: " + item.getUpdatedDate());
        System.out.println("Warehouse Name: " + item.getWarehouseName());
        System.out.println("Location: " + item.getLocation());
        System.out.println("Contact Number: " + item.getContactNumber());
        System.out.println("Category Name: " + item.getCategoryName());
        System.out.println("Category Code: " + item.getCategoryCode());
        System.out.println("Supplier Name: " + item.getSupplierName());
        System.out.println("Supplier Email: " + item.getSupplierEmail());
        System.out.println("Supplier Phone: " + item.getSupplierPhone());
        System.out.println("Product Name: " + item.getProductName());
        System.out.println("Unit Price: " + item.getUnitPrice());
        System.out.println("Stock Limit: " + item.getStockLimit());
        System.out.println("Quantity Available: " + item.getQuantityAvailable());
        System.out.println("Reorder Level: " + item.getReorderLevel());

        item.setQuantityAvailable(-5);
        item.setReorderLevel(-2);
    }
}
