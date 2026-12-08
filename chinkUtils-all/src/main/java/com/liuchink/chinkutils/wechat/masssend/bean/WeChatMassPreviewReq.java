package com.liuchink.chinkutils.wechat.masssend.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatMassPreviewReq {
    @JSONField(name = "touser")
    private String toUser; // 与 towxname 二选一

    @JSONField(name = "towxname")
    private String toWxName; // 与 touser 二选一

    @JSONField(name = "msgtype")
    private String msgType; // mpnews, text, voice, music, image, mpvideo, wxcard

    @JSONField(name = "mpnews")
    private MpNews mpNews;

    @JSONField(name = "text")
    private Text text;

    @JSONField(name = "voice")
    private Voice voice;

    @JSONField(name = "music")
    private Music music;

    @JSONField(name = "image")
    private Image image;

    @JSONField(name = "mpvideo")
    private MpVideo mpVideo;

    @JSONField(name = "wxcard")
    private WxCard wxCard;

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
    public static class Music {
        @JSONField(name = "media_id")
        private String mediaId;
    }

    @Data
    public static class Image {
        @JSONField(name = "media_id")
        private String mediaId;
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

        @JSONField(name = "card_ext")
        private CardExt cardExt;

        @Data
        public static class CardExt {
            @JSONField(name = "code")
            private String code;

            @JSONField(name = "openid")
            private String openId;

            @JSONField(name = "timestamp")
            private String timestamp;

            @JSONField(name = "signature")
            private String signature;
        }
    }
}