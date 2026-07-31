package com.example.locloc_project.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Builder
@AllArgsConstructor
public class ConversationResponse {
    private Long id;
    private LocalDateTime createdAt;
    private boolean isActive;

    private Long listingId;
    private String listingTitle; // pour l'affichage sans re-fetch

    private List<ParticipantSummary> participants;

    private MessageResponse lastMessage;
}
