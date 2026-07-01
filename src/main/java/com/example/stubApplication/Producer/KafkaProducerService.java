package com.example.stubApplication.Producer;

import com.example.stubApplication.DTO.KafkaMessage;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService
{
    private final KafkaTemplate<String, KafkaMessage> kafkaTemplate;

    public KafkaProducerService(KafkaTemplate<String, KafkaMessage> kafkaTemplate)
    {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendMessage(KafkaMessage kafkaMessage)
    {
        kafkaTemplate.send("postedmessages",kafkaMessage);
    }
}
