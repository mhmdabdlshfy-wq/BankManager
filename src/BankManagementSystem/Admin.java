package BankManagementSystem;

import java.util.Scanner;

public class Admin extends User {

    public Admin(String username, String password) {
        super(username, password);
    }

    @Override
    public boolean login(Scanner sc) {
        System.out.print("Enter admin username: ");
        String u = sc.nextLine();
        System.out.print("Enter admin password: ");
        String p = sc.nextLine();
        return u.equals(username) && p.equals(password);
    }
}
