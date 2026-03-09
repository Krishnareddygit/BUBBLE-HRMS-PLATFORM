package com.example.security.admin.dto;


import lombok.Data;

import java.time.LocalDate;

@Data
public class CreateAdminRequest {

    private String firstName;
    private String lastName;
    private String personalEmail;
    private Long phone;

    private String department;
    private String designation;
    private String currentBand;

    private Integer experienceYears;

    private Integer salary;

    private LocalDate dateOfJoining;
}
