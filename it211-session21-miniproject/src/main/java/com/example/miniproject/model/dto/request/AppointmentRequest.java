package com.example.miniproject.model.dto.request;

import com.example.miniproject.model.entity.Doctor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class AppointmentRequest {
    private Long doctorId;
    private String note;
}
