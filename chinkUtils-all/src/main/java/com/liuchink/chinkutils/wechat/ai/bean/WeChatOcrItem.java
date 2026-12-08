package com.liuchink.chinkutils.wechat.ai.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatOcrItem {
    @JSONField(name = "text")
    private String text; // 识别出的文字

    @JSONField(name = "pos")
    private WeChatOcrPos pos; // 位置信息
}