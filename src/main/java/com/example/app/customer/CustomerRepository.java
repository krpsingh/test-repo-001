package com.example.app.customer;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

/** [MOCK LLM] Customer persistence. */
public interface CustomerRepository extends JpaRepository<Customer, UUID> {

    boolean existsByEmailNormalized(String emailNormalized);
}
