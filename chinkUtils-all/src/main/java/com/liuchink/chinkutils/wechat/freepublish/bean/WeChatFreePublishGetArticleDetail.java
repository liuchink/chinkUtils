package com.liuchink.chinkutils.wechat.freepublish.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

import java.util.List;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatFreePublishGetArticleDetail {
    @JSONField(name = "count")
    private Integer count;

    @JSONField(name = "item")
    private List<WeChatFreePublishGetArticleDetailItem> item;
}