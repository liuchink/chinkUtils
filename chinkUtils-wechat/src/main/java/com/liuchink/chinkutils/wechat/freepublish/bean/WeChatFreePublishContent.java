package com.liuchink.chinkutils.wechat.freepublish.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

import java.util.List;

/**
 * @author liugang
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatFreePublishContent {
    @JSONField(name = "news_item")
    private List<WeChatFreePublishNewsItem> newsItem;
}