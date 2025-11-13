package com.liuchink.chinkutils.dify.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.Map;
import java.util.Objects;

/**
 * @author wangluo
 * @since 2024/8/2 7:21
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class ConversationsNameResp extends DifyBaseResp {
    @JSONField(name = "id")
    private String id;
    @JSONField(name = "name")
    private String name;
    @JSONField(name = "inputs")
    private Map<String, Objects> inputs;
    @JSONField(name = "status")
    private String status;
    @JSONField(name = "introduction")
    private String introduction;
    @JSONField(name = "created_at")
    private Long createdAt;
    @JSONField(name = "updated_at")
    private Long updatedAt;
}
