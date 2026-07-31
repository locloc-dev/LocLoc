package com.example.locloc_project.service.Impl;

import com.example.locloc_project.dto.ConversationRequest;
import com.example.locloc_project.dto.ConversationResponse;
import com.example.locloc_project.entity.Conversation;
import com.example.locloc_project.entity.Listing;
import com.example.locloc_project.entity.Message;
import com.example.locloc_project.entity.User;
import com.example.locloc_project.exception.ResourceNotFoundException;
import com.example.locloc_project.mapper.ConversationMapper;
import com.example.locloc_project.repository.ConversationRepository;
import com.example.locloc_project.repository.ListingRepository;
import com.example.locloc_project.repository.MessageRepository;
import com.example.locloc_project.repository.UserRepository;
import com.example.locloc_project.service.ConversationService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ConversationServiceImpl implements ConversationService {

    private final ConversationRepository conversationRepository;
    private final ListingRepository listingRepository;
    private final UserRepository userRepository;
    private final MessageRepository messageRepository;
    private final ConversationMapper conversationMapper;

    @Override
    @Transactional
    public ConversationResponse createConversation(ConversationRequest request, Long currentUserId) {

        var existing = conversationRepository.findByListingIdAndParticipantId(
                request.getListingId(), currentUserId);
        if (existing.isPresent()) {
            return conversationMapper.toResponse(existing.get(), getLastMessage(existing.get().getId()));
        }

        Listing listing = listingRepository.findById(request.getListingId())
                .orElseThrow(() -> new ResourceNotFoundException("Listing introuvable"));

        List<User> participants = userRepository.findAllById(request.getParticipantIds());
        if (participants.size() != request.getParticipantIds().size()) {
            throw new ResourceNotFoundException("Un ou plusieurs participants sont introuvables");
        }

        Conversation conversation = new Conversation();
        conversation.setListing(listing);
//        conversation.setName(request.getName() != null ? request.getName() : listing.getTitle());
        conversation.setActive(true);
        conversation.setParticipants(participants);

        Conversation saved = conversationRepository.save(conversation);

        return conversationMapper.toResponse(saved, null);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ConversationResponse> getConversationsForUser(Long userId) {
        return conversationRepository.findByParticipantId(userId).stream()
                .map(c -> conversationMapper.toResponse(c, getLastMessage(c.getId())))
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ConversationResponse getConversationById(Long id, Long currentUserId) {
        verifyParticipant(id, currentUserId);

        Conversation conversation = conversationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Conversation introuvable"));

        return conversationMapper.toResponse(conversation, getLastMessage(id));
    }

    private Message getLastMessage(Long conversationId) {
        return messageRepository.findFirstByConversationIdOrderBySentAtDesc(conversationId);
    }

    @Override
    @Transactional(readOnly = true)
    public void verifyParticipant(Long conversationId, Long userId) {
        boolean isParticipant = conversationRepository.isParticipant(conversationId, userId);
        if (!isParticipant) {
            throw new AccessDeniedException("Vous n'avez pas accès à cette conversation");
        }
    }
}
