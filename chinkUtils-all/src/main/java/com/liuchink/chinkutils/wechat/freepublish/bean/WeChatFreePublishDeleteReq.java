package com.liuchink.chinkutils.wechat.freepublish.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatFreePublishDeleteReq {
    @JSONField(name = "article_id")
    private String articleId;

    @JSONField(name = "index")
    private Integer index; // 非必填，要删除的文章在图文消息中的位置，从1开始，不填或填0删除全部
}