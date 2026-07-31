package com.example.locloc_project.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter @Setter
public class ConversationRequest {
    @NotNull(message = "L'id du listing est requis")
    private Long listingId;

    @NotEmpty(message = "Il faut au moins un participant")
    private List<Long> participantIds;
}
