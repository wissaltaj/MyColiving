package com.mycoliving.communityservice.Repository;

import com.mycoliving.communityservice.Domain.Entity.Message;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MessageRepository extends JpaRepository<Message, Long> {
    List<Message> findByAuthorId(Long authorId);

    List<Message> findByTopic(String topic);
}
