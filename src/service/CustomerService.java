package service;

import model.Customer;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/**
 * Service class responsible for managing customers.
 * This class stores and retrieves customer information.
 */
public class CustomerService {

    // Singleton instance
    private static CustomerService instance;

    // Stores customers using email as key
    private final Map<String, Customer> customers = new HashMap<>();

    /**
     * Returns the single instance of CustomerService.
     */
    public static CustomerService getInstance() {

        if (instance == null) {
            instance = new CustomerService();
        }

        return instance;
    }

    /**
     * Adds a new customer to the system.
     */
    public void addCustomer(String email, String firstName, String lastName) {

        Customer customer = new Customer(firstName, lastName, email);

        customers.put(email, customer);
    }

    /**
     * Retrieves a customer by email.
     */
    public Customer getCustomer(String customerEmail) {

        return customers.get(customerEmail);
    }

    /**
     * Returns all registered customers.
     */
    public Collection<Customer> getAllCustomers() {

        return customers.values();
    }
}