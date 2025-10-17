package com.fox.chat.first.server.dao.entity;

import java.time.LocalDateTime;

public class MessageIndex {
    private Long id;
    private Long senderId;
    private Long receiverId;
    private Byte receiverType;
    private Long messageId;
    private Byte isRead;
    private LocalDateTime readTime;
    private String deviceId;
    private LocalDateTime createTime;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getSenderId() { return senderId; }
    public void setSenderId(Long senderId) { this.senderId = senderId; }
    public Long getReceiverId() { return receiverId; }
    public void setReceiverId(Long receiverId) { this.receiverId = receiverId; }
    public Byte getReceiverType() { return receiverType; }
    public void setReceiverType(Byte receiverType) { this.receiverType = receiverType; }
    public Long getMessageId() { return messageId; }
    public void setMessageId(Long messageId) { this.messageId = messageId; }
    public Byte getIsRead() { return isRead; }
    public void setIsRead(Byte isRead) { this.isRead = isRead; }
    public LocalDateTime getReadTime() { return readTime; }
    public void setReadTime(LocalDateTime readTime) { this.readTime = readTime; }
    public String getDeviceId() { return deviceId; }
    public void setDeviceId(String deviceId) { this.deviceId = deviceId; }
    public LocalDateTime getCreateTime() { return createTime; }
    public void setCreateTime(LocalDateTime createTime) { this.createTime = createTime; }
}

