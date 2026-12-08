package com.liuchink.chinkutils.wechat.ai.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatDrivingOcrCardPosition {
    @JSONField(name = "pos")
    private WeChatDrivingOcrPos pos;

    @Data
    public static class WeChatDrivingOcrPos {
        @JSONField(name = "left_top")
        private WeChatOcrPoint leftTop;

        @JSONField(name = "right_top")
        private WeChatOcrPoint rightTop;

        @JSONField(name = "right_bottom")
        private WeChatOcrPoint rightBottom;

        @JSONField(name = "left_bottom")
        private WeChatOcrPoint leftBottom;
    }
}