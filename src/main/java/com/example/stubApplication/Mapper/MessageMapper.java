package com.example.stubApplication.Mapper;

import com.example.stubApplication.DTO.KafkaMessage;
import com.example.stubApplication.Entity.MessageEntity;
import org.springframework.stereotype.Component;

@Component
public class MessageMapper
{

    public MessageEntity toEntity(KafkaMessage message)
    {
        return new MessageEntity(
                message.getMsgId(),
                message.getTimeStamp(),
                message.getMethod(),
                message.getUri()
        );
    }
}
