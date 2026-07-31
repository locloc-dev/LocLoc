package com.example.locloc_project.dto;

import com.example.locloc_project.enums.MessageType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class MessageRequest {
    @NotNull(message = "L'id de la conversation est requis")
    private Long conversationId;

    @NotBlank(message = "Le contenu du message est requis")
    private String content;

    @NotNull(message = "Le type du message est requis")
    private MessageType type;
}
