package com.example.locloc_project.controller;

import com.example.locloc_project.dto.PropertyResponse;
import com.example.locloc_project.dto.PropertyRequest;
import com.example.locloc_project.entity.User;
import com.example.locloc_project.service.PropertyService;
import com.example.locloc_project.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/properties")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Property", description = "Property management APIs")
public class PropertyController {

    private final PropertyService propertyService;
    private final UserService userService;

    // OWNER

    @Operation(summary = "Create a new property (OWNER only)")
    @PostMapping
    @PreAuthorize("hasRole('OWNER')")
    public ResponseEntity<PropertyResponse> createProperty(
            @Valid @RequestBody PropertyRequest request) {
        User currentUser = userService.getCurrentUser();
        return ResponseEntity.ok(propertyService.createProperty(request, currentUser.getId()));
    }

    @Operation(summary = "Update a property (OWNER only)")
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('OWNER')")
    public ResponseEntity<PropertyResponse> updateProperty(
            @PathVariable Long id,
            @Valid @RequestBody PropertyRequest request) {
        User currentUser = userService.getCurrentUser();
        return ResponseEntity.ok(propertyService.updateProperty(id, request, currentUser.getId()));
    }

    @Operation(summary = "Delete a property (OWNER only)")
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('OWNER')")
    public ResponseEntity<Void> deleteProperty(
            @PathVariable Long id) {
        User currentUser = userService.getCurrentUser();
        propertyService.deleteProperty(id, currentUser.getId());
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Get my properties (OWNER only)")
    @GetMapping("/my")
    @PreAuthorize("hasRole('OWNER')")
    public ResponseEntity<List<PropertyResponse>> getMyProperties() {
        User currentUser = userService.getCurrentUser();
        return ResponseEntity.ok(propertyService.getMyProperties(currentUser.getId()));
    }

    // -------------------- ADMIN --------------------

    @Operation(summary = "Get all properties (ADMIN only)")
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Page<PropertyResponse>> getAllProperties(Pageable pageable) {
        return ResponseEntity.ok(propertyService.getAllProperties(pageable));
    }

    @Operation(summary = "Get pending properties")
    @GetMapping("/pending")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<PropertyResponse>> getPendingProperties() {

        return ResponseEntity.ok(propertyService.getPendingProperties());
    }

    @Operation(summary = "Approve property")
    @PutMapping("/{id}/approve")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<PropertyResponse> approveProperty(@PathVariable Long id) {
        return ResponseEntity.ok(propertyService.approveProperty(id));
    }

    @Operation(summary = "Reject property")
    @PutMapping("/{id}/reject")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<PropertyResponse> rejectProperty(@PathVariable Long id) {

        return ResponseEntity.ok(propertyService.rejectProperty(id));
    }

    // -------------------- PUBLIC --------------------

    @Operation(summary = "Browse approved properties (public)")
    @GetMapping("/approved")
    public ResponseEntity<List<PropertyResponse>> getApprovedProperties() {
        return ResponseEntity.ok(propertyService.getApprovedProperties());
    }

    @Operation(summary = "Get property by ID")
    @GetMapping("/{id}")
    public ResponseEntity<PropertyResponse> getPropertyById(@PathVariable Long id) {
        return ResponseEntity.ok(propertyService.getPropertyById(id));
    }
}