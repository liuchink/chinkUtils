package com.liuchink.chinkutils.dify.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author wangluo
 * @since 2024/8/2 7:21
 */
@Data
public class ParametersTextToSpeechResp {
    @JSONField(name = "enabled")
    private Boolean enabled;
    @JSONField(name = "voice")
    private String voice;
    @JSONField(name = "language")
    private String language;
    @JSONField(name = "autoPlay")
    private String autoPlay;
}
