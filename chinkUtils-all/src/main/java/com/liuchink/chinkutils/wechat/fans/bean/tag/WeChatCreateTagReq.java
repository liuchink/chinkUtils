package com.liuchink.chinkutils.wechat.fans.bean.tag;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatCreateTagReq {
    @JSONField(name = "tag")
    private WeChatCreateTag tag;

    @Data
    public static class WeChatCreateTag {
        @JSONField(name = "name")
        private String name;
    }
}