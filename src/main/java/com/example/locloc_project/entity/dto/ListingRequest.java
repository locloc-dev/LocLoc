package com.example.locloc_project.entity.dto;

import com.example.locloc_project.enums.ListingType;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class ListingRequest {

    @NotBlank(message = "Title is required")
    private String title;

    @Size(max = 1000)
    private String description;

    @NotNull(message = "Price is required")
    @Positive(message = "Price must be positive")
    private Double price;

    @NotNull(message = "Type is required")
    private ListingType type;

    @NotNull(message = "PropertyId is required")
    private Long propertyId;
}