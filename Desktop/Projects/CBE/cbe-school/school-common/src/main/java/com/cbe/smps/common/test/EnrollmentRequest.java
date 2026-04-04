package com.cbe.smps.common.test;

import lombok.Data;

@Data
public class EnrollmentRequest {
    private String studentName;
    private String email;
    private String dateOfBirth;
    private String phoneNumber;
    private String parentName;
    private Integer gradeLevel;
}
