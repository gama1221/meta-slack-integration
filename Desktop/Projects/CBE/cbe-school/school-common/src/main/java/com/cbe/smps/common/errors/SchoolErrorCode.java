package com.cbe.smps.common.errors;

import lombok.Getter;
import org.springframework.http.HttpStatus;

/**
 * Standardized error codes for School Management and Payment System
 * Based on Functional Design Document - Section: Error Handling
 */
@Getter
public enum SchoolErrorCode {
    // ==================== Validation Errors (VE00x) 2====================
    VE001("VE001", "Missing student personal information during enrollment",
            HttpStatus.BAD_REQUEST, ErrorCategory.VALIDATION),
    VE002("VE002", "Invalid date of birth format",
            HttpStatus.BAD_REQUEST, ErrorCategory.VALIDATION),

    // ==================== Data Integrity Errors (DI00x) 1====================
    DI001("DI001", "Duplicate student record found",
            HttpStatus.CONFLICT, ErrorCategory.DATA_INTEGRITY),
    DI002("DI002", "Duplicate penalty rule code",
            HttpStatus.CONFLICT, ErrorCategory.DATA_INTEGRITY),
    DI003("DI003", "Duplicate penalty rule name",
            HttpStatus.CONFLICT, ErrorCategory.DATA_INTEGRITY),

    // ==================== System Errors (SE00x) 3====================
    SE001("SE001", "System failure during data submission",
            HttpStatus.INTERNAL_SERVER_ERROR, ErrorCategory.SYSTEM),
    SE002("SE002", "Data breach or unauthorized access to sensitive student information",
            HttpStatus.INTERNAL_SERVER_ERROR, ErrorCategory.SECURITY),
    SE003("SE003", "Error in generating student registration number",
            HttpStatus.INTERNAL_SERVER_ERROR, ErrorCategory.SYSTEM),

    // ==================== Authentication Errors (AE00x) 1====================
    AE001("AE001", "Invalid login credentials for student or parent",
            HttpStatus.UNAUTHORIZED, ErrorCategory.AUTHENTICATION),

    // ==================== Authorization Errors (AE00x) 2====================
    AE002("AE002", "Unauthorized access attempt by an unregistered user",
            HttpStatus.FORBIDDEN, ErrorCategory.AUTHORIZATION),
    AE003("AE003", "Enrollment request not approved due to internal approval process failure",
            HttpStatus.FORBIDDEN, ErrorCategory.AUTHORIZATION),

    // ==================== Payment Errors (PE00x) 2====================
    PE001("PE001", "Payment gateway failure during fee submission",
            HttpStatus.BAD_GATEWAY, ErrorCategory.PAYMENT),
    PE002("PE002", "Insufficient funds for payment",
            HttpStatus.PAYMENT_REQUIRED, ErrorCategory.PAYMENT),

    // ==================== User Interface Errors (UI00x) 10====================
    UI001("UI001", "Form layout misalignment",
            HttpStatus.BAD_REQUEST, ErrorCategory.USER_INTERFACE),
    UI002("UI002", "Inaccessible fields (e.g., field not clickable)",
            HttpStatus.BAD_REQUEST, ErrorCategory.USER_INTERFACE),

    // ==================== Data Synchronization Errors (DS00x) ====================
    DS001("DS001", "Delay in updating student records in the database",
            HttpStatus.SERVICE_UNAVAILABLE, ErrorCategory.DATA_SYNCHRONIZATION),

    // ==================== Enrollment Errors (EE00x) ====================
    EE001("EE001", "Student fails to meet enrollment criteria (e.g., age, grade level)",
            HttpStatus.BAD_REQUEST, ErrorCategory.ENROLLMENT),

    // ==================== Connectivity Errors (CE00x) ===================
    CE001("CE001", "Slow internet connection or timeout during the application submission",
            HttpStatus.REQUEST_TIMEOUT, ErrorCategory.CONNECTIVITY),

    // ==================== Data Validation Errors (DE00x) ====================
    DE001("DE001", "Incorrect format for ID number or student registration number",
            HttpStatus.BAD_REQUEST, ErrorCategory.DATA_VALIDATION),

    // ==================== Notification Errors (NE00x) ====================
    NE001("NE001", "Email or SMS notification not sent upon successful enrollment",
            HttpStatus.INTERNAL_SERVER_ERROR, ErrorCategory.NOTIFICATION),

