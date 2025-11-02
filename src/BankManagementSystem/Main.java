package BankManagementSystem;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankSystemManager bank = new BankSystemManager();
        Admin admin = new Admin("admin", "1234");

        while (true) {
            System.out.println("\n===== BANK SYSTEM =====");
            System.out.println("1. Admin Login");
            System.out.println("2. Customer Login");
            System.out.println("3. Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                if (admin.login(sc)) {
                    System.out.println("✅ Admin logged in successfully.");
                    System.out.print("Add Customer Username: "); String u = sc.nextLine();
                    System.out.print("Password: "); String p = sc.nextLine();
                    System.out.print("Initial Balance: "); double b = sc.nextDouble();
                    sc.nextLine();
                    bank.addCustomer(new Customer(u, p, b));
                    System.out.println("Customer added!");
                } else {
                    System.out.println("Invalid admin credentials!");
                }
            } else if (choice == 2) {
                System.out.print("Enter username: "); String u = sc.nextLine();
                Customer c = bank.findCustomer(u);
                if (c != null && c.login(sc)) {
                    System.out.println(" Login successful!");
                    System.out.print("1-Deposit  2-Withdraw  3-Check Balance: "); int op = sc.nextInt();
                    if(op == 1) { System.out.print("Amount: "); c.getAccount().deposit(sc.nextDouble()); }
                    else if(op == 2) { System.out.print("Amount: "); c.getAccount().withdraw(sc.nextDouble()); }
                    else if(op == 3) { System.out.println("Balance: $" + c.getAccount().getBalance()); }
                } else {
                    System.out.println("Invalid credentials!");
                }
            } else break;
        }
        sc.close();
    }
}
