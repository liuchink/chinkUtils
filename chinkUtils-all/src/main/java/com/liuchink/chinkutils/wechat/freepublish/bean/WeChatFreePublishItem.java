package com.liuchink.chinkutils.wechat.freepublish.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatFreePublishItem {
    @JSONField(name = "article_id")
    private String articleId;

    @JSONField(name = "content")
    private WeChatFreePublishContent content;

    @JSONField(name = "update_time")
    private Integer updateTime;
}