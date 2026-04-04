package com.cbe.smps.common.exceptions;

import com.cbe.smps.common.config.R;
import com.cbe.smps.common.errors.SchoolErrorCode;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.support.WebExchangeBindException;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Mono;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<R<Void>> handleValidationException(ValidationException ex, ServerWebExchange exchange) {
        // ✅ Fixed - no stack trace
        log.warn("Validation error [{}]: {}", ex.getErrorCode().getCode(), ex.getMessage());

        R<Void> response = R.<Void>builder()
                .error(ex.getErrorCode())
                .message(ex.getMessage())
                .detail(ex.getMessage())
                .additionalInfo("validationErrors", ex.getValidationErrors())
                .path(getPath(exchange))
                .build();

        return new ResponseEntity<>(response, response.getHttpStatus());
    }

    @ExceptionHandler(PaymentException.class)
    public ResponseEntity<R<Void>> handlePaymentException(PaymentException ex, ServerWebExchange exchange) {
        Map<String, Object> info = ex.getAdditionalInfo();

        // ✅ Fixed - removed ", ex" to avoid stack trace
        log.error("Payment error [{}], transactionId={}",
                ex.getErrorCode().getCode(),
                info != null ? info.get("transactionId") : null);

        R<Void> response = R.<Void>builder()
                .error(ex.getErrorCode())
                .message(ex.getMessage())
                .detail(ex.getMessage())
                .additionalInfoMap(info)
                .path(getPath(exchange))
                .build();

        return new ResponseEntity<>(response, response.getHttpStatus());
    }

    @ExceptionHandler(CommunicationException.class)
    public ResponseEntity<R<Void>> handleCommunicationException(CommunicationException ex, ServerWebExchange exchange) {
        Map<String, Object> info = ex.getAdditionalInfo();
        String recipient = info != null ? (String) info.get("recipient") : null;
        String type = info != null ? (String) info.get("communicationType") : null;

        // ✅ Fixed - removed ", ex" to avoid stack trace
        log.error("Communication error [{}], recipient={}",
                ex.getErrorCode().getCode(), recipient);

        R<Void> response = R.<Void>builder()
                .error(ex.getErrorCode())
                .message(ex.getMessage())
                .detail(ex.getMessage())
                .additionalInfo("recipient", recipient)
                .additionalInfo("communicationType", type)
                .path(getPath(exchange))
                .build();

        return new ResponseEntity<>(response, response.getHttpStatus());
    }

    @ExceptionHandler(EnrollmentException.class)
    public ResponseEntity<R<Void>> handleEnrollmentException(EnrollmentException ex, ServerWebExchange exchange) {
        Map<String, Object> info = ex.getAdditionalInfo();

        // ✅ Fixed - removed ", info" which was causing issues
        log.warn("Enrollment error [{}]: {}", ex.getErrorCode().getCode(), ex.getMessage());

        R<Void> response = R.<Void>builder()
                .error(ex.getErrorCode())
                .message(ex.getMessage())
                .detail(ex.getMessage())
                .additionalInfoMap(info)
                .path(getPath(exchange))
                .build();

        return new ResponseEntity<>(response, response.getHttpStatus());
    }

    @ExceptionHandler(DataSyncException.class)
    public ResponseEntity<R<Void>> handleDataSyncException(DataSyncException ex, ServerWebExchange exchange) {
        Map<String, Object> info = ex.getAdditionalInfo();

        // ✅ Fixed - removed ", ex" to avoid stack trace
        log.error("Data sync error: {}", ex.getMessage());

        R<Void> response = R.<Void>builder()
                .error(SchoolErrorCode.DS001)
                .message(ex.getMessage())
                .detail(ex.getMessage())
                .additionalInfoMap(info)
                .path(getPath(exchange))
                .build();

        return new ResponseEntity<>(response, response.getHttpStatus());
    }

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<R<Void>> handleAuthenticationException(AuthenticationException ex, ServerWebExchange exchange) {
        Map<String, Object> info = ex.getAdditionalInfo();

        // ✅ Already correct - no stack trace
        log.warn("Authentication failed for user={}",
                info != null ? info.get("username") : null);

        R<Void> response = R.<Void>builder()
                .error(SchoolErrorCode.AE001)
                .message(ex.getMessage())
                .detail(ex.getMessage())
                .httpStatus(HttpStatus.UNAUTHORIZED)
                .path(getPath(exchange))
                .build();

        return new ResponseEntity<>(response, HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(AuthorizationException.class)
    public ResponseEntity<R<Void>> handleAuthorizationException(AuthorizationException ex, ServerWebExchange exchange) {
        Map<String, Object> info = ex.getAdditionalInfo();

        // ✅ Already correct - no stack trace
        log.warn("Authorization failed: currentRole={}, requiredRole={}",
                info != null ? info.get("currentRole") : null,
                info != null ? info.get("requiredRole") : null);

        R<Void> response = R.<Void>builder()
                .error(ex.getErrorCode())
                .message(ex.getMessage())
                .detail(ex.getMessage())
                .httpStatus(HttpStatus.FORBIDDEN)
                .path(getPath(exchange))
                .build();

        return new ResponseEntity<>(response, HttpStatus.FORBIDDEN);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<R<Map<String, Object>>> handleValidationExceptions(
            MethodArgumentNotValidException ex, ServerWebExchange exchange) {

        Map<String, Object> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors()
                .forEach(error -> errors.put(error.getField(), error.getDefaultMessage()));

        // ✅ Already correct - no stack trace
        log.warn("Validation failed: {}", errors);

        R<Map<String, Object>> response = R.<Map<String, Object>>builder()
                .error(SchoolErrorCode.VE001)
                .message("Validation failed. Please check the errors.")
                .detail("Validation failed")
                .data(errors)
                .additionalInfo("validationErrors", errors)
                .httpStatus(HttpStatus.BAD_REQUEST)
                .path(getPath(exchange))
                .build();

        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(DuplicatePaymentException.class)
    public ResponseEntity<R<Void>> handleDuplicatePaymentException(DuplicatePaymentException ex, ServerWebExchange exchange) {
        // ✅ Already correct - no stack trace
        log.warn("Duplicate payment detected: {}", ex.getTransactionId());

        R<Void> response = R.<Void>builder()
                .error(SchoolErrorCode.FE08)
                .message(ex.getMessage())
                .detail(ex.getMessage())
                .additionalInfo("transactionId", ex.getTransactionId())
                .additionalInfo("originalTransactionId", ex.getOriginalTransactionId())
                .httpStatus(HttpStatus.CONFLICT)
                .path(getPath(exchange))
                .build();

        return new ResponseEntity<>(response, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(SessionTimeoutException.class)
    public ResponseEntity<R<Void>> handleSessionTimeoutException(SessionTimeoutException ex, ServerWebExchange exchange) {
        // ✅ Already correct - no stack trace
        log.info("Session timeout occurred");

        R<Void> response = R.<Void>builder()
                .error(SchoolErrorCode.TE001)
                .message(ex.getMessage())
                .detail(ex.getMessage())
                .httpStatus(HttpStatus.UNAUTHORIZED)
                .path(getPath(exchange))
                .build();

        return new ResponseEntity<>(response, HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(ConnectivityException.class)
    public ResponseEntity<R<Void>> handleConnectivityException(ConnectivityException ex, ServerWebExchange exchange) {
        // ✅ Fixed - removed ", ex" to avoid stack trace
        log.error("Connectivity error: {}", ex.getMessage());

        R<Void> response = R.<Void>builder()
                .error(SchoolErrorCode.CE001)
                .message(ex.getMessage())
                .detail(ex.getMessage())
                .additionalInfo("retryAfter", "30 seconds")
                .path(getPath(exchange))
                .build();

        return new ResponseEntity<>(response, HttpStatus.REQUEST_TIMEOUT);
    }

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<R<Void>> handleResponseStatusException(ResponseStatusException ex, ServerWebExchange exchange) {
        // ✅ Reactive WebFlux compatible handler (replaces servlet NoHandlerFoundException path)
        var statusCode = ex.getStatusCode();
        HttpStatus status = HttpStatus.resolve(statusCode.value());

        if (status == HttpStatus.NOT_FOUND) {
            R<Void> response = R.<Void>builder()
                    .error(SchoolErrorCode.UI001)
                    .message("Resource not found: " + (ex.getReason() != null ? ex.getReason() : "unknown"))
                    .detail("Resource not found")
                    .httpStatus(HttpStatus.NOT_FOUND)
                    .path(getPath(exchange))
                    .build();
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        R<Void> response = R.<Void>builder()
                .error(SchoolErrorCode.SE001)
                .message(ex.getMessage())
                .detail(ex.getReason())
                .httpStatus(status)
                .path(getPath(exchange))
                .build();

        return new ResponseEntity<>(response, status != null ? status : HttpStatus.INTERNAL_SERVER_ERROR);
    }
    @ExceptionHandler(WebExchangeBindException.class)
    public ResponseEntity<Mono<Map<String, String>>> handleException(WebExchangeBindException e) {
        Map<String, String> errors = new HashMap<>();
        e.getBindingResult().getFieldErrors().forEach(error -> {
            String fieldName = error.getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });

        return ResponseEntity.badRequest().body(Mono.just(errors));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<R<Void>> handleGenericException(Exception ex, ServerWebExchange exchange) {
        // ✅ Fixed - removed ", ex" to avoid stack trace
        log.error("Unexpected system error: {}", ex.getMessage());

        R<Void> response = R.<Void>builder()
                .error(SchoolErrorCode.SE001)
                .message("System error occurred. Please contact support.")
                .detail(ex.getMessage())
                .httpStatus(HttpStatus.INTERNAL_SERVER_ERROR)
                .path(getPath(exchange))
                .build();

        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    /** Extract URI path from ServerWebExchange */
    private String getPath(ServerWebExchange exchange) {
        return exchange.getRequest().getPath().pathWithinApplication().value();
    }
}
