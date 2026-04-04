package com.cbe.smps.common.exceptions;

import com.cbe.smps.common.errors.SchoolErrorCode;

// Communication Exception
public class CommunicationException extends SchoolBusinessException {
    private String recipient;
    private String communicationType;

    public CommunicationException(SchoolErrorCode errorCode, String detail, String recipient, String communicationType) {
        super(errorCode, detail);
        this.recipient = recipient;
        this.communicationType = communicationType;
        this.addAdditionalInfo("recipient", recipient);
        this.addAdditionalInfo("communicationType", communicationType);
    }
}
