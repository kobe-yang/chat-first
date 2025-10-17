package com.fox.chat.first.server.dao.entity;

import java.time.LocalDateTime;

public class UserSession {
    private Long id;
    private Long userId;
    private Long targetId;
    private Byte targetType;
    private Integer unreadCount;
    private Long lastMessageId;
    private LocalDateTime updateTime;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public Long getTargetId() { return targetId; }
    public void setTargetId(Long targetId) { this.targetId = targetId; }
    public Byte getTargetType() { return targetType; }
    public void setTargetType(Byte targetType) { this.targetType = targetType; }
    public Integer getUnreadCount() { return unreadCount; }
    public void setUnreadCount(Integer unreadCount) { this.unreadCount = unreadCount; }
    public Long getLastMessageId() { return lastMessageId; }
    public void setLastMessageId(Long lastMessageId) { this.lastMessageId = lastMessageId; }
    public LocalDateTime getUpdateTime() { return updateTime; }
    public void setUpdateTime(LocalDateTime updateTime) { this.updateTime = updateTime; }
}

