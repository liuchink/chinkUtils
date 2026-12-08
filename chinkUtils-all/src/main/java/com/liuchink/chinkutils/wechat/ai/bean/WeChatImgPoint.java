package com.liuchink.chinkutils.wechat.ai.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatImgPoint {
    @JSONField(name = "x")
    private Integer x;

    @JSONField(name = "y")
    private Integer y;
}