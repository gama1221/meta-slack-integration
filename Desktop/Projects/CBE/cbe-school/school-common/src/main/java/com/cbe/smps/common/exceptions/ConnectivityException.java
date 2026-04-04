package com.cbe.smps.common.exceptions;

import com.cbe.smps.common.errors.SchoolErrorCode;

import java.util.Map;

public class ConnectivityException extends SchoolBusinessException {
    public ConnectivityException(String detail) {
        super(SchoolErrorCode.CE001, detail);
    }

    public ConnectivityException(String detail, Throwable cause) {
        super(SchoolErrorCode.CE001, detail, (Map<String, Object>) cause);
    }
}
