package com.example.locloc_project.service.Impl;

import com.example.locloc_project.dto.MessageRequest;
import com.example.locloc_project.dto.MessageResponse;
import com.example.locloc_project.entity.Conversation;
import com.example.locloc_project.entity.Message;
import com.example.locloc_project.entity.User;
import com.example.locloc_project.exception.ResourceNotFoundException;
import com.example.locloc_project.mapper.MessageMapper;
import com.example.locloc_project.repository.ConversationRepository;
import com.example.locloc_project.repository.MessageRepository;
import com.example.locloc_project.repository.UserRepository;
import com.example.locloc_project.service.ConversationService;
import com.example.locloc_project.service.MessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class MessageServiceImpl implements MessageService {

    private final MessageRepository messageRepository;
    private final ConversationRepository conversationRepository;
    private final UserRepository userRepository;
    private final MessageMapper messageMapper;
    private final ConversationService conversationService;

    @Override
    @Transactional
    public MessageResponse sendMessage(MessageRequest request, Long senderId) {

        conversationService.verifyParticipant(request.getConversationId(), senderId);

        Conversation conversation = conversationRepository.findById(request.getConversationId())
                .orElseThrow(() -> new ResourceNotFoundException("Conversation introuvable"));

        User sender = userRepository.findById(senderId)
                .orElseThrow(() -> new ResourceNotFoundException("Utilisateur introuvable"));

        Message message = new Message();
        message.setContent(request.getContent());
        message.setType(request.getType());
        message.setConversation(conversation);
        message.setSender(sender);
        message.setSentAt(LocalDateTime.now());
        message.setRead(false);

        Message saved = messageRepository.save(message);

        return messageMapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<MessageResponse> getMessages(Long conversationId, Pageable pageable, Long currentUserId) {
        conversationService.verifyParticipant(conversationId, currentUserId);

        return messageRepository.findByConversationIdOrderBySentAtDesc(conversationId, pageable)
                .map(messageMapper::toResponse);
    }

    @Override
    @Transactional
    public void markAsRead(Long conversationId, Long userId) {
        conversationService.verifyParticipant(conversationId, userId);
        messageRepository.markAllAsRead(conversationId, userId);
    }

}
