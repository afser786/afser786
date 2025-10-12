package com.kafka.ChatApplication.controller;

import com.kafka.ChatApplication.model.ChatMessage;
import com.kafka.ChatApplication.producer.KafkaProducer;
import com.kafka.ChatApplication.repo.ChatRepo;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.stereotype.Controller;

import java.time.LocalDateTime;

@Controller
public class ChatController {

    private final KafkaProducer producer;
    private final ChatRepo repository;

    public ChatController(KafkaProducer producer, ChatRepo repository) {
        this.producer = producer;
        this.repository = repository;
    }

    @MessageMapping("/chat")
    public void sendMessage(ChatMessage message) {
        message.setTimestamp(LocalDateTime.now().toString());
        repository.save(message);       // store in DB
        producer.sendMessage(message);  // send to Kafka
    }
}

