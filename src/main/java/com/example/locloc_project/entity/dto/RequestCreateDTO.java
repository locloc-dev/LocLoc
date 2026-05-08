package com.example.locloc_project.entity.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class RequestCreateDTO {

    @NotNull(message = "Listing ID is required")
    private Long listingId;

    @NotBlank(message = "Type is required")
    private String type;

    private String message;
}