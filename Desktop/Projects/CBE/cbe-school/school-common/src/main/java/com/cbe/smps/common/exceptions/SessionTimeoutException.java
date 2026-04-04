package com.cbe.smps.common.exceptions;

import com.cbe.smps.common.errors.SchoolErrorCode;

public class SessionTimeoutException extends SchoolBusinessException {
    public SessionTimeoutException() {
        super(SchoolErrorCode.TE001, "Session timeout. Please login again.");
    }

    public SessionTimeoutException(String detail) {
        super(SchoolErrorCode.TE001, detail);
    }
}
