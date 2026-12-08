package com.liuchink.chinkutils.wechat.freepublish.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatFreePublishNewsItem {
    @JSONField(name = "title")
    private String title;

    @JSONField(name = "author")
    private String author;

    @JSONField(name = "digest")
    private String digest;

    @JSONField(name = "content")
    private String content;

    @JSONField(name = "content_source_url")
    private String contentSourceUrl;

    @JSONField(name = "thumb_media_id")
    private String thumbMediaId;

    @JSONField(name = "thumb_url")
    private String thumbUrl;

    @JSONField(name = "need_open_comment")
    private Integer needOpenComment; // 0不打开，1打开

    @JSONField(name = "only_fans_can_comment")
    private Integer onlyFansCanComment; // 0所有人，1粉丝

    @JSONField(name = "url")
    private String url;

    @JSONField(name = "is_deleted")
    private Boolean isDeleted;
}