package com.liuchink.chinkutils.dify.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

import java.util.List;

/**
 * @author wangluo
 * @since 2024/8/2 7:21
 */
@Data
public class HistoryMessageAgentThoughtsResp {
    @JSONField(name = "id")
    private String id;
    @JSONField(name = "message_id")
    private String messageId;
    @JSONField(name = "position")
    private String position;
    @JSONField(name = "thought")
    private String thought;
    @JSONField(name = "observation")
    private String observation;
    @JSONField(name = "tool")
    private String tool;
    @JSONField(name = "tool_input")
    private String toolInput;
    @JSONField(name = "created_at")
    private String createdAt;
    @JSONField(name = "file_id")
    private List<String> fileId;
    @JSONField(name = "conversation_id")
    private String conversationId;
    @JSONField(name = "chain_id")
    private String chainId;

}
