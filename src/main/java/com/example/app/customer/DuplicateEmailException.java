package com.example.app.customer;

/** [MOCK LLM] BR-001 violation. */
public class DuplicateEmailException extends RuntimeException {

    public DuplicateEmailException(String email) {
        super("A customer with this email already exists");
    }
}
