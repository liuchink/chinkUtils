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
public class ConversationsNameReq extends DifyBaseReq {
    @JSONField(name = "name")
    private String name;
    @JSONField(name = "auto_generate")
    private boolean autoGenerate;
}
