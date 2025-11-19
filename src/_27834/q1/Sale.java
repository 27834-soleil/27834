package _27834.q1;

import java.time.LocalDate;

public class Sale extends Purchase {
    private LocalDate saleDate;
    private int soldQuantity;
    private String customerName;

    public Sale(int id, LocalDate createdDate, LocalDate updatedDate,
                String warehouseName, String location, String contactNumber,
                String categoryName, String categoryCode,
                String supplierName, String supplierEmail, String supplierPhone,
                String productName, double unitPrice, int stockLimit,
                int quantityAvailable, int reorderLevel,
                LocalDate purchaseDate, int purchasedQuantity, String supplierNameUsed,
                LocalDate saleDate, int soldQuantity, String customerName) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber,
                categoryName, categoryCode, supplierName, supplierEmail, supplierPhone,
                productName, unitPrice, stockLimit, quantityAvailable, reorderLevel,
                purchaseDate, purchasedQuantity, supplierNameUsed);
        this.saleDate = saleDate;
        this.soldQuantity = soldQuantity;
        this.customerName = customerName;
    }

    public LocalDate getSaleDate() { return saleDate; }

    public void setSaleDate(LocalDate saleDate) {
        if (saleDate == null) {
            System.out.println("Sale date cannot be null -- 27834");
            return;
        }
        this.saleDate = saleDate;
    }

    public int getSoldQuantity() { return soldQuantity; }

    public void setSoldQuantity(int soldQuantity) {
        if (soldQuantity <= 0) {
            System.out.println("Sold quantity must be greater than 0 -- 27834");
            return;
        }
        this.soldQuantity = soldQuantity;
    }

    public String getCustomerName() { return customerName; }

    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public static void main(String[] args) {
        Sale sale = new Sale(
                27834,
                LocalDate.now(),
                LocalDate.now(),
                "Central Warehouse",
                "Kigali",
                "0791756444",
                "Electronics",
                "ELE123",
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
                "Soleil sol"
        );

        System.out.println("Sale Date: " + sale.getSaleDate());
        System.out.println("Sold Quantity: " + sale.getSoldQuantity());
        System.out.println("Customer Name: " + sale.getCustomerName());


        sale.setSaleDate(null);
        sale.setSoldQuantity(0);
    }
}

