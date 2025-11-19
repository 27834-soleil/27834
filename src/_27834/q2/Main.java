package _27834.q2;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        System.out.println("Project is running!");


        Entity entity = new Entity(1, LocalDate.now(), LocalDate.now());
        System.out.println("Entity ID: " + entity.getId());

        Airport airport = new Airport(2, LocalDate.now(), LocalDate.now(), "Kigali Airport", "KGL", "Rwanda");
        System.out.println("Airport Name: " + airport.getAirportName());
    }
}

