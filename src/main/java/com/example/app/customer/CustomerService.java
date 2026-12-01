package com.example.app.customer;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** [MOCK LLM] Customer use cases; the unique index is the final guard against concurrent duplicates. */
@Service
public class CustomerService {

    private final CustomerRepository customers;

    public CustomerService(CustomerRepository customers) {
        this.customers = customers;
    }

    @Transactional
    public Customer create(String name, String email) {
        if (customers.existsByEmailNormalized(Customer.normalize(email))) {
            throw new DuplicateEmailException(email);
        }
        return customers.saveAndFlush(new Customer(name, email));
    }
}
