package com.liuchink.chinkutils.wechat.freepublish.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatFreePublishGetArticleDetailItem {
    @JSONField(name = "idx")
    private Integer idx;

    @JSONField(name = "article_url")
    private String articleUrl;
}