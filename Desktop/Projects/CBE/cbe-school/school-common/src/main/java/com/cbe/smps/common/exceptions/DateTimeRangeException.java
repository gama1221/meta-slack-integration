package com.cbe.smps.common.exceptions;

import lombok.Getter;

@Getter
public class DateTimeRangeException extends RuntimeException {
    private final String startDateAndTime;
    private final String endDateAndTime;

    @SuppressWarnings("unused")
    public DateTimeRangeException(String message, Exception e) {
        super(String.format("%s Exception details: %s", message, e.getMessage()));
        this.startDateAndTime = null;
        this.endDateAndTime = null;
    }

    @SuppressWarnings("unused")
    public DateTimeRangeException(String startDateTime, String endDateTime) {
        super(String.format(
                "Start date and time with %s could not be greater than end date and time with %s", startDateTime, endDateTime
        ));
        this.startDateAndTime = startDateTime;
        this.endDateAndTime = endDateTime;
    }
}
