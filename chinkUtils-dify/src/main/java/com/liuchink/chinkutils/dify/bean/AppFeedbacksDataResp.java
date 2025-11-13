package com.liuchink.chinkutils.dify.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author wangluo
 * @since 2024/8/2 7:21
 */
@Data
public class AppFeedbacksDataResp {
    @JSONField(name = "id")
    private String id;
    @JSONField(name = "app_id")
    private String appId;
    @JSONField(name = "conversation_id")
    private String conversationId;
    @JSONField(name = "message_id")
    private String messageId;
    @JSONField(name = "rating")
    private String rating;
    @JSONField(name = "content")
    private String content;
    @JSONField(name = "from_source")
    private String fromSource;
    @JSONField(name = "from_end_user_id")
    private String fromEndUserId;
    @JSONField(name = "from_account_id")
    private String fromAccountId;
    @JSONField(name = "created_at")
    private String createdAt;
    @JSONField(name = "updated_at")
    private String updatedAt;
}
