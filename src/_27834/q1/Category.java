package _27834.q1;

import java.time.LocalDate;

public class Category extends WareHouse {
    private String categoryName;
    private String categoryCode;


    public Category(int id, LocalDate createdDate, LocalDate updatedDate,
                    String warehouseName, String location, String contactNumber,
                    String categoryName, String categoryCode) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber);
        this.categoryName = categoryName;
        this.categoryCode = categoryCode;
    }


    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public String getCategoryCode() {
        return categoryCode;
    }

    public void setCategoryCode(String categoryCode) {
        if (!categoryCode.matches("[A-Za-z0-9]{3,}")) {
            System.out.println("Category code must be at least 3 alphanumeric characters -- 27834");
            return;
        }
        this.categoryCode = categoryCode;
    }


    public static void main(String[] args) {
        // Create Category object
        Category cat = new Category(
                27834,
                LocalDate.now(),
                LocalDate.now(),
                "Central Warehouse",
                "Kigali",
                "0791756444",
                "Electronics",
                "EL245"
        );

        System.out.println("ID: " + cat.getId());
        System.out.println("Created Date: " + cat.getCreatedDate());
        System.out.println("Updated Date: " + cat.getUpdatedDate());
        System.out.println("Warehouse Name: " + cat.getWarehouseName());
        System.out.println("Location: " + cat.getLocation());
        System.out.println("Contact Number: " + cat.getContactNumber());
        System.out.println("Category Name: " + cat.getCategoryName());
        System.out.println("Category Code: " + cat.getCategoryCode());

        cat.setCategoryCode("1");
    }
}

