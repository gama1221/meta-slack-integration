package com.cbe.smps.common.exceptions;

import com.cbe.smps.common.errors.SchoolErrorCode;

// Authentication Exception
public class AuthenticationException extends SchoolBusinessException {
    public AuthenticationException(String detail) {
        super(SchoolErrorCode.AE001, detail);
    }

    public AuthenticationException withUsername(String username) {
        this.addAdditionalInfo("username", username);
        return this;
    }
}
