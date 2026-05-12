package com.example.ChatApp.repository;

import com.example.ChatApp.domain.Chat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ChatRepository extends JpaRepository<Chat, Long> {

    Optional<Chat> findByPublicId(UUID publicId);

    @Query("""
        SELECT c FROM Chat c
        JOIN c.users u
        WHERE u.publicId = :userId
        ORDER BY c.lastMessage.createdAt DESC NULLS LAST
    """)
    List<Chat> findByUserChats(UUID userId);


    @Query("""
        SELECT CASE WHEN COUNT(c) > 0 THEN true ELSE false END
        FROM Chat c
        JOIN c.users u
        WHERE c.id = :chatId AND u.publicId = :userId
    """)
    boolean isUserInChat(UUID chatId, UUID userId);

}
