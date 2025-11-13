package com.liuchink.chinkutils.dify.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

import java.util.Map;
import java.util.Objects;

/**
 * @author wangluo
 * @since 2024/8/2 7:21
 */
@Data
public class ConversationsDataResp {
    @JSONField(name = "id")
    private String id;
    @JSONField(name = "name")
    private String name;
    @JSONField(name = "inputs")
    private Map<String, Objects> inputs;
    @JSONField(name = "status")
    private String status;
    @JSONField(name = "created_at")
    private Long createdAt;
    @JSONField(name = "updated_at")
    private Long updatedAt;

}
