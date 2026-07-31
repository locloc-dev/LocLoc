package com.example.locloc_project.service;

import com.example.locloc_project.dto.ConversationRequest;
import com.example.locloc_project.dto.ConversationResponse;

import java.util.List;

public interface ConversationService {

    ConversationResponse createConversation(ConversationRequest request, Long currentUserId);

    List<ConversationResponse> getConversationsForUser(Long userId);

    ConversationResponse getConversationById(Long id, Long currentUserId);

    void verifyParticipant(Long conversationId, Long userId);
}
