package com.liuchink.chinkutils.dify.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

import java.util.List;
import java.util.Map;

/**
 * @author wangluo
 * @since 2024/8/2 7:21
 */
@Data
public class HistoryMessageDataResp {
    @JSONField(name = "id")
    private String id;
    @JSONField(name = "conversation_id")
    private String conversationId;
    @JSONField(name = "inputs")
    private Map<String, Object> inputs;
    @JSONField(name = "query")
    private String query;
    @JSONField(name = "answer")
    private String answer;
    @JSONField(name = "message_files")
    private List<HistoryMessageMessageFilesResp> messageFiles;
    @JSONField(name = "feedback")
    private String feedback;
    @JSONField(name = "retriever_resources")
    private List<HistoryMessageRetrieverResourcesResp> retrieverResources;
    @JSONField(name = "created_at")
    private String createdAt;
    @JSONField(name = "agent_thoughts")
    private List<HistoryMessageAgentThoughtsResp> agentThoughts;
}
