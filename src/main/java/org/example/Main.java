package org.example;

import org.example.baitapungdung.*;
import org.example.baitapungdung.Car;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
//        Bai1:
//        Car car = new Car("Toyota",2022,"SUV");
//        car.printInfo();
//        Bai1:
//        Student stu = new Student("Loi", 20,"ad1254455");
//        Student stu1 = new Student("Ha", 20,"548s7d21");
//        stu1.display();
//        stu.display();
//        Bai2
//        Dog dog1 = new Dog("Mực", "Poodle");
//        Dog dog2 = new Dog("Vàng", "Chó ta");
//        dog1.inFo();
//        dog2.inFo();
//        Bai3
//        Car car1 = new Car("Toyota", 2022,20000000);
//        Car car2 = new Car("Honda", 2021, 50000000);
//        car1.showInfo();
//        car2.showInfo();
//        Bai4
//        Manager manager1 = new Manager("Nguyễn Văn An", 15000000, 5000000);
//        Manager manager2 = new Manager("Trần Thị Binh", 18000000, 7000000);
//
//        double total = manager1.totalSalary() + manager2.totalSalary();
//
//        System.out.println("Tổng lương của hai manager: " + total + " VND");
//        Bai5:
        SavingAccount acc1 = new SavingAccount("SA001", 1000000, 0.05);
        SavingAccount acc2 = new SavingAccount("SA002", 2000000, 0.06);


        acc1.deposit(500000);
        acc1.withdraw(200000);
        double interest1 = acc1.calculateInterest();
        System.out.println("Thông tin tài khoản:");
        System.out.println("Số tài khoản: " + acc1.getAccountNumber());
        System.out.println("Số dư: " + acc1.getBalance() + " VND");
        System.out.println("Lãi suất: " + (acc1.getInterestRate() * 100) + "%");
        System.out.println("Tiền lãi: " + interest1 + " VND");

        acc2.deposit(300000);
        acc2.withdraw(500000);
        double interest2 = acc2.calculateInterest();
        System.out.println("Thông tin tài khoản:");
        System.out.println("Số tài khoản: " + acc2.getAccountNumber());
        System.out.println("Số dư: " + acc2.getBalance() + " VND");
        System.out.println("Lãi suất: " + (acc2.getInterestRate() * 100) + "%");
        System.out.println("Tiền lãi: " + interest2 + " VND");
    }
}

