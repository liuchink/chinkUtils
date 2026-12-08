package com.liuchink.chinkutils.wechat.fans.bean.tag;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatUpdateTagReq {
    @JSONField(name = "tag")
    private WeChatUpdateTag tag;

    @Data
    public static class WeChatUpdateTag {
        @JSONField(name = "id")
        private Integer id;

        @JSONField(name = "name")
        private String name;
    }
}