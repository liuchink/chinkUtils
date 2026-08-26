package com.liuchink.chinkutils.wechat.masssend.bean;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

/**
 * 关注后自动回复信息
 */
@Data
public class WeChatAddFriendAutoreplyInfoResp {

    @JSONField(name = "type")
    private String type;

    @JSONField(name = "content")
    private String content;
}