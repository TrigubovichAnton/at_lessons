package org.example.bug.bug.project.automation.exercise.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ProductDTO {
    private String name;
    private String category;
    private String price;
    private String availability;
    private String condition;
    private String brand;
}
