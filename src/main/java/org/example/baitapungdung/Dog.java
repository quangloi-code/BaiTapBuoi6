package org.example.baitapungdung;

public class Dog extends Anime {
    private String breed;

    public Dog(String name1, String breed) {
        super(name1);
        this.breed = breed;
    }

    public void inFo () {
        System.out.println("Ten: " + getName() + " Breed: " + this.breed);

    }
}
