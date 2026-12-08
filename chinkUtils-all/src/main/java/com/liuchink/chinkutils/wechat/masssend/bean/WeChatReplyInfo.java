package com.liuchink.chinkutils.wechat.masssend.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatReplyInfo {
    @JSONField(name = "type")
    private String type; // text, img, voice, video, news

    @JSONField(name = "content")
    private String content; // 文本内容或mediaID

    @JSONField(name = "news_info")
    private WeChatNewsInfo newsInfo; // 仅当 type=news 时存在
}