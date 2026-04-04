package com.cbe.smps.common.exceptions;

import com.cbe.smps.common.errors.SchoolErrorCode;

// Enrollment Exception
public class EnrollmentException extends SchoolBusinessException {
    private String studentId;

    public EnrollmentException(SchoolErrorCode errorCode, String detail) {
        super(errorCode, detail);
    }

    public EnrollmentException(SchoolErrorCode errorCode, String detail, String studentId) {
        super(errorCode, detail);
        this.studentId = studentId;
        this.addAdditionalInfo("studentId", studentId);
    }
}
