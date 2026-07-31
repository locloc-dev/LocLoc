package com.example.locloc_project.dto;

import com.example.locloc_project.enums.MessageType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter @Setter
@Builder
@AllArgsConstructor
public class MessageResponse {
    private Long id;
    private String content;
    private MessageType type;
    private boolean isRead;
    private LocalDateTime sentAt;

    private Long senderId;
    private String senderName; // pour l'affichage front direct

    private Long conversationId;
}
