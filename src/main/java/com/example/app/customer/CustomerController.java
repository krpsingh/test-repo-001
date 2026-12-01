package com.example.app.customer;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.net.URI;
import java.time.Instant;
import java.util.List;
import java.util.UUID;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/** [MOCK LLM] Customer API (FR-001, FR-002, BR-001). */
@RestController
@RequestMapping("/api/v1/customers")
public class CustomerController {

    private static final int MAX_PAGE_SIZE = 100;

    private final CustomerService service;
    private final CustomerRepository customers;

    public CustomerController(CustomerService service, CustomerRepository customers) {
        this.service = service;
        this.customers = customers;
    }

    public record CreateCustomerRequest(@NotBlank @Size(max = 200) String name,
                                        @NotBlank @Email @Size(max = 320) String email) {
    }

    public record CustomerResponse(UUID id, String name, String email, Instant createdAt) {
        static CustomerResponse of(Customer c) {
            return new CustomerResponse(c.getId(), c.getName(), c.getEmail(), c.getCreatedAt());
        }
    }

    public record CustomerPage(List<CustomerResponse> content, int page, int size, long totalElements) {
    }

    @PostMapping
    public ResponseEntity<CustomerResponse> create(@Valid @RequestBody CreateCustomerRequest request) {
        Customer created = service.create(request.name(), request.email());
        return ResponseEntity.created(URI.create("/api/v1/customers/" + created.getId()))
                .body(CustomerResponse.of(created));
    }

    @GetMapping
    public CustomerPage search(@RequestParam(defaultValue = "") String q,
                               @RequestParam(defaultValue = "0") int page,
                               @RequestParam(defaultValue = "20") int size) {
        PageRequest request = PageRequest.of(Math.max(0, page), Math.clamp(size, 1, MAX_PAGE_SIZE),
                Sort.by("name"));
        Page<Customer> result = customers.findByNameContainingIgnoreCaseOrEmailContainingIgnoreCase(q, q, request);
        return new CustomerPage(result.map(CustomerResponse::of).getContent(), result.getNumber(), result.getSize(),
                result.getTotalElements());
    }

    @ExceptionHandler({DuplicateEmailException.class, DataIntegrityViolationException.class})
    public ProblemDetail duplicate() {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT,
                "A customer with this email already exists");
        problem.setProperty("code", "EMAIL_ALREADY_EXISTS");
        return problem;
    }
}
