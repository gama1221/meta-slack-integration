package com.cbe.smps.common.exceptions;

import com.cbe.smps.common.errors.SchoolErrorCode;

// Validation Exception
public class ValidationException extends SchoolBusinessException {
    public ValidationException(SchoolErrorCode errorCode, String detail) {
        super(errorCode, detail);
    }

    public ValidationException(String field, String message) {
        super(SchoolErrorCode.VE001, "Validation failed");
        this.addValidationError(field, message);
    }
}
