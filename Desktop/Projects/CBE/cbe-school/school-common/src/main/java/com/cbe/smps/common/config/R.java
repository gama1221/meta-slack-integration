package com.cbe.smps.common.config;

import com.cbe.smps.common.errors.SchoolErrorCode;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

/**
 * Comprehensive Response wrapper for School Management and Payment System
 * Supports all error types from FDD including validation, payment, communication, etc.
 */
@Setter
@Getter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class R<T> implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // Legacy compatibility codes
    public static final int SUCCESS = 0;
    public static final int FAIL = 1;

    // Standard response fields
    private int code;
    private String msg;
    private T data;

    // Enhanced error handling fields
    private String errorCode;
    private String errorType;
    private String errorCategory;
    private String detail;
    private LocalDateTime timestamp;
    private String path;
    private Map<String, Object> validationErrors;
    private Map<String, Object> additionalInfo;

    // HTTP Status for REST responses
    private transient HttpStatus httpStatus;

    // ==================== Success Responses ====================

    public static <T> R<T> ok() {
        return ok(null, "Operation successful");
    }

    public static <T> R<T> ok(T data) {
        return ok(data, "Operation successful");
    }

    public static <T> R<T> ok(T data, String msg) {
        R<T> response = new R<>();
        response.setCode(SUCCESS);
        response.setMsg(msg);
        response.setData(data);
        response.setHttpStatus(HttpStatus.OK);
        response.setTimestamp(LocalDateTime.now());
        return response;
    }

    public static <T> R<T> created(T data) {
        R<T> response = ok(data, "Resource created successfully");
        response.setHttpStatus(HttpStatus.CREATED);
        return response;
    }

    public static <T> R<T> created(T data, String msg) {
        R<T> response = ok(data, msg);
        response.setHttpStatus(HttpStatus.CREATED);
        return response;
    }

    // ==================== Error Responses ====================

    /**
     * Create error response using standardized error code
     */
    public static <T> R<T> error(SchoolErrorCode errorCode) {
        return error(errorCode, null, null, null);
    }

    /**
     * Create error response with custom detail message
     */
    public static <T> R<T> error(SchoolErrorCode errorCode, String detail) {
        return error(errorCode, detail, null, null);
    }

    /**
     * Create error response with field-specific validation errors
     */
    public static <T> R<T> error(SchoolErrorCode errorCode, String detail,
                                 Map<String, Object> validationErrors) {
        return error(errorCode, detail, validationErrors, null);
    }

    /**
     * Create error response with additional info
     */
    public static <T> R<T> error(SchoolErrorCode errorCode, String detail,
                                 Map<String, Object> validationErrors,
                                 Map<String, Object> additionalInfo) {
        R<T> response = new R<>();
        response.setCode(FAIL);
        response.setMsg(errorCode.getMessage());
        response.setErrorCode(errorCode.getCode());
        response.setErrorType(errorCode.getCategory().name());
        response.setErrorCategory(errorCode.getCategory().getDisplayName());
        response.setDetail(detail);
        response.setValidationErrors(validationErrors);
        response.setAdditionalInfo(additionalInfo);
        response.setTimestamp(LocalDateTime.now());
        response.setHttpStatus(errorCode.getHttpStatus());
        return response;
    }

    /**
     * Create validation error with field-specific messages
     */
    public static <T> R<T> validationError(Map<String, Object> fieldErrors) {
        R<T> response = error(SchoolErrorCode.VE001, "Validation failed", fieldErrors);
        response.setMsg("Validation failed. Please check the errors.");
        return response;
    }

    /**
     * Create payment error with transaction details
     */
    public static <T> R<T> paymentError(SchoolErrorCode errorCode, String detail,
                                        String transactionId, String paymentMethod) {
        Map<String, Object> additionalInfo = new HashMap<>();
        additionalInfo.put("transactionId", transactionId);
        additionalInfo.put("paymentMethod", paymentMethod);
        additionalInfo.put("timestamp", LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));

        return error(errorCode, detail, null, additionalInfo);
    }

    /**
     * Create communication error with recipient details
     */
    public static <T> R<T> communicationError(SchoolErrorCode errorCode, String detail,
                                              String recipient, String communicationType) {
        Map<String, Object> additionalInfo = new HashMap<>();
        additionalInfo.put("recipient", recipient);
        additionalInfo.put("communicationType", communicationType);
        additionalInfo.put("attemptTime", LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));

        return error(errorCode, detail, null, additionalInfo);
    }

    /**
     * Create system error (for unexpected exceptions)
     */
    public static <T> R<T> systemError(String detail) {
        R<T> response = error(SchoolErrorCode.SE001, detail);
        response.setMsg("System error occurred. Please contact support.");
        return response;
    }

    /**
     * Create data synchronization error
     */
    public static <T> R<T> syncError(String entityType, String entityId, String detail) {
        Map<String, Object> additionalInfo = new HashMap<>();
        additionalInfo.put("entityType", entityType);
        additionalInfo.put("entityId", entityId);
        additionalInfo.put("retryCount", 0);

        return error(SchoolErrorCode.DS001, detail, null, additionalInfo);
    }

    // ==================== Convenience Methods ====================

    /**
     * Convert to Spring ResponseEntity with appropriate HTTP status
     */
    public ResponseEntity<R<T>> toResponseEntity() {
        HttpStatus status = this.httpStatus != null ? this.httpStatus :
                (this.code == SUCCESS ? HttpStatus.OK : HttpStatus.INTERNAL_SERVER_ERROR);
        return new ResponseEntity<>(this, status);
    }

    /**
     * Check if response indicates success
     */
    public boolean isSuccess() {
        return this.code == SUCCESS;
    }

    /**
     * Check if response indicates error
     */
    public boolean isError() {
        return !isSuccess();
    }

    /**
     * Add validation error for specific field
     */
    public R<T> addValidationError(String field, String message) {
        if (this.validationErrors == null) {
            this.validationErrors = new HashMap<>();
        }
        this.validationErrors.put(field, message);
        return this;
    }

    /**
     * Add additional info
     */
    public R<T> addAdditionalInfo(String key, Object value) {
        if (this.additionalInfo == null) {
            this.additionalInfo = new HashMap<>();
        }
        this.additionalInfo.put(key, value);
        return this;
    }

    // ==================== Factory Methods for Specific Types ====================

    /**
     * Create empty error response (no data)
     */
    public static R<Void> errorVoid(SchoolErrorCode errorCode) {
        return error(errorCode, null, null, null);
    }

    /**
     * Create empty error response with detail
     */
    public static R<Void> errorVoid(SchoolErrorCode errorCode, String detail) {
        return error(errorCode, detail, null, null);
    }

    /**
     * Create response with specific data type
     */
    public static <T> R<T> of(T data) {
        return ok(data);
    }

    /**
     * Create response with specific data type and message
     */
    public static <T> R<T> of(T data, String message) {
        return ok(data, message);
    }

    // ==================== Builder Pattern ====================

    public static <T> ResponseBuilder<T> builder() {
        return new ResponseBuilder<>();
    }

    public static class ResponseBuilder<T> {
        private final R<T> response = new R<>();

        public ResponseBuilder<T> success() {
            response.setCode(SUCCESS);
            response.setHttpStatus(HttpStatus.OK);
            response.setTimestamp(LocalDateTime.now());
            return this;
        }

        public ResponseBuilder<T> error(SchoolErrorCode errorCode) {
            response.setCode(FAIL);
            response.setErrorCode(errorCode.getCode());
            response.setErrorType(errorCode.getCategory().name());
            response.setErrorCategory(errorCode.getCategory().getDisplayName());
            response.setMsg(errorCode.getMessage());
            response.setHttpStatus(errorCode.getHttpStatus());
            response.setTimestamp(LocalDateTime.now());
            return this;
        }

        public ResponseBuilder<T> data(T data) {
            response.setData(data);
            return this;
        }

        public ResponseBuilder<T> message(String msg) {
            response.setMsg(msg);
            return this;
        }

        public ResponseBuilder<T> detail(String detail) {
            response.setDetail(detail);
            return this;
        }

        public ResponseBuilder<T> validationError(String field, String message) {
            if (response.getValidationErrors() == null) {
                response.setValidationErrors(new HashMap<>());
            }
            response.getValidationErrors().put(field, message);
            return this;
        }

        /**
         * Add multiple validation errors at once
         */
        public ResponseBuilder<T> validationErrors(Map<String, Object> errors) {
            if (errors != null && !errors.isEmpty()) {
                if (response.getValidationErrors() == null) {
                    response.setValidationErrors(new HashMap<>());
                }
                response.getValidationErrors().putAll(errors);
            }
            return this;
        }

        public ResponseBuilder<T> additionalInfo(String key, Object value) {
            if (response.getAdditionalInfo() == null) {
                response.setAdditionalInfo(new HashMap<>());
            }
            response.getAdditionalInfo().put(key, value);
            return this;
        }

        /**
         * Add multiple additional info entries at once
         * This is the method your GlobalExceptionHandler is calling!
         */
        public ResponseBuilder<T> additionalInfoMap(Map<String, Object> info) {
            if (info != null && !info.isEmpty()) {
                if (response.getAdditionalInfo() == null) {
                    response.setAdditionalInfo(new HashMap<>());
                }
                response.getAdditionalInfo().putAll(info);
            }
            return this;
        }

        public ResponseBuilder<T> path(String path) {
            response.setPath(path);
            return this;
        }

        public ResponseBuilder<T> httpStatus(HttpStatus status) {
            response.setHttpStatus(status);
            return this;
        }

        public R<T> build() {
            if (response.getTimestamp() == null) {
                response.setTimestamp(LocalDateTime.now());
            }
            return response;
        }
    }
}