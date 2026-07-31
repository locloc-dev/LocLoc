package com.example.locloc_project.service;

import com.example.locloc_project.dto.MessageRequest;
import com.example.locloc_project.dto.MessageResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface MessageService {

    MessageResponse sendMessage(MessageRequest request, Long senderId);

    Page<MessageResponse> getMessages(Long conversationId, Pageable pageable, Long currentUserId);

    void markAsRead(Long conversationId, Long userId);
}
