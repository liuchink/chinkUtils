package com.liuchink.chinkutils.wechat.menu.bean;

import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * @author liuchink
 * @since 2021/11/29 14:04
 */
@Data
public class WeChatCurrentSelfMenuSubButtonListNewsInfoListResp {
    @JSONField(name = "title")
    private String title;
    @JSONField(name = "author")
    private String author;
    @JSONField(name = "digest")
    private String digest;
    @JSONField(name = "show_cover")
    private Integer showCover;
    @JSONField(name = "cover_url")
    private String coverUrl;
    @JSONField(name = "content_url")
    private String contentUrl;
    @JSONField(name = "source_url")
    private String sourceUrl;
}