    // ==================== Role-based Access Errors (RAE00x) ====================
    RAE001("RAE001", "Incorrect user role assigned (e.g., parent assigned admin privileges)",
            HttpStatus.FORBIDDEN, ErrorCategory.ROLE_ACCESS),

    // ==================== Timeout Errors (TE00x) ====================
    TE001("TE001", "Session timeout before submission is completed",
            HttpStatus.UNAUTHORIZED, ErrorCategory.TIMEOUT),

    // ==================== Compliance Errors (CE00x) ====================
    CE002("CE002", "Non-compliance with government regulations for school admissions",
            HttpStatus.BAD_REQUEST, ErrorCategory.COMPLIANCE),



    // ==================== Financial Transaction Errors (FE00x) 17 ====================
    FE01("FE01", "Payment gateway failure",
            HttpStatus.BAD_GATEWAY, ErrorCategory.FINANCIAL),
    FE02("FE02", "Insufficient funds for payment",
            HttpStatus.PAYMENT_REQUIRED, ErrorCategory.FINANCIAL),
    FE03("FE03", "Invalid student/guardian credentials during login",
            HttpStatus.UNAUTHORIZED, ErrorCategory.FINANCIAL),
    FE04("FE04", "Invalid fee amount entered",
            HttpStatus.BAD_REQUEST, ErrorCategory.FINANCIAL),
    FE05("FE05", "System timeout while processing payment",
            HttpStatus.REQUEST_TIMEOUT, ErrorCategory.FINANCIAL),
    FE06("FE06", "Failure in saving payment details to the database",
            HttpStatus.INTERNAL_SERVER_ERROR, ErrorCategory.FINANCIAL),
    FE07("FE07", "Unauthorized access to fee payment system",
            HttpStatus.FORBIDDEN, ErrorCategory.FINANCIAL),
    FE08("FE08", "Duplicate payment detected",
            HttpStatus.CONFLICT, ErrorCategory.FINANCIAL),
    FE09("FE09", "Failed to send fee payment receipt or confirmation",
            HttpStatus.INTERNAL_SERVER_ERROR, ErrorCategory.FINANCIAL),
    FE10("FE10", "Payment data breach",
            HttpStatus.INTERNAL_SERVER_ERROR, ErrorCategory.SECURITY),
    FE11("FE11", "Incorrect fee schedule setup (e.g., wrong fee structure for a particular grade level)",
            HttpStatus.INTERNAL_SERVER_ERROR, ErrorCategory.FINANCIAL),
    FE12("FE12", "Error in generating payment reports",
            HttpStatus.INTERNAL_SERVER_ERROR, ErrorCategory.FINANCIAL),
    FE13("FE13", "Error while processing payment reversal (refund)",
            HttpStatus.INTERNAL_SERVER_ERROR, ErrorCategory.FINANCIAL),
    FE14("FE14", "Error in setting up or modifying the payment schedule",
            HttpStatus.INTERNAL_SERVER_ERROR, ErrorCategory.FINANCIAL),
    FE15("FE15", "Incorrect fee type selected (e.g., tuition vs. extracurricular activity fee)",
            HttpStatus.BAD_REQUEST, ErrorCategory.FINANCIAL),
    FE16("FE16", "Failure to confirm payment after transaction",
            HttpStatus.INTERNAL_SERVER_ERROR, ErrorCategory.FINANCIAL),
    FE17("FE17", "Payment transaction fails due to unstable internet connection",
            HttpStatus.REQUEST_TIMEOUT, ErrorCategory.FINANCIAL),

