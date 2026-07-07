package com.example.stubApplication.Consumer;

import com.example.stubApplication.DTO.KafkaMessage;
import com.example.stubApplication.Mapper.MessageMapper;
import com.example.stubApplication.Service.MessageService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class KafkaConsumer
{
    private final MessageService messageService;

    public KafkaConsumer(MessageService messageService)
    {
        this.messageService = messageService;
    }

    @KafkaListener(topics = "postedmessages", groupId = "group-messages")
    public void messageListener(KafkaMessage message)
    {
        messageService.saveMessage(message);
    }
}
