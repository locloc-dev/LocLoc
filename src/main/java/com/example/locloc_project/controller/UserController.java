package com.example.locloc_project.controller;

import com.example.locloc_project.dto.UserResponse;
import com.example.locloc_project.entity.User;
import com.example.locloc_project.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
        import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@Tag(name = "User", description = "User management APIs (ADMIN)")
public class UserController {

    private final UserService userService;

    private UserResponse toResponse(User user) {
        return new UserResponse(user.getId(), user.getFirstName(), user.getLastName(), user.getEmail(), user.getRole().name(), user.isEnabled(), user.getCreatedAt());
    }

    @Operation(summary = "Get all users (ADMIN only)")
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        return ResponseEntity.ok(
                userService.getAllUsers().stream().map(this::toResponse).toList());
    }

    @Operation(summary = "Change a user's role (ADMIN only)")
    @PutMapping("/{id}/role")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UserResponse> changeRole(
            @PathVariable Long id, @RequestParam String role) {
        return ResponseEntity.ok(toResponse(userService.changeRole(id, role)));
    }

    @Operation(summary = "Suspend a user (ADMIN only)")
    @PutMapping("/{id}/disable")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UserResponse> disable(@PathVariable Long id) {
        return ResponseEntity.ok(toResponse(userService.setEnabled(id, false)));
    }

    @Operation(summary = "Reactivate a user (ADMIN only)")
    @PutMapping("/{id}/enable")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UserResponse> enable(@PathVariable Long id) {
        return ResponseEntity.ok(toResponse(userService.setEnabled(id, true)));
    }

    @Operation(summary = "Delete a user (ADMIN only)")
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }
}