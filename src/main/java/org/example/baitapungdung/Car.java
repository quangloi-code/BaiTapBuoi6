package org.example.baitapungdung;

public class Car extends Vehicle {
    private int price;

    public Car(String brand, int year,int price){
        super(brand, year);
        this.price = price;

    }
    public void showInfo() {
        System.out.println("Brand: " + getBrand());
        System.out.println("Year: " + getYear());
        System.out.println("Price: " + this.price);
    }
}
