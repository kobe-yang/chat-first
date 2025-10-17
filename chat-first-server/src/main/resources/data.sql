-- 用户表
CREATE TABLE `user` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `username` varchar(50) NOT NULL COMMENT '用户名',
  `password` varchar(100) NOT NULL COMMENT '密码',
  `nickname` varchar(50) DEFAULT NULL COMMENT '昵称',
  `avatar` varchar(200) DEFAULT NULL COMMENT '头像',
  `status` tinyint(1) DEFAULT '1' COMMENT '状态 1:正常 0:禁用',
  `last_login_time` datetime DEFAULT NULL COMMENT '最后登录时间',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 消息内容表 (存储消息的实际内容，避免重复存储)
CREATE TABLE `message_content` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `content` text NOT NULL COMMENT '消息内容',
  `message_type` tinyint(1) DEFAULT '1' COMMENT '消息类型 1:文本 2:图片 3:文件',
  `extra_data` varchar(500) DEFAULT NULL COMMENT '扩展数据(如图片URL等)',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='消息内容表';

-- 消息索引表 (存储消息的收发关系)
CREATE TABLE `message_index` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `sender_id` bigint(20) NOT NULL COMMENT '发送者ID',
  `receiver_id` bigint(20) NOT NULL COMMENT '接收者ID',
  `receiver_type` tinyint(1) DEFAULT '1' COMMENT '接收者类型 1:用户 2:群组',
  `message_id` bigint(20) NOT NULL COMMENT '消息内容ID',
  `is_read` tinyint(1) DEFAULT '0' COMMENT '是否已读 0:未读 1:已读',
  `read_time` datetime DEFAULT NULL COMMENT '阅读时间',
  `device_id` varchar(100) DEFAULT NULL COMMENT '设备ID(用于多端漫游)',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_sender` (`sender_id`),
  KEY `idx_receiver` (`receiver_id`,`receiver_type`),
  KEY `idx_read_status` (`receiver_id`,`is_read`),
  KEY `idx_device` (`device_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='消息索引表';

-- 群组表
CREATE TABLE `chat_group` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `group_name` varchar(100) NOT NULL COMMENT '群组名称',
  `avatar` varchar(200) DEFAULT NULL COMMENT '群组头像',
  `creator_id` bigint(20) NOT NULL COMMENT '创建者ID',
  `max_members` int(11) DEFAULT '500' COMMENT '最大成员数',
  `status` tinyint(1) DEFAULT '1' COMMENT '状态 1:正常 0:解散',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='群组表';

-- 群组成员表
CREATE TABLE `group_member` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `group_id` bigint(20) NOT NULL COMMENT '群组ID',
  `user_id` bigint(20) NOT NULL COMMENT '用户ID',
  `role` tinyint(1) DEFAULT '2' COMMENT '角色 1:群主 2:管理员 3:普通成员',
  `join_time` datetime DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_group_user` (`group_id`,`user_id`),
  KEY `idx_user` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='群组成员表';

-- 用户会话表 (用于存储未读消息数)
CREATE TABLE `user_session` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `user_id` bigint(20) NOT NULL COMMENT '用户ID',
  `target_id` bigint(20) NOT NULL COMMENT '对方ID(用户或群组)',
  `target_type` tinyint(1) DEFAULT '1' COMMENT '对方类型 1:用户 2:群组',
  `unread_count` int(11) DEFAULT '0' COMMENT '未读消息数',
  `last_message_id` bigint(20) DEFAULT NULL COMMENT '最后一条消息ID',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_user_target` (`user_id`,`target_id`,`target_type`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户会话表';

-- 好友关系表
CREATE TABLE `friend` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `user_id` bigint(20) NOT NULL COMMENT '用户ID',
  `friend_id` bigint(20) NOT NULL COMMENT '好友ID',
  `status` tinyint(1) DEFAULT '0' COMMENT '状态 0:待确认 1:已同意 2:已拒绝',
  `remark` varchar(50) DEFAULT NULL COMMENT '备注名',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_user_friend` (`user_id`,`friend_id`),
  KEY `idx_user` (`user_id`),
  KEY `idx_friend` (`friend_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='好友关系表';