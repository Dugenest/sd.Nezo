package com.sd.service;

import com.sd.data.Message;
import com.sd.repository.MessageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MessageService {

    @Autowired
    private MessageRepository messageRepository;

    // --- CRUD ---
    public List<Message> getAllMessages() {
        return messageRepository.findAll();
    }

    public Optional<Message> getMessageById(Long id) {
        return messageRepository.findById(id);
    }

    public Message createMessage(Message message) {
        return messageRepository.save(message);
    }

    public Message updateMessage(Long id, Message messageDetails) {
        return messageRepository.findById(id).map(msg -> {
            msg.setMessage(messageDetails.getMessage());
            msg.setLastname(messageDetails.getLastname());
            msg.setFirstname(messageDetails.getFirstname());
            msg.setEmail(messageDetails.getEmail());
            msg.setPhone(messageDetails.getPhone());
            msg.setSociety(messageDetails.getSociety());
            msg.setReading(messageDetails.getReading());
            return messageRepository.save(msg);
        }).orElseThrow(() -> new RuntimeException("Message not found with id " + id));
    }

    public void deleteMessage(Long id) {
        messageRepository.deleteById(id);
    }

    public Message updateReading(Long id, String reading) {
        return messageRepository.findById(id).map(msg -> {
            msg.setReading(reading);
            return messageRepository.save(msg);
        }).orElseThrow(() -> new RuntimeException("Message not found with id " + id));
    }
}

