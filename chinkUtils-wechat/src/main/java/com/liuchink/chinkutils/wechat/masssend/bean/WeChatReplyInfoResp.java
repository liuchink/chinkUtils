package com.liuchink.chinkutils.wechat.masssend.bean;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

/**
 * 回复信息
 */
@Data
public class WeChatReplyInfoResp {

    @JSONField(name = "type")
    private String type;

    @JSONField(name = "content")
    private String content;

    @JSONField(name = "news_info")
    private WeChatNewsInfoResp newsInfo;
}