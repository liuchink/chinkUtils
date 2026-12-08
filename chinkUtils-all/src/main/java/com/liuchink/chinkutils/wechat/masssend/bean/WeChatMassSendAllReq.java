package com.liuchink.chinkutils.wechat.masssend.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

import java.util.List;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatMassSendAllReq {
    @JSONField(name = "filter")
    private Filter filter;

    @JSONField(name = "msgtype")
    private String msgType; // mpnews, text, voice, images, mpvideo, wxcard

    @JSONField(name = "mpnews")
    private MpNews mpNews;

    @JSONField(name = "text")
    private Text text;

    @JSONField(name = "voice")
    private Voice voice;

    @JSONField(name = "images")
    private Images images;

    @JSONField(name = "mpvideo")
    private MpVideo mpVideo;

    @JSONField(name = "wxcard")
    private WxCard wxCard;

    @JSONField(name = "clientmsgid")
    private String clientMsgId; // 非必填，长度限制32字节

    @Data
    public static class Filter {
        @JSONField(name = "is_to_all")
        private String isToAll; // true 或 false

        @JSONField(name = "tag_id")
        private String tagId; // is_to_all 为 false 时必填
    }

    @Data
    public static class MpNews {
        @JSONField(name = "media_id")
        private String mediaId;
    }

    @Data
    public static class Text {
        @JSONField(name = "content")
        private String content;
    }

    @Data
    public static class Voice {
        @JSONField(name = "media_id")
        private String mediaId;
    }

    @Data
    public static class Images {
        @JSONField(name = "media_ids")
        private List<String> mediaIds;

        @JSONField(name = "recommend")
        private String recommend; // 推荐语

        @JSONField(name = "title")
        private String title; // 标题

        @JSONField(name = "need_open_comment")
        private Integer needOpenComment; // 1-开启，0-关闭

        @JSONField(name = "only_fans_can_comment")
        private Integer onlyFansCanComment; // 1-开启，0-关闭
    }

    @Data
    public static class MpVideo {
        @JSONField(name = "media_id")
        private String mediaId;
    }

    @Data
    public static class WxCard {
        @JSONField(name = "card_id")
        private String cardId;
    }
}