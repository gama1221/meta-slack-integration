package com.cbe.smps.common.exceptions;

import com.cbe.smps.common.errors.SchoolErrorCode;

// Compliance Exception
public class ComplianceException extends SchoolBusinessException {
    public ComplianceException(String detail) {
        super(SchoolErrorCode.CE002, detail);
    }

    public ComplianceException withRegulation(String regulation) {
        this.addAdditionalInfo("regulation", regulation);
        return this;
    }
}
