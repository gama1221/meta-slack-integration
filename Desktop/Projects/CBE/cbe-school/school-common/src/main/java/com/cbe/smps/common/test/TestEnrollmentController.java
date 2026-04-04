package com.cbe.smps.common.test;

import com.cbe.smps.common.config.R;
import com.cbe.smps.common.errors.SchoolErrorCode;
import com.cbe.smps.common.exceptions.*;
//import com.cbe.smps.enrollment.dto.EnrollmentRequest;
//import com.cbe.smps.enrollment.dto.EnrollmentResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Slf4j
@RestController
@RequestMapping("/enrollment")
public class TestEnrollmentController {

    // Simple in-memory storage - NO DATABASE NEEDED!
    private final Map<String, EnrollmentResponse> storage = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    /**
     * Test successful enrollment
     */
    @PostMapping
    public R<EnrollmentResponse> enroll(@RequestBody EnrollmentRequest request) {
        log.info("Testing enrollment for: {}", request.getStudentName());

        // Test VE001 - Missing student name
        if (request.getStudentName() == null || request.getStudentName().trim().isEmpty()) {
            throw new ValidationException(SchoolErrorCode.VE001, "Student name is required");
        }

        // Test VE002 - Invalid date of birth
        if (request.getDateOfBirth() == null || request.getDateOfBirth().isEmpty()) {
            throw new ValidationException(SchoolErrorCode.VE002, "Date of birth is required (YYYY-MM-DD)");
        }

        // Test DI001 - Duplicate email
        if (isDuplicateEmail(request.getEmail())) {
            throw new EnrollmentException(SchoolErrorCode.DI001,
                    "Student with email " + request.getEmail() + " already exists");
        }

        // Create response (no database needed)
        EnrollmentResponse response = new EnrollmentResponse();
        response.setId(String.valueOf(idGenerator.getAndIncrement()));
        response.setStudentName(request.getStudentName());
        response.setEmail(request.getEmail());
        response.setRegistrationNumber(generateRegistrationNumber());
        response.setStatus("ENROLLED");
        response.setEnrolledAt(LocalDateTime.now());

        // Store in memory
        storage.put(response.getId(), response);

        return R.ok(response, "Enrollment successful");
    }

    /**
     * Test validation error with multiple fields
     */
    @PostMapping("/validate")
    public R<Void> testValidationErrors(@RequestBody Map<String, Object> data) {
        Map<String, Object> errors = new HashMap<>();

        if (data.get("name") == null) {
            errors.put("name", "Name is required");
        }
        if (data.get("email") == null) {
            errors.put("email", "Email is required");
        }
        if (data.get("age") == null) {
            errors.put("age", "Age is required");
        }

        if (!errors.isEmpty()) {
            // Throw exception instead of returning R
            ValidationException ex = new ValidationException(SchoolErrorCode.VE001, "Validation failed");
            ex.getValidationErrors().putAll(errors);
            throw ex;
        }

        return R.ok(null, "Validation passed");
    }
    /**
     * Test payment error
     */
    @PostMapping("/payment")
    public R<Void> testPaymentError(@RequestBody PaymentRequest request) {
        // Test PE001 - Payment gateway failure
        if (request.getAmount() > 10000) {
            throw new PaymentException(SchoolErrorCode.PE001,
                    "Payment gateway timeout for amount: " + request.getAmount())
                    .withTransactionId("TXN-" + System.currentTimeMillis());
        }

        // Test PE002 - Insufficient funds
        if (request.getAmount() > request.getBalance()) {
            throw new PaymentException(SchoolErrorCode.PE002,
                    "Insufficient funds. Available: " + request.getBalance())
                    .withTransactionId("TXN-" + System.currentTimeMillis());
        }
        log.info("Payment processed successfully.....");
        return R.ok(null, "Payment processed successfully");
    }

    /**
     * Test authentication error
     */
    @PostMapping("/login")
    public R<Void> testAuthentication(@RequestBody LoginRequest request) {
        // Test AE001 - Invalid credentials
        if (!"admin".equals(request.getUsername()) || !"password".equals(request.getPassword())) {
            throw new AuthenticationException("Invalid username or password")
                    .withUsername(request.getUsername());
        }

        return R.ok(null, "Login successful");
    }

    /**
     * Test authorization error
     */
    @GetMapping("/admin/{id}")
    public R<EnrollmentResponse> testAuthorization(@PathVariable String id,
                                                   @RequestHeader("X-User-Role") String role) {
        // Test AE002 - Unauthorized access
        if (!"ADMIN".equals(role)) {
            throw new AuthorizationException(SchoolErrorCode.AE002,
                    "Only administrators can access this resource")
                    .withRole(role, "ADMIN");
        }

        EnrollmentResponse response = storage.get(id);
        if (response == null) {
            throw new EnrollmentException(SchoolErrorCode.SE001, "Enrollment not found");
        }

        return R.ok(response);
    }

    /**
     * Test communication error
     */
    @PostMapping("/notify")
    public R<Void> testCommunication(@RequestBody NotificationRequest request) {
        // Test NE001 - Notification failure
        if (request.getEmail() == null || request.getEmail().isEmpty()) {
            throw new CommunicationException(
                    SchoolErrorCode.NE001,
                    "Failed to send notification",
                    request.getEmail(),
                    "EMAIL"
            );
        }

        return R.ok(null, "Notification sent successfully");
    }

    /**
     * Test system error
     */
    @GetMapping("/system-error")
    public R<Void> testSystemError() {
        // Test SE001 - System failure
        throw new SchoolBusinessException(SchoolErrorCode.SE001,
                "Database connection failed (simulated)");
    }

    /**
     * Test connectivity error
     */
    @GetMapping("/timeout")
    public R<Void> testTimeout() {
        // Test CE001 - Connectivity error
        throw new ConnectivityException("Connection timeout after 30 seconds");
    }

    /**
     * Test duplicate payment
     */
    @PostMapping("/payment/duplicate")
    public R<Void> testDuplicatePayment(@RequestBody PaymentRequest request) {
        // Test FE08 - Duplicate payment
        throw new DuplicatePaymentException("TXN-123", "TXN-456");
    }

    // Helper methods
    private boolean isDuplicateEmail(String email) {
        return storage.values().stream()
                .anyMatch(e -> e.getEmail().equals(email));
    }

    private String generateRegistrationNumber() {
        return "REG-" + System.currentTimeMillis();
    }

    // Inner DTOs
    public static class PaymentRequest {
        private double amount;
        private double balance;
        private String paymentMethod;
        // getters and setters
        public double getAmount() { return amount; }
        public void setAmount(double amount) { this.amount = amount; }
        public double getBalance() { return balance; }
        public void setBalance(double balance) { this.balance = balance; }

        public String getPaymentMethod() {
            return paymentMethod;
        }

        public void setPaymentMethod(String paymentMethod) {
            this.paymentMethod = paymentMethod;
        }
    }

    public static class LoginRequest {
        private String username;
        private String password;
        // getters and setters
        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
    }

    public static class NotificationRequest {
        private String email;
        private String message;
        // getters and setters
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        public String getMessage() { return message; }
        public void setMessage(String message) { this.message = message; }
    }
}