package com.example.locloc_project.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
@AllArgsConstructor
public class ParticipantSummary {
    private Long id;
    private String fullName;
//    private String avatarUrl; // perspective !
}
