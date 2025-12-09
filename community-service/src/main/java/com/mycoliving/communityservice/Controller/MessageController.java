package com.mycoliving.communityservice.Controller;

import com.mycoliving.communityservice.Domain.DTO.message.MessageCreateUpdateDto;
import com.mycoliving.communityservice.Domain.DTO.message.MessageReadDto;
import com.mycoliving.communityservice.Domain.Entity.Message;
import com.mycoliving.communityservice.Mapper.MessageMapper;
import com.mycoliving.communityservice.Service.IMessageService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/messages")
public class MessageController {

    private final IMessageService messageService;
    private final MessageMapper messageMapper;

    @Autowired
    public MessageController(IMessageService messageService, MessageMapper messageMapper) {
        this.messageService = messageService;
        this.messageMapper = messageMapper;
    }

    @GetMapping
    public ResponseEntity<List<MessageReadDto>> getAllMessages() {
        List<Message> messages = messageService.findAll();
        List<MessageReadDto> dtos = messages.stream()
                .map(messageMapper::toReadDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MessageReadDto> getMessageById(@PathVariable Long id) {
        Message message = messageService.findById(id)
                .orElseThrow(() -> new RuntimeException("Message not found with id: " + id));
        return ResponseEntity.ok(messageMapper.toReadDto(message));
    }

    @GetMapping("/author/{authorId}")
    public ResponseEntity<List<MessageReadDto>> getMessagesByAuthor(@PathVariable Long authorId) {
        List<Message> messages = messageService.findByAuthorId(authorId);
        List<MessageReadDto> dtos = messages.stream()
                .map(messageMapper::toReadDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/topic/{topic}")
    public ResponseEntity<List<MessageReadDto>> getMessagesByTopic(@PathVariable String topic) {
        List<Message> messages = messageService.findByTopic(topic);
        List<MessageReadDto> dtos = messages.stream()
                .map(messageMapper::toReadDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @PostMapping
    public ResponseEntity<MessageReadDto> createMessage(@Valid @RequestBody MessageCreateUpdateDto dto) {
        Message message = messageMapper.toEntity(dto);
        Message created = messageService.createMessage(message);
        return ResponseEntity.status(HttpStatus.CREATED).body(messageMapper.toReadDto(created));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MessageReadDto> updateMessage(@PathVariable Long id,
            @Valid @RequestBody MessageCreateUpdateDto dto) {
        Message message = messageMapper.toEntity(dto);
        message.setId(id);
        Message updated = messageService.updateMessage(message);
        return ResponseEntity.ok(messageMapper.toReadDto(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMessage(@PathVariable Long id) {
        messageService.deleteMessage(id);
        return ResponseEntity.noContent().build();
    }
}
