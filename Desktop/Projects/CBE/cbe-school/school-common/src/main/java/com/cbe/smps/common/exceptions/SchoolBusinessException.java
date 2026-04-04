package com.cbe.smps.common.exceptions;

import com.cbe.smps.common.errors.SchoolErrorCode;
import lombok.Getter;

import java.util.HashMap;
import java.util.Map;

/**
 * Base exception for all business exceptions in School Management System
 */
@Getter
public class SchoolBusinessException extends RuntimeException {

    private final SchoolErrorCode errorCode;
    private final Map<String, Object> validationErrors;
    private final Map<String, Object> additionalInfo;

    public SchoolBusinessException(SchoolErrorCode errorCode) {
        super(errorCode.getMessage());
        this.errorCode = errorCode;
        this.validationErrors = new HashMap<>();
        this.additionalInfo = new HashMap<>();
    }

    public SchoolBusinessException(SchoolErrorCode errorCode, String detail) {
        super(detail);
        this.errorCode = errorCode;
        this.validationErrors = new HashMap<>();
        this.additionalInfo = new HashMap<>();
    }

    public SchoolBusinessException(SchoolErrorCode errorCode, String detail, Map<String, Object> validationErrors) {
        super(detail);
        this.errorCode = errorCode;
        this.validationErrors = validationErrors != null ? validationErrors : new HashMap<>();
        this.additionalInfo = new HashMap<>();
    }

    public SchoolBusinessException(SchoolErrorCode errorCode, String detail,
                                   Map<String, Object> validationErrors,
                                   Map<String, Object> additionalInfo) {
        super(detail);
        this.errorCode = errorCode;
        this.validationErrors = validationErrors != null ? validationErrors : new HashMap<>();
        this.additionalInfo = additionalInfo != null ? additionalInfo : new HashMap<>();
    }

    public SchoolBusinessException(SchoolErrorCode errorCode, Throwable cause) {
        super(errorCode.getMessage(), cause);
        this.errorCode = errorCode;
        this.validationErrors = new HashMap<>();
        this.additionalInfo = new HashMap<>();
    }

    public boolean hasValidationErrors() {
        return validationErrors != null && !validationErrors.isEmpty();
    }

    public SchoolBusinessException addValidationError(String field, String message) {
        this.validationErrors.put(field, message);
        return this;
    }

    public SchoolBusinessException addAdditionalInfo(String key, Object value) {
        this.additionalInfo.put(key, value);
        return this;
    }
}

