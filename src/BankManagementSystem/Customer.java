package BankManagementSystem;

import java.util.Scanner;

public class Customer extends User {
    private Account account;

    public Customer(String username, String password, double balance) {
        super(username, password);
        this.account = new Account(balance);
    }

    public Account getAccount() {
        return account;
    }

    @Override
    public boolean login(Scanner sc) {
        System.out.print("Enter username: ");
        String u = sc.nextLine();
        System.out.print("Enter password: ");
        String p = sc.nextLine();
        return u.equals(username) && p.equals(password);
    }

    @Override
    public String toString() {
        return username + " | Balance: $" + account.getBalance();
    }
}
