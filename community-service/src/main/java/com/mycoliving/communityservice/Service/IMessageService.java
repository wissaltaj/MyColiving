package com.mycoliving.communityservice.Service;

import com.mycoliving.communityservice.Domain.Entity.Message;

import java.util.List;
import java.util.Optional;

public interface IMessageService {
    Message createMessage(Message message);

    Optional<Message> findById(Long id);

    List<Message> findAll();

    Message updateMessage(Message message);

    void deleteMessage(Long id);

    List<Message> findByAuthorId(Long authorId);

    List<Message> findByTopic(String topic);
}
