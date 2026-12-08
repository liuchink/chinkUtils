package com.liuchink.chinkutils.wechat.ai.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatQrCodePos {
    @JSONField(name = "left_top")
    private WeChatImgPoint leftTop;

    @JSONField(name = "right_top")
    private WeChatImgPoint rightTop;

    @JSONField(name = "right_bottom")
    private WeChatImgPoint rightBottom;

    @JSONField(name = "left_bottom")
    private WeChatImgPoint leftBottom;
}