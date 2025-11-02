package BankManagementSystem;

import java.util.ArrayList;
import java.util.List;

public class BankSystemManager {
    private List<Customer> customers = new ArrayList<>();

    public void addCustomer(Customer c) { customers.add(c); }

    public void showAllCustomers() {
        if (customers.isEmpty()) {
            System.out.println("No customers found.");
            return;
        }
        for (Customer c : customers) {
            System.out.println("- " + c.toString());
        }
    }

    public void deleteCustomer(String username) {
        customers.removeIf(c -> c.username.equals(username));
        System.out.println("Customer deleted if existed.");
    }

    public Customer findCustomer(String username) {
        for (Customer c : customers) {
            if (c.username.equals(username)) return c;
        }
        return null;
    }
}
