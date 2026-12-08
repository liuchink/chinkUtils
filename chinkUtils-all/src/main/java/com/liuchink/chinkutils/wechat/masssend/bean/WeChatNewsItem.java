package com.liuchink.chinkutils.wechat.masssend.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatNewsItem {
    @JSONField(name = "title")
    private String title;

    @JSONField(name = "digest")
    private String digest;

    @JSONField(name = "author")
    private String author;

    @JSONField(name = "show_cover")
    private Integer showCover; // 0-不显示 1-显示

    @JSONField(name = "cover_url")
    private String coverUrl;

    @JSONField(name = "content_url")
    private String contentUrl;

    @JSONField(name = "source_url")
    private String sourceUrl;
}