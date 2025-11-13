package com.liuchink.chinkutils.dify.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author wangluo
 * @since 2024/8/2 7:21
 */
@Data
public class ParametersSuggestedQuestionsAfterAnswerResp{
    @JSONField(name = "enabled")
    private Boolean enabled;
}
