package com.kafka.ChatApplication.repo;

import com.kafka.ChatApplication.model.ChatMessage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ChatRepo extends JpaRepository<ChatMessage, Long> {
}

