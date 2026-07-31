package com.example.locloc_project.controller;

import com.example.locloc_project.dto.MessageRequest;
import com.example.locloc_project.dto.MessageResponse;
import com.example.locloc_project.entity.User;
import com.example.locloc_project.service.MessageService;
import com.example.locloc_project.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/messages")
@RequiredArgsConstructor
public class MessageController {
    private final MessageService messageService;
    private final UserService userService;

    @PostMapping
    public ResponseEntity<MessageResponse> sendMessage(@Valid @RequestBody MessageRequest request) {
        User currentUser = userService.getCurrentUser();
        MessageResponse response = messageService.sendMessage(request, currentUser.getId());
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/conversation/{conversationId}")
    public ResponseEntity<Page<MessageResponse>> getMessages(
            @PathVariable Long conversationId,
            @PageableDefault(size = 20, sort = "sentAt") Pageable pageable) {

        User currentUser = userService.getCurrentUser();
        return ResponseEntity.ok(messageService.getMessages(conversationId, pageable, currentUser.getId()));
    }

    @PatchMapping("/conversation/{conversationId}/read")
    public ResponseEntity<Void> markAsRead(@PathVariable Long conversationId) {
        User currentUser = userService.getCurrentUser();
        messageService.markAsRead(conversationId, currentUser.getId());
        return ResponseEntity.noContent().build();
    }
}
