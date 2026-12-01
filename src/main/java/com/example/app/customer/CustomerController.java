package com.example.app.customer;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.net.URI;
import java.time.Instant;
import java.util.UUID;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** [MOCK LLM] Customer API (FR-001, BR-001). */
@RestController
@RequestMapping("/api/v1/customers")
public class CustomerController {

    private final CustomerService service;

    public CustomerController(CustomerService service) {
        this.service = service;
    }

    public record CreateCustomerRequest(@NotBlank @Size(max = 200) String name,
                                        @NotBlank @Email @Size(max = 320) String email) {
    }

    public record CustomerResponse(UUID id, String name, String email, Instant createdAt) {
        static CustomerResponse of(Customer c) {
            return new CustomerResponse(c.getId(), c.getName(), c.getEmail(), c.getCreatedAt());
        }
    }

    @PostMapping
    public ResponseEntity<CustomerResponse> create(@Valid @RequestBody CreateCustomerRequest request) {
        Customer created = service.create(request.name(), request.email());
        return ResponseEntity.created(URI.create("/api/v1/customers/" + created.getId()))
                .body(CustomerResponse.of(created));
    }

    @ExceptionHandler({DuplicateEmailException.class, DataIntegrityViolationException.class})
    public ProblemDetail duplicate() {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT,
                "A customer with this email already exists");
        problem.setProperty("code", "EMAIL_ALREADY_EXISTS");
        return problem;
    }
}
