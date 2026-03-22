package org.example.baitapungdung;

public class Student extends Person {

    public Student(String name, int age, String studentId) {
        super.Person(name, age, studentId);
    }
    public void display() {
        System.out.println("Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Student: " + getStudentId());
    }
}
