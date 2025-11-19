package _27834.q3;

import java.time.LocalDate;

public class Entity {
    private int id;
    private LocalDate createdDate;
    private LocalDate updatedDate;

    // Constructor
    public Entity(int id, LocalDate createdDate, LocalDate updatedDate) {
        this.id = id;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
    }

    // Getters and setters
    public int getId() { return id; }
    public void setId(int id) {
        if (id <= 0) {
            System.out.println("ID must be greater than 0");
            return;
        }
        this.id = id;
    }

    public LocalDate getCreatedDate() { return createdDate; }
    public void setCreatedDate(LocalDate createdDate) { this.createdDate = createdDate; }

    public LocalDate getUpdatedDate() { return updatedDate; }
    public void setUpdatedDate(LocalDate updatedDate) { this.updatedDate = updatedDate; }

    // Main method to run Entity independently
    public static void main(String[] args) {
        Entity entity = new Entity(27834, LocalDate.now(), LocalDate.now());

        System.out.println("Entity Information:");
        System.out.println("ID: " + entity.getId());
        System.out.println("Created Date: " + entity.getCreatedDate());
        System.out.println("Updated Date: " + entity.getUpdatedDate());

        // Test setting invalid ID
        entity.setId(-5); // Should print warning
        System.out.println("After invalid update, ID: " + entity.getId());
    }
}
