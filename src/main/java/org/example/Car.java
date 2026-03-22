package org.example;

public class Car extends Vehicle {

    private String type;

    public Car(String brand, int year) {
        super(brand, year);
    }
    public Car(String brand, int year, String type) {
        super(brand, year);
        this.type = type;
    }
    public void printInfo() {
        System.out.println("Brand: " + this.getBrand());
        System.out.println("Year: " + this.getYear());
        System.out.println("Type: " + this.type);
    }
}
