package com.example.stubApplication.DTO;

public class KafkaMessage
{
    private String msgId;
    private long timeStamp;
    private String method;
    private String uri;

    public KafkaMessage() {}

    public KafkaMessage(String msgId, long timeStamp, String method, String uri) {
        this.msgId = msgId;
        this.timeStamp = timeStamp;
        this.method = method;
        this.uri = uri;
    }

    public String getMsgId()
    {
        return msgId;
    }

    public void setMsgId(String msgId)
    {
        this.msgId = msgId;
    }

    public long getTimeStamp()
    {
        return timeStamp;
    }

    public void setTimeStamp(long timeStamp)
    {
        this.timeStamp = timeStamp;
    }

    public String getMethod()
    {
        return method;
    }

    public void setMethod(String method)
    {
        this.method = method;
    }

    public String getUri()
    {
        return uri;
    }

    public void setUri(String uri)
    {
        this.uri = uri;
    }
}
