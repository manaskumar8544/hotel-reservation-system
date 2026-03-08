package model;

/**
 * Represents a customer in the hotel reservation system.
 * Each customer has a first name, last name and email address.
 */
public class Customer {

    private final String firstName;
    private final String lastName;
    private final String email;

    /**
     * Constructor to create a Customer.
     * Validates email format using regular expression.
     */
    public Customer(String firstName, String lastName, String email) {

        if (!email.matches("^[^@]+@[^@]+\\.[^@]+$")) {
            throw new IllegalArgumentException("Invalid email format");
        }

        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    // Returns customer's first name
    public String getFirstName() {
        return firstName;
    }

    // Returns customer's last name
    public String getLastName() {
        return lastName;
    }

    // Returns customer's email
    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return "Customer: " + firstName + " " + lastName +
                "\nEmail: " + email;
    }
}