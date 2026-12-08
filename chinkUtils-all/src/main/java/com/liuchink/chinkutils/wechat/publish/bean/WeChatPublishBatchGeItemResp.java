package com.liuchink.chinkutils.wechat.publish.bean;

import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * @author liuchink
 * @since 2018/1/7 21:45
 */
@Data
public class WeChatPublishBatchGeItemResp {

    @JSONField(name = "article_id")
    private String articleId;
    @JSONField(name = "content")
    private WeChatPublishBatchGeContentResp weChatPublishBatchGeContentResp;
}