    // ==================== Communication Errors (CN00x) 10 ====================
    CN01("CN01", "Failure to send payment confirmation SMS/email",
            HttpStatus.INTERNAL_SERVER_ERROR, ErrorCategory.COMMUNICATION),
    CN02("CN02", "Payment, fee reminders, or general school updates sent late",
            HttpStatus.INTERNAL_SERVER_ERROR, ErrorCategory.COMMUNICATION),
    CN03("CN03", "Wrong fee amount, payment details, or school message in notifications",
            HttpStatus.INTERNAL_SERVER_ERROR, ErrorCategory.COMMUNICATION),
    CN04("CN04", "Unauthorized user access to student or school communications",
            HttpStatus.FORBIDDEN, ErrorCategory.COMMUNICATION),
    CN05("CN05", "Failure to send bulk messages to multiple recipients",
            HttpStatus.INTERNAL_SERVER_ERROR, ErrorCategory.COMMUNICATION),
    CN06("CN06", "Multiple identical messages sent for the same event",
            HttpStatus.INTERNAL_SERVER_ERROR, ErrorCategory.COMMUNICATION),
    CN07("CN07", "Failure to honor communication opt-out preferences",
            HttpStatus.BAD_REQUEST, ErrorCategory.COMMUNICATION),
    CN08("CN08", "System incorrectly marks unread messages as read",
            HttpStatus.INTERNAL_SERVER_ERROR, ErrorCategory.COMMUNICATION),
    CN09("CN09", "Messages sent with broken formatting or missing content",
            HttpStatus.INTERNAL_SERVER_ERROR, ErrorCategory.COMMUNICATION),
    CN10("CN10", "Failure to generate communication logs or delivery reports",
            HttpStatus.INTERNAL_SERVER_ERROR, ErrorCategory.COMMUNICATION),
    // ==================== Not Found Errors (NF00x) ====================
    NF001("NF001", "Requested resource not found in the system", HttpStatus.NOT_FOUND, ErrorCategory.NOT_FOUND),
    NF002("NF002", "Penalty rule not found", HttpStatus.NOT_FOUND, ErrorCategory.NOT_FOUND),
    NF003("NF003", "Student record not found", HttpStatus.NOT_FOUND, ErrorCategory.NOT_FOUND),
    NF004("NF004", "Payment transaction not found", HttpStatus.NOT_FOUND, ErrorCategory.NOT_FOUND),
    NF005("NF005", "Enrollment record not found", HttpStatus.NOT_FOUND, ErrorCategory.NOT_FOUND),
    NF006("NF006", "User not found", HttpStatus.NOT_FOUND, ErrorCategory.NOT_FOUND);

    private final String code;
    private final String message;
    private final HttpStatus httpStatus;
    private final ErrorCategory category;

    SchoolErrorCode(String code, String message, HttpStatus httpStatus, ErrorCategory category) {
        this.code = code;
        this.message = message;
        this.httpStatus = httpStatus;
        this.category = category;
    }

    public boolean isSystemError() {
        return this.category == ErrorCategory.SYSTEM ||
                this.category == ErrorCategory.SECURITY ||
                this.category == ErrorCategory.COMMUNICATION;
    }

    public boolean isClientError() {
        return this.category == ErrorCategory.VALIDATION ||
                this.category == ErrorCategory.AUTHENTICATION ||
                this.category == ErrorCategory.AUTHORIZATION ||
                this.category == ErrorCategory.ROLE_ACCESS ||
                this.category == ErrorCategory.ENROLLMENT ||
                this.category == ErrorCategory.DATA_VALIDATION ||
                this.category == ErrorCategory.NOT_FOUND;
    }

    public boolean isFinancialError() {
        return this.category == ErrorCategory.FINANCIAL ||
                this.category == ErrorCategory.PAYMENT;
    }

    @Getter
    public enum ErrorCategory {
        VALIDATION("Validation Error"),
        DATA_INTEGRITY("Data Integrity Error"),
        SYSTEM("System Error"),
        SECURITY("Security Error"),
        AUTHENTICATION("Authentication Error"),
        AUTHORIZATION("Authorization Error"),
        PAYMENT("Payment Error"),
        USER_INTERFACE("User Interface Error"),
        DATA_SYNCHRONIZATION("Data Synchronization Error"),
        ENROLLMENT("Enrollment Error"),
        CONNECTIVITY("Connectivity Error"),
        DATA_VALIDATION("Data Validation Error"),
        NOTIFICATION("Notification Error"),
        ROLE_ACCESS("Role-based Access Error"),
        TIMEOUT("Timeout Error"),
        COMPLIANCE("Compliance Error"),
        FINANCIAL("Financial Transaction Error"),
        COMMUNICATION("Communication Error"),
        NOT_FOUND("Resource Not Found Error");

        private final String displayName;

        ErrorCategory(String displayName) {
            this.displayName = displayName;
        }

    }
}