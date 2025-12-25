package com.java.ch09java8features;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

/**
 * Demonstrates java.util.Optional using a Customer lookup.
 *
 * Interview rules:
 * - Optional makes "no result" explicit in a method's return type instead of returning null.
 * - Prefer map()/orElse()/ifPresent() over isPresent() + get().
 * - Use Optional as a return type, not for fields or method parameters.
 * - orElse() always evaluates its argument; orElseGet() evaluates it only when the Optional is empty.
 */
public class OptionalCustomerLookupDemo {

    static class Customer {
        private final String id;
        private final String name;
        private final String email; // may be null

        Customer(String id, String name, String email) {
            this.id = id;
            this.name = name;
            this.email = email;
        }

        String getId() {
            return id;
        }

        String getName() {
            return name;
        }

        Optional<String> getEmail() {
            return Optional.ofNullable(email);
        }
    }

    static class CustomerService {
        private final List<Customer> customers = Arrays.asList(
                new Customer("C101", "Arun", "arun@example.com"),
                new Customer("C102", "Ravi", null));

        Optional<Customer> findCustomerById(String customerId) {
            return customers.stream()
                    .filter(customer -> customer.getId().equals(customerId))
                    .findFirst();
        }
    }

    public static void main(String[] args) {
        CustomerService service = new CustomerService();

        // Value present: ifPresent() runs the action.
        service.findCustomerById("C101")
                .ifPresent(customer -> System.out.println("Found: " + customer.getName()));

        // Value absent: map() is skipped and orElse() supplies the default.
        String missingName = service.findCustomerById("C999")
                .map(Customer::getName)
                .orElse("Unknown customer");
        System.out.println(missingName);

        // Nullable field wrapped in Optional: no null check at the call site.
        String email = service.findCustomerById("C102")
                .flatMap(Customer::getEmail)
                .orElseGet(() -> "no-email-on-file");
        System.out.println("Email: " + email);
    }
}
