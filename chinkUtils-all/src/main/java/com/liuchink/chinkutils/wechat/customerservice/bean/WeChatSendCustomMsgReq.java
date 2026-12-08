package com.liuchink.chinkutils.wechat.customerservice.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

import java.util.List;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatSendCustomMsgReq {
    @JSONField(name = "touser")
    private String toUser;

    @JSONField(name = "msgtype")
    private String msgType; // text, image, voice, video, music, news, mpnews, mpnewsarticle, msgmenu, wxcard, miniprogrampage

    @JSONField(name = "text")
    private Text text;

    @JSONField(name = "image")
    private Image image;

    @JSONField(name = "voice")
    private Voice voice;

    @JSONField(name = "video")
    private Video video;

    @JSONField(name = "music")
    private Music music;

    @JSONField(name = "news")
    private News news;

    @JSONField(name = "mpnews")
    private MpNews mpNews;

    @JSONField(name = "mpnewsarticle")
    private MpNewsArticle mpNewsArticle;

    @JSONField(name = "msgmenu")
    private MsgMenu msgMenu;

    @JSONField(name = "wxcard")
    private WxCard wxCard;

    @JSONField(name = "miniprogrampage")
    private MiniprogramPage miniprogramPage;

    @JSONField(name = "customservice")
    private CustomService customService;

    @JSONField(name = "aimsgcontext")
    private AiMsgContext aiMsgContext;

    @JSONField(name = "businessid")
    private String businessId; // 非必填

    @Data
    public static class Text {
        @JSONField(name = "content")
        private String content;
    }

    @Data
    public static class Image {
        @JSONField(name = "media_id")
        private String mediaId;
    }

    @Data
    public static class Voice {
        @JSONField(name = "media_id")
        private String mediaId;
    }

    @Data
    public static class Video {
        @JSONField(name = "media_id")
        private String mediaId;

        @JSONField(name = "thumb_media_id")
        private String thumbMediaId;

        @JSONField(name = "title")
        private String title;

        @JSONField(name = "description")
        private String description;
    }

    @Data
    public static class Music {
        @JSONField(name = "title")
        private String title;

        @JSONField(name = "description")
        private String description;

        @JSONField(name = "musicurl")
        private String musicUrl;

        @JSONField(name = "hqmusicurl")
        private String hqMusicUrl;

        @JSONField(name = "thumb_media_id")
        private String thumbMediaId;
    }

    @Data
    public static class News {
        @JSONField(name = "articles")
        private List<NewsArticle> articles;
    }

    @Data
    public static class NewsArticle {
        @JSONField(name = "title")
        private String title;

        @JSONField(name = "description")
        private String description;

        @JSONField(name = "picurl")
        private String picUrl;

        @JSONField(name = "url")
        private String url;
    }

    @Data
    public static class MpNews {
        @JSONField(name = "media_id")
        private String mediaId;
    }

    @Data
    public static class MpNewsArticle {
        @JSONField(name = "article_id")
        private String articleId;
    }

    @Data
    public static class MsgMenu {
        @JSONField(name = "head_content")
        private String headContent;

        @JSONField(name = "list")
        private List<MsgMenuItem> list;

        @JSONField(name = "tail_content")
        private String tailContent;
    }

    @Data
    public static class MsgMenuItem {
        @JSONField(name = "id")
        private String id;

        @JSONField(name = "content")
        private String content;
    }

    @Data
    public static class WxCard {
        @JSONField(name = "card_id")
        private String cardId;
    }

    @Data
    public static class MiniprogramPage {
        @JSONField(name = "title")
        private String title;

        @JSONField(name = "appid")
        private String appId;

        @JSONField(name = "pagepath")
        private String pagePath;

        @JSONField(name = "thumb_media_id")
        private String thumbMediaId;
    }

    @Data
    public static class CustomService {
        @JSONField(name = "kf_account")
        private String kfAccount;
    }

    @Data
    public static class AiMsgContext {
        @JSONField(name = "is_ai_msg")
        private Integer isAiMsg; // 0-不增加，1-增加
    }
}