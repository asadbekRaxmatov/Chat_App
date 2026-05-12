package com.example.ChatApp.repository;

import com.example.ChatApp.domain.Message;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface MessageRepository extends JpaRepository<Message, Long> {

    Optional<Message> findByPublicId(UUID publicId);

    @Query("""
                SELECT m FROM Message m
                WHERE m.chat.publicId = :chatId
                ORDER BY m.createdAt ASC
            """)
    List<Message> findByChat(@Param("chatId") UUID chatId);
}
