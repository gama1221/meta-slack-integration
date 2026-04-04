package com.cbe.smps.common.exceptions;

// Duplicate Payment Exception

import com.cbe.smps.common.errors.SchoolErrorCode;
import lombok.Getter;

import java.util.Map;

@Getter
public class DuplicatePaymentException extends PaymentException {
    private final String transactionId;
    private final String originalTransactionId;

    public DuplicatePaymentException(String transactionId, String originalTransactionId) {
        super(SchoolErrorCode.FE08, "Duplicate payment detected");
        this.transactionId = transactionId;
        this.originalTransactionId = originalTransactionId;
        this.addAdditionalInfo("transactionId", transactionId);
        this.addAdditionalInfo("originalTransactionId", originalTransactionId);
    }
}

