package com.mycoliving.communityservice.Service.Impl;

import com.mycoliving.communityservice.Domain.Entity.Message;
import com.mycoliving.communityservice.Repository.MessageRepository;
import com.mycoliving.communityservice.Service.IMessageService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class MessageServiceImpl implements IMessageService {

    private final MessageRepository messageRepository;

    public MessageServiceImpl(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

    @Override
    public Message createMessage(Message message) {
        return messageRepository.save(message);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Message> findById(Long id) {
        return messageRepository.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Message> findAll() {
        return messageRepository.findAll();
    }

    @Override
    public Message updateMessage(Message message) {
        Message existing = messageRepository.findById(message.getId())
                .orElseThrow(() -> new EntityNotFoundException("Message not found: " + message.getId()));

        existing.setContent(message.getContent());
        existing.setTopic(message.getTopic());

        return messageRepository.save(existing);
    }

    @Override
    public void deleteMessage(Long id) {
        if (messageRepository.existsById(id)) {
            messageRepository.deleteById(id);
        } else {
            throw new EntityNotFoundException("Message not found: " + id);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<Message> findByAuthorId(Long authorId) {
        return messageRepository.findByAuthorId(authorId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Message> findByTopic(String topic) {
        return messageRepository.findByTopic(topic);
    }
}
