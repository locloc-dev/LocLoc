package com.example.locloc_project.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class RequestResponse {

    private Long id;
    private String status;
    private String type;
    private String message;
    private String tenantName;
    private String tenantEmail;
}