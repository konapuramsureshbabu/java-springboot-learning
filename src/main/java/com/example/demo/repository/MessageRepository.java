package com.example.demo.repository;

import com.example.demo.model.Message;
import org.springframework.stereotype.Repository;

@Repository
public class MessageRepository {
    public Message getMessage() {
        // In a real application, this would fetch from a database
        return new Message("Hello from the repository!");
    }
}