package com.cbe.smps.common.responses;

// Update your ResponseBuilder class in R.java

// In your R.java class, replace your ResponseBuilder with this complete version

import com.cbe.smps.common.config.R;
import com.cbe.smps.common.errors.SchoolErrorCode;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import static com.cbe.smps.common.config.R.FAIL;
import static com.cbe.smps.common.config.R.SUCCESS;

public class ResponseBuilder<T> {
    private final R<T> response = new R<>();

    public ResponseBuilder<T> success() {
        response.setCode(SUCCESS);
        response.setHttpStatus(HttpStatus.OK);
        response.setTimestamp(LocalDateTime.now());
        return this;
    }

    public ResponseBuilder<T> error(SchoolErrorCode errorCode) {
        response.setCode(FAIL);
        response.setErrorCode(errorCode.getCode());
        response.setErrorType(errorCode.getCategory().name());
        response.setErrorCategory(errorCode.getCategory().getDisplayName());
        response.setMsg(errorCode.getMessage());
        response.setHttpStatus(errorCode.getHttpStatus());
        response.setTimestamp(LocalDateTime.now());
        return this;
    }

    public ResponseBuilder<T> data(T data) {
        response.setData(data);
        return this;
    }

    public ResponseBuilder<T> message(String msg) {
        response.setMsg(msg);
        return this;
    }

    public ResponseBuilder<T> detail(String detail) {
        response.setDetail(detail);
        return this;
    }

    public ResponseBuilder<T> validationError(String field, String message) {
        if (response.getValidationErrors() == null) {
            response.setValidationErrors(new HashMap<>());
        }
        response.getValidationErrors().put(field, message);
        return this;
    }

    public ResponseBuilder<T> validationErrors(Map<String, Object> errors) {
        if (errors != null && !errors.isEmpty()) {
            if (response.getValidationErrors() == null) {
                response.setValidationErrors(new HashMap<>());
            }
            response.getValidationErrors().putAll(errors);
        }
        return this;
    }

    public ResponseBuilder<T> additionalInfo(String key, Object value) {
        if (response.getAdditionalInfo() == null) {
            response.setAdditionalInfo(new HashMap<>());
        }
        response.getAdditionalInfo().put(key, value);
        return this;
    }

    // This is the missing method - add this!
    public ResponseBuilder<T> additionalInfoMap(Map<String, Object> info) {
        if (info != null && !info.isEmpty()) {
            if (response.getAdditionalInfo() == null) {
                response.setAdditionalInfo(new HashMap<>());
            }
            response.getAdditionalInfo().putAll(info);
        }
        return this;
    }

    public ResponseBuilder<T> path(String path) {
        response.setPath(path);
        return this;
    }

    public ResponseBuilder<T> httpStatus(HttpStatus status) {
        response.setHttpStatus(status);
        return this;
    }

    public R<T> build() {
        if (response.getTimestamp() == null) {
            response.setTimestamp(LocalDateTime.now());
        }
        return response;
    }

}