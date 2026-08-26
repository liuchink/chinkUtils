package com.liuchink.chinkutils.wechat.masssend.bean;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

/**
 * 匹配的关键词信息
 */
@Data
public class WeChatKeywordInfoResp {

    @JSONField(name = "type")
    private String type;

    @JSONField(name = "content")
    private String content;

    @JSONField(name = "match_mode")
    private String matchMode;
}