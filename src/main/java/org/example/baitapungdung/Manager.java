package org.example.baitapungdung;

public class Manager extends Employee {
    private double bonus;

    public Manager (String name, double salary, double bonus) {
        super(name, salary);
        this.bonus = bonus;

    }
    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }
    public double totalSalary() {
        return getSalary() + bonus;
    }
    public void display() {
        System.out.println("Name: " + getName());
        System.out.println("Salary: " + getSalary());
        System.out.println("Bonus: " + this.bonus);
    }
}
