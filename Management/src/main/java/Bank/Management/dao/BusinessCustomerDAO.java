package Bank.Management.dao;

import Bank.Management.dto.BusinessCustomerDTO;
import Bank.Management.cache.AccountCache;

import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;

public class BusinessCustomerDAO {

    private static ConcurrentHashMap<String, BusinessCustomerDTO> businessMap = new ConcurrentHashMap<>();
    private AccountCache<BusinessCustomerDTO> cache = new AccountCache<>();

    public boolean addCustomer(BusinessCustomerDTO customer) {

        if (customer == null) {
            throw new IllegalArgumentException("Customer cannot be null");
        }

        if (businessMap.containsKey(customer.getEmail())) {
            System.out.println("[DAO] Business account already exists with email: " + customer.getEmail());
            return false;
        }

        businessMap.put(customer.getEmail(), customer);
        cache.put(customer.getEmail(), customer);

        System.out.println("\n[DAO] Business Customer Added: " + customer);
        printAll();

        return true;
    }

    public void updateBalance(String email, double newBalance) {

        BusinessCustomerDTO customer = businessMap.get(email);

        if (customer != null) {
            customer.setBalance(newBalance);
            businessMap.put(email, customer);
            cache.update(email, customer);

            System.out.println("\n[DAO] Balance Updated for " + email + " -> New Balance: " + newBalance);
            printAll();

        } else {
            System.out.println("[DAO] Business account not found: " + email);
        }
    }

    public void deleteCustomer(String email) {

        BusinessCustomerDTO removed = businessMap.remove(email);
        cache.remove(email);

        if (removed != null) {
            System.out.println("\n[DAO] Business Customer Deleted: " + removed);
        } else {
            System.out.println("[DAO] Business account not found: " + email);
        }

        printAll();
    }

    public BusinessCustomerDTO getCustomer(String email) {

        BusinessCustomerDTO cached = cache.get(email);
        if (cached != null) {
            return cached;
        }

        BusinessCustomerDTO customer = businessMap.get(email);

        if (customer != null) {
            cache.put(email, customer);
        }

        return customer;
    }

    public Collection<BusinessCustomerDTO> getAllCustomers() {
        return businessMap.values();
    }

    public void printAll() {

        System.out.println("--- Business Map State ---");

        if (businessMap.isEmpty()) {
            System.out.println("  (No business customers)");
        } else {
            for (BusinessCustomerDTO c : businessMap.values()) {
                System.out.println("  " + c);
            }
        }

        System.out.println("--------------------------");
    }
}