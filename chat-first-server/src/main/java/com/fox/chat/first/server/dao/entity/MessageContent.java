package com.fox.chat.first.server.dao.entity;

import java.time.LocalDateTime;

public class MessageContent {
    private Long id;
    private String content;
    private Byte messageType;
    private String extraData;
    private LocalDateTime createTime;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public Byte getMessageType() { return messageType; }
    public void setMessageType(Byte messageType) { this.messageType = messageType; }
    public String getExtraData() { return extraData; }
    public void setExtraData(String extraData) { this.extraData = extraData; }
    public LocalDateTime getCreateTime() { return createTime; }
    public void setCreateTime(LocalDateTime createTime) { this.createTime = createTime; }
}

