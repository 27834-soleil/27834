package _27834.q1;

import java.time.LocalDate;

public class Purchase extends StockItem {
    private LocalDate purchaseDate;
    private int purchasedQuantity;
    private String supplierNameUsed;

    public Purchase(int id, LocalDate createdDate, LocalDate updatedDate,
                    String warehouseName, String location, String contactNumber,
                    String categoryName, String categoryCode,
                    String supplierName, String supplierEmail, String supplierPhone,
                    String productName, double unitPrice, int stockLimit,
                    int quantityAvailable, int reorderLevel,
                    LocalDate purchaseDate, int purchasedQuantity, String supplierNameUsed) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber,
                categoryName, categoryCode, supplierName, supplierEmail, supplierPhone,
                productName, unitPrice, stockLimit, quantityAvailable, reorderLevel);
        this.purchaseDate = purchaseDate;
        this.purchasedQuantity = purchasedQuantity;
        this.supplierNameUsed = supplierNameUsed;
    }

    public LocalDate getPurchaseDate() { return purchaseDate; }

    public void setPurchaseDate(LocalDate purchaseDate) {
        if (purchaseDate == null) {
            System.out.println("Purchase date cannot be null -- 27834");
            return;
        }
        this.purchaseDate = purchaseDate;
    }

    public int getPurchasedQuantity() { return purchasedQuantity; }

    public void setPurchasedQuantity(int purchasedQuantity) {
        if (purchasedQuantity <= 0) {
            System.out.println("Purchased quantity must be greater than 0 -- 27834");
            return;
        }
        this.purchasedQuantity = purchasedQuantity;
    }

    public String getSupplierNameUsed() { return supplierNameUsed; }

    public void setSupplierNameUsed(String supplierNameUsed) {
        this.supplierNameUsed = supplierNameUsed;
    }

    public static void main(String[] args) {
        Purchase purchase = new Purchase(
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
                "Tech Supplier"
        );

        System.out.println("Purchase Date: " + purchase.getPurchaseDate());
        System.out.println("Purchased Quantity: " + purchase.getPurchasedQuantity());
        System.out.println("Supplier Used: " + purchase.getSupplierNameUsed());

        // Test invalid values
        purchase.setPurchaseDate(null);
        purchase.setPurchasedQuantity(0);
    }
}

