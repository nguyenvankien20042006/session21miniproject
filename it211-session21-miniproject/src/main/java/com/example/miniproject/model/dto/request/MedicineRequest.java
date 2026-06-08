package com.example.miniproject.model.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class MedicineRequest {
    private String name;
    private String description;
    private Double price;
    private Integer stock;
}
