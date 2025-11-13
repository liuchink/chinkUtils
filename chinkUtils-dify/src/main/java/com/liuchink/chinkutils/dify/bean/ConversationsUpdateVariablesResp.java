package com.liuchink.chinkutils.dify.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author wangluo
 * @since 2024/8/2 7:21
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class ConversationsUpdateVariablesResp extends DifyBaseResp {
    @JSONField(name = "id")
    private String id;
    @JSONField(name = "name")
    private String name;
    @JSONField(name = "value_type")
    private String valueType;
    @JSONField(name = "value")
    private String value;
    @JSONField(name = "description")
    private String description;
    @JSONField(name = "created_at")
    private Long createdAt;
    @JSONField(name = "updated_at")
    private Long updatedAt;
}
