package com.liuchink.chinkutils.wechat.ai.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatTranslateContentReq {
    @JSONField(name = "content")
    private String content; // 源文本内容，utf8格式，最多600字节
}