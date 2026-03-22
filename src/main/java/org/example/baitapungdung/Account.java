package org.example.baitapungdung;

public class Account {
        private String accountNumber;
        private double balance;

        public Account(String accountNumber, double balance) {
            this.accountNumber = accountNumber;
            this.balance = balance;
        }

        public String getAccountNumber() {
            return accountNumber;
        }

        public void setAccountNumber(String accountNumber) {
            this.accountNumber = accountNumber;
        }

        public double getBalance() {
            return balance;
        }

        public void setBalance(double balance) {
            this.balance = balance;
        }

        public void deposit(double amount) {
            if (amount > 0) {
                balance += amount;
                System.out.println("Nạp thành công: " + amount + " VND");
            } else {
                System.out.println("Số tiền nạp phải lớn hơn 0.");
            }
        }

        public void withdraw(double amount) {
            if (amount > 0 && amount <= balance) {
                balance = balance - amount;
                System.out.println("Rút thành công: " + amount + " VND");
            } else if (amount <= 0) {
                System.out.println("Số tiền rút phải lớn hơn 0.");
            } else {
                System.out.println("Số dư không đủ để rút.");
            }
        }
}

