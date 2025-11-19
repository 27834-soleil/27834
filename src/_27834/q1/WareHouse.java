package _27834.q1;

import java.time.LocalDate;

public class WareHouse extends Entity {
    private String warehouseName;
    private String location;
    private String contactNumber;


    public WareHouse(int id, LocalDate createdDate, LocalDate updatedDate,
                     String warehouseName, String location, String contactNumber) {
        super(id, createdDate, updatedDate);
        this.warehouseName = warehouseName;
        this.location = location;
        this.contactNumber = contactNumber;
    }


    public String getWarehouseName() {
        return warehouseName;
    }

    public void setWarehouseName(String warehouseName) {
        this.warehouseName = warehouseName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        if (contactNumber == null || contactNumber.length() != 10) {
            System.out.println("Phone number must be exactly 10 digits -- 27834");
            return;
        }
        this.contactNumber = contactNumber;
    }


    public static void main(String[] args) {

        WareHouse wh = new WareHouse(
                27834,
                LocalDate.now(),
                LocalDate.now(),
                "Central Warehouse",
                "Kigali",
                "0791756444"
        );

        System.out.println("ID: " + wh.getId());
        System.out.println("Created Date: " + wh.getCreatedDate());
        System.out.println("Updated Date: " + wh.getUpdatedDate());
        System.out.println("Warehouse Name: " + wh.getWarehouseName());
        System.out.println("Location: " + wh.getLocation());
        System.out.println("Contact Number: " + wh.getContactNumber());

        wh.setContactNumber("245");
    }
}
