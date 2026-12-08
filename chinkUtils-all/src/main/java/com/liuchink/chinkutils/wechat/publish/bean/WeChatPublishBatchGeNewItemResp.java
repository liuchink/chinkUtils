package com.liuchink.chinkutils.wechat.publish.bean;

import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * @author liuchink
 * @since 2018/1/7 21:45
 */
@Data
public class WeChatPublishBatchGeNewItemResp {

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
    @JSONField(name = "show_cover_pic")
    private String showCoverPic;
    @JSONField(name = "need_open_comment")
    private String needOpenComment;
    @JSONField(name = "only_fans_can_comment")
    private String onlyFansCanComment;
    @JSONField(name = "url")
    private String url;
    @JSONField(name = "is_deleted")
    private String isDeleted;
}
