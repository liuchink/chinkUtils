package com.liuchink.chinkutils.wechat.masssend.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatKeywordInfo {
    @JSONField(name = "type")
    private String type; // text, img, voice, video

    @JSONField(name = "content")
    private String content;

    @JSONField(name = "match_mode")
    private String matchMode; // contain, equal
}