package com.liuchink.chinkutils.wechat.freepublish.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class WeChatFreePublishGetArticleResp extends WeChatCommonResp {

    @JSONField(name = "news_item")
    private List<WeChatFreePublishNewsItem> newsItem;
}