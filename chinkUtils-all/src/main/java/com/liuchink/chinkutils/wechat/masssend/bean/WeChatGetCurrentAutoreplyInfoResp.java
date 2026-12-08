package com.liuchink.chinkutils.wechat.masssend.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class WeChatGetCurrentAutoreplyInfoResp extends WeChatCommonResp {

    @JSONField(name = "is_add_friend_reply_open")
    private Integer isAddFriendReplyOpen; // 0-未开启 1-开启

    @JSONField(name = "is_autoreply_open")
    private Integer isAutoreplyOpen; // 0-未开启 1-开启

    @JSONField(name = "add_friend_autoreply_info")
    private WeChatAddFriendAutoreplyInfo addFriendAutoreplyInfo;

    @JSONField(name = "message_default_autoreply_info")
    private WeChatMessageDefaultAutoreplyInfo messageDefaultAutoreplyInfo;

    @JSONField(name = "keyword_autoreply_info")
    private WeChatKeywordAutoreplyInfo keywordAutoreplyInfo;
}