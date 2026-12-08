package com.liuchink.chinkutils.wechat.ai.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatAddVoiceToRecoForTextReq {
    @JSONField(name = "format")
    private String format; // 文件格式，只支持mp3

    @JSONField(name = "voice_id")
    private String voiceId; // 语音唯一标识

    @JSONField(name = "lang")
    private String lang; // 非必填，zh_CN 或 en_US，默认中文
}