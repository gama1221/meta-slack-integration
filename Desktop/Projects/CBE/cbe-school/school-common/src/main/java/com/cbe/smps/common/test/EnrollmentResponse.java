package com.cbe.smps.common.test;


import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class EnrollmentResponse {
    private String id;
    private String studentName;
    private String email;
    private String registrationNumber;
    private String status;
    private LocalDateTime enrolledAt;
}