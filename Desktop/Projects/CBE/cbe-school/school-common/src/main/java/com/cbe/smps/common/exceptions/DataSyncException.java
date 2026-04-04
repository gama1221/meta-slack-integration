package com.cbe.smps.common.exceptions;

import com.cbe.smps.common.errors.SchoolErrorCode;

// Data Synchronization Exception
public class DataSyncException extends SchoolBusinessException {
    private String entityType;
    private String entityId;
    private int retryCount;

    public DataSyncException(String entityType, String entityId, String detail) {
        super(SchoolErrorCode.DS001, detail);
        this.entityType = entityType;
        this.entityId = entityId;
        this.retryCount = 0;
        this.addAdditionalInfo("entityType", entityType);
        this.addAdditionalInfo("entityId", entityId);
        this.addAdditionalInfo("retryCount", retryCount);
    }

    public DataSyncException withRetryCount(int retryCount) {
        this.retryCount = retryCount;
        this.addAdditionalInfo("retryCount", retryCount);
        return this;
    }
}
