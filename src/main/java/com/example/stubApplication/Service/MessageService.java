package com.example.stubApplication.Service;

import com.example.stubApplication.DTO.KafkaMessage;
import com.example.stubApplication.DTO.MessageRequest;
import com.example.stubApplication.Producer.KafkaProducerService;
import org.springframework.stereotype.Service;

@Service
public class MessageService
{
    private final KafkaProducerService kafkaProducerService;

    public MessageService(KafkaProducerService kafkaProducerService)
    {
        this.kafkaProducerService = kafkaProducerService;
    }

    public void postMessage(MessageRequest messageRequest)
    {
        KafkaMessage kafkaMessage = new KafkaMessage(
                messageRequest.getMsgId(),
                System.currentTimeMillis(),
                "POST",
                "/post-message"
        );
        kafkaProducerService.sendMessage(kafkaMessage);
    }
}
