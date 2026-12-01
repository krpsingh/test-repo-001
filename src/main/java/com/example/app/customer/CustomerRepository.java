package com.example.app.customer;

import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

/** [MOCK LLM] Customer persistence with search (FR-002). */
public interface CustomerRepository extends JpaRepository<Customer, UUID> {

    boolean existsByEmailNormalized(String emailNormalized);

    Page<Customer> findByNameContainingIgnoreCaseOrEmailContainingIgnoreCase(String name, String email,
                                                                             Pageable pageable);
}
