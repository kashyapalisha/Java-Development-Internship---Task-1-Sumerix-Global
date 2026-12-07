package parte_oop;

public class Vehicle {

    String brand;
    String model;
    int year;

    Vehicle(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    void start() {
        System.out.println("The vehicle has started.");
    }

    void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
    }

    public static void main(String[] args) {

        Vehicle v1 = new Vehicle("Honda", "City", 2024);

        v1.displayDetails();
        v1.start();
    }
}
