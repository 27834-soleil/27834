package _27834.q1;

import java.time.LocalDate;

public class Inventory extends Sale {
    private int totalItems;
    private double stockValue;

    public Inventory(int id, LocalDate createdDate, LocalDate updatedDate,
                     String warehouseName, String location, String contactNumber,
                     String categoryName, String categoryCode,
                     String supplierName, String supplierEmail, String supplierPhone,
                     String productName, double unitPrice, int stockLimit,
                     int quantityAvailable, int reorderLevel,
                     LocalDate purchaseDate, int purchasedQuantity, String supplierNameUsed,
                     LocalDate saleDate, int soldQuantity, String customerName,
                     int totalItems, double stockValue) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber,
                categoryName, categoryCode, supplierName, supplierEmail, supplierPhone,
                productName, unitPrice, stockLimit, quantityAvailable, reorderLevel,
                purchaseDate, purchasedQuantity, supplierNameUsed,
                saleDate, soldQuantity, customerName);
        this.totalItems = totalItems;
        this.stockValue = stockValue;
    }

    public int getTotalItems() { return totalItems; }

    public void setTotalItems(int totalItems) {
        if (totalItems < 0) {
            System.out.println("Total items cannot be negative -- 27834");
            return;
        }
        this.totalItems = totalItems;
    }

    public double getStockValue() { return stockValue; }

    public void setStockValue(double stockValue) {
        if (stockValue < 0) {
            System.out.println("Stock value cannot be negative -- 27834");
            return;
        }
        this.stockValue = stockValue;
    }

    public static void main(String[] args) {
        Inventory inv = new Inventory(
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
                10,
                LocalDate.now(),
                20,
                "Tech Supplier",
                LocalDate.now(),
                15,
                "soleil sol",
                100,
                50000.0
        );

        System.out.println("Total Items: " + inv.getTotalItems());
        System.out.println("Stock Value: " + inv.getStockValue());

        inv.setTotalItems(-5);
        inv.setStockValue(-100);
    }
}

