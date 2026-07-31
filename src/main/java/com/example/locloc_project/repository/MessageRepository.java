package com.example.locloc_project.repository;

import com.example.locloc_project.entity.Message;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.domain.Pageable;

public interface MessageRepository extends JpaRepository<Message, Long> {
    // Récupérer les messages d'une conversation, paginés, du plus récent au plus ancien
    Page<Message> findByConversationIdOrderBySentAtDesc(Long conversationId, Pageable pageable);

    // Le dernier message d'une conversation (pour ConversationResponse.lastMessage)
    Message findFirstByConversationIdOrderBySentAtDesc(Long conversationId);

    // Compter les messages non lus dans une conversation pour un user donné (utile pour badge "non lu")
    @Query("SELECT COUNT(m) FROM Message m WHERE m.conversation.id = :conversationId " +
            "AND m.isRead = false AND m.sender.id != :userId")
    long countUnreadMessages(@Param("conversationId") Long conversationId, @Param("userId") Long userId);

    // Marquer tous les messages d'une conversation comme lus (sauf ceux du user courant)
    @Modifying
    @Query("UPDATE Message m SET m.isRead = true WHERE m.conversation.id = :conversationId " +
            "AND m.sender.id != :userId")
    void markAllAsRead(@Param("conversationId") Long conversationId, @Param("userId") Long userId);
}
