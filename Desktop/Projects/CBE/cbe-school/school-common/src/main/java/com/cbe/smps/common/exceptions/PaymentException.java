package com.cbe.smps.common.exceptions;

import com.cbe.smps.common.errors.SchoolErrorCode;

/**
 * Payment Exception with fluent builder pattern
 */
public class PaymentException extends SchoolBusinessException {
    private String transactionId;
    private String paymentMethod;
    private Double amount;
    private String currency;

    public PaymentException(SchoolErrorCode errorCode, String detail) {
        super(errorCode, detail);
    }

    public PaymentException(SchoolErrorCode errorCode, String detail, String transactionId) {
        super(errorCode, detail);
        this.transactionId = transactionId;
        this.addAdditionalInfo("transactionId", transactionId);
    }

    // Fluent setters
    public PaymentException withTransactionId(String transactionId) {
        this.transactionId = transactionId;
        this.addAdditionalInfo("transactionId", transactionId);
        return this;
    }

    public PaymentException withPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
        this.addAdditionalInfo("paymentMethod", paymentMethod);
        return this;
    }

    public PaymentException withAmount(Double amount) {
        this.amount = amount;
        this.addAdditionalInfo("amount", amount);
        return this;
    }

    public PaymentException withCurrency(String currency) {
        this.currency = currency;
        this.addAdditionalInfo("currency", currency);
        return this;
    }

    // Getters
    public String getTransactionId() {
        return transactionId;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public Double getAmount() {
        return amount;
    }

    public String getCurrency() {
        return currency;
    }
}