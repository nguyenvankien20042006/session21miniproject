package com.example.miniproject.model.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class PatientRegisterRequest {
    private String fullName;
    private String email;
    private String password;
    private String phone;
    private String address;
    private String city;
}
