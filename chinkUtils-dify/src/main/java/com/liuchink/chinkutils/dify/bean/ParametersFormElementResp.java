package com.liuchink.chinkutils.dify.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author wangluo
 * @since 2024/8/2 7:21
 */
@Data
public class ParametersFormElementResp {
    @JSONField(name = "label")
    protected String label;
    @JSONField(name = "variable")
    protected String variable;
    @JSONField(name = "required")
    protected Boolean required;
    @JSONField(name = "defaultValue")
    protected String defaultValue;
}
