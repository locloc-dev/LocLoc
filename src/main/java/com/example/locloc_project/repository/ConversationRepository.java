package com.example.locloc_project.repository;

import com.example.locloc_project.entity.Conversation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ConversationRepository extends JpaRepository<Conversation, Long> {
    // Toutes les conversations d'un user (sa "boîte de réception")
    @Query("SELECT c FROM Conversation c JOIN c.participants p WHERE p.id = :userId ORDER BY c.createdAt DESC")
    List<Conversation> findByParticipantId(@Param("userId") Long userId);

    // Éviter de créer 2 conversations pour le même listing entre les mêmes participants
    @Query("SELECT c FROM Conversation c JOIN c.participants p " +
            "WHERE c.listing.id = :listingId AND p.id = :userId")
    Optional<Conversation> findByListingIdAndParticipantId(
            @Param("listingId") Long listingId, @Param("userId") Long userId);

    // Toutes les conversations liées à un listing (utile côté propriétaire pour voir tous les intéressés)
    List<Conversation> findByListingId(Long listingId);

    @Query("SELECT COUNT(c) > 0 FROM Conversation c JOIN c.participants p WHERE c.id = :conversationId AND p.id = :userId")
    boolean isParticipant(@Param("conversationId") Long conversationId, @Param("userId") Long userId);
}
