package com.example.stubApplication.Producer;

import com.example.stubApplication.DTO.KafkaMessage;
import org.springframework.kafka.support.SendResult;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

@Service
public class KafkaProducerService
{
    private final KafkaTemplate<String, KafkaMessage> kafkaTemplate;

    public KafkaProducerService(KafkaTemplate<String, KafkaMessage> kafkaTemplate)
    {
        this.kafkaTemplate = kafkaTemplate;
    }

    public SendResult<String,KafkaMessage> sendMessage(KafkaMessage kafkaMessage)
    {
        try {
            return kafkaTemplate.send("postedmessages",kafkaMessage).get();
        }
        catch (ExecutionException | InterruptedException exeptionKafka)
        {
            throw new RuntimeException(exeptionKafka);
        }
    }
}
