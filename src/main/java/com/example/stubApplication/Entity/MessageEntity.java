package com.example.stubApplication.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "messages")
public class MessageEntity
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String msgId;
    private Long timeStamp;
    private String method;
    private String uri;

    public MessageEntity() {}

    public MessageEntity(String msgId, Long timeStamp, String method, String uri) {
        this.msgId = msgId;
        this.timeStamp = timeStamp;
        this.method = method;
        this.uri = uri;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMsgId() {
        return msgId;
    }

    public void setMsgId(String msgId) {
        this.msgId = msgId;
    }

    public long getTimeStamp() {
        return timeStamp;
    }

    public void setTimeStamp(long timeStamp) {
        this.timeStamp = timeStamp;
    }

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public String getUri() {
        return uri;
    }

    public void setUri(String uri) {
        this.uri = uri;
    }
}
