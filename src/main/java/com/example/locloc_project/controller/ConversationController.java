package com.example.locloc_project.controller;

import com.example.locloc_project.dto.ConversationRequest;
import com.example.locloc_project.dto.ConversationResponse;
import com.example.locloc_project.entity.User;
import com.example.locloc_project.service.ConversationService;
import com.example.locloc_project.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/conversations")
@RequiredArgsConstructor
public class ConversationController {
    private final ConversationService conversationService;
    private final UserService userService;

    @PostMapping
    public ResponseEntity<ConversationResponse> createConversation(
            @Valid @RequestBody ConversationRequest request) {

        User currentUser = userService.getCurrentUser();
        ConversationResponse response = conversationService.createConversation(request, currentUser.getId());
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<ConversationResponse>> getMyConversations() {
        User currentUser = userService.getCurrentUser();
        return ResponseEntity.ok(conversationService.getConversationsForUser(currentUser.getId()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ConversationResponse> getConversationById(@PathVariable Long id) {
        User currentUser = userService.getCurrentUser();
        return ResponseEntity.ok(conversationService.getConversationById(id, currentUser.getId()));
    }
}
