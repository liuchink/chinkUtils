package com.liuchink.chinkutils.wechat.masssend.bean;

import com.alibaba.fastjson.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 微信自动回复配置响应（顶层）
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatAutoReplyResp extends WeChatCommonResp {

    @JSONField(name = "is_add_friend_reply_open")
    private Integer isAddFriendReplyOpen;

    @JSONField(name = "is_autoreply_open")
    private Integer isAutoreplyOpen;

    @JSONField(name = "add_friend_autoreply_info")
    private WeChatAddFriendAutoreplyInfoResp addFriendAutoreplyInfo;

    @JSONField(name = "message_default_autoreply_info")
    private WeChatMessageDefaultAutoreplyInfoResp messageDefaultAutoreplyInfo;

    @JSONField(name = "keyword_autoreply_info")
    private WeChatKeywordAutoreplyInfoResp keywordAutoreplyInfo;
}