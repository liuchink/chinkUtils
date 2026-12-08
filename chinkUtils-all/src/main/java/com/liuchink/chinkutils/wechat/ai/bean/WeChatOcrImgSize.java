package com.liuchink.chinkutils.wechat.ai.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatOcrImgSize {
    @JSONField(name = "w")
    private Integer w; // 宽度

    @JSONField(name = "h")
    private Integer h; // 高度
}