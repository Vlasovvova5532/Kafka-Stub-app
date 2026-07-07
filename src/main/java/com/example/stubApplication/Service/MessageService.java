package com.example.stubApplication.Service;

import com.example.stubApplication.DTO.KafkaMessage;
import com.example.stubApplication.DTO.MessageRequest;
import com.example.stubApplication.Entity.MessageEntity;
import com.example.stubApplication.Mapper.MessageMapper;
import com.example.stubApplication.Producer.KafkaProducerService;
import com.example.stubApplication.Repository.MessageRepository;
import org.springframework.stereotype.Service;

import java.util.concurrent.ExecutionException;

@Service
public class MessageService
{
    private final KafkaProducerService kafkaProducerService;
    private final MessageRepository messageRepository;
    private  final MessageMapper messageMapper;

    public MessageService(KafkaProducerService kafkaProducerService, MessageRepository messageRepository, MessageMapper messageMapper)
    {
        this.kafkaProducerService = kafkaProducerService;
        this.messageRepository = messageRepository;
        this.messageMapper = messageMapper;
    }

    public void postMessage(MessageRequest messageRequest) {
        KafkaMessage kafkaMessage = new KafkaMessage(
                messageRequest.getMsgId(),
                System.currentTimeMillis(),
                "POST",
                "/post-message"
        );
        kafkaProducerService.sendMessage(kafkaMessage);
    }

    public void saveMessage(KafkaMessage kafkaMessage)
    {
        MessageEntity entity = messageMapper.toEntity(kafkaMessage);
        messageRepository.save(entity);
    }
}
