package com.liuchink.chinkutils.wechat.fans.bean.tag;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatDeleteTagReq {
    @JSONField(name = "tag")
    private WeChatDeleteTag tag;

    @Data
    public static class WeChatDeleteTag {
        @JSONField(name = "id")
        private Integer id;
    }
}