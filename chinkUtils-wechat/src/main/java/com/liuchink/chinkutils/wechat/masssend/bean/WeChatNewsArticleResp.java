package com.liuchink.chinkutils.wechat.masssend.bean;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

/**
 * 图文消息文章
 */
@Data
public class WeChatNewsArticleResp {

    @JSONField(name = "title")
    private String title;

    @JSONField(name = "digest")
    private String digest;

    @JSONField(name = "author")
    private String author;

    @JSONField(name = "show_cover")
    private Integer showCover;

    @JSONField(name = "cover_url")
    private String coverUrl;

    @JSONField(name = "content_url")
    private String contentUrl;

    @JSONField(name = "source_url")
    private String sourceUrl;
}