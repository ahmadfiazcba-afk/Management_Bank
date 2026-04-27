package Bank.Management.dao;

import Bank.Management.cache.AccountCache;
import Bank.Management.dto.CustomerDTO;

import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;

public class CustomerDAO {

    private static ConcurrentHashMap<String, CustomerDTO> customerMap = new ConcurrentHashMap<>();
    private AccountCache<CustomerDTO> cache = new AccountCache<>();

    public boolean addCustomer(CustomerDTO customer) {


        if (customer == null) {
            throw new IllegalArgumentException("Customer cannot be null");
        }

        if (customerMap.containsKey(customer.getEmail())) {
            System.out.println("[DAO] Account already exists with email: " + customer.getEmail());
            return false;
        }

        customerMap.put(customer.getEmail(), customer);
        cache.put(customer.getEmail(), customer);

        System.out.println("\n[DAO] Customer Added: " + customer);
        printAll();

        return true;
    }

    public void updateBalance(String email, double newBalance) {

        CustomerDTO customer = customerMap.get(email);

        if (customer != null) {
            customer.setBalance(newBalance);
            customerMap.put(email, customer);
            cache.update(email, customer);

            System.out.println("\n[DAO] Balance Updated for " + email + " -> New Balance: " + newBalance);
            printAll();

        } else {
            System.out.println("[DAO] Account not found: " + email);
        }
    }

    public void deleteCustomer(String email) {

        CustomerDTO removed = customerMap.remove(email);
        cache.remove(email);

        if (removed != null) {
            System.out.println("\n[DAO] Customer Deleted: " + removed);
        } else {
            System.out.println("[DAO] Account not found: " + email);
        }

        printAll();
    }

    public CustomerDTO getCustomer(String email) {

        CustomerDTO cached = cache.get(email);
        if (cached != null) {
            return cached;
        }

        CustomerDTO customer = customerMap.get(email);

        if (customer != null) {
            cache.put(email, customer);
        }

        return customer;
    }

    public Collection<CustomerDTO> getAllCustomers() {
        return customerMap.values();
    }

    public void printAll() {

        System.out.println("--- Current Map State ---");

        if (customerMap.isEmpty()) {
            System.out.println("  (No customers)");
        } else {
            for (CustomerDTO c : customerMap.values()) {
                System.out.println("  " + c);
            }
        }

        System.out.println("-------------------------");
    }
}