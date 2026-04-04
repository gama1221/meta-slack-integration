package com.cbe.smps.common.exceptions;

import com.cbe.smps.common.errors.SchoolErrorCode;

// Authorization Exception
public class AuthorizationException extends SchoolBusinessException {
    public AuthorizationException(SchoolErrorCode errorCode, String detail) {
        super(errorCode, detail);
    }

    public AuthorizationException withRole(String role, String requiredRole) {
        this.addAdditionalInfo("currentRole", role);
        this.addAdditionalInfo("requiredRole", requiredRole);
        return this;
    }
}
