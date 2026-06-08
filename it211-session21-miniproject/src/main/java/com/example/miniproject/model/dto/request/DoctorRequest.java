package com.example.miniproject.model.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class DoctorRequest {
    private String fullName;
    private String email;
    private String password;

    private String speciality;
    private String phone;
    private Integer experienceYears;
}
