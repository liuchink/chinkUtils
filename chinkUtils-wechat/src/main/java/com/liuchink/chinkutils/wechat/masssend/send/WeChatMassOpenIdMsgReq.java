package com.liuchink.chinkutils.wechat.masssend.send;

import com.alibaba.fastjson2.annotation.JSONField;
import com.google.common.collect.Lists;
import com.liuchink.chinkutils.wechat.masssend.bean.*;
import lombok.Data;
import lombok.ToString;

import java.util.List;

/**
 * 根据标签群发
 *
 * @author liugang
 * @since 2018/1/4 13:48
 */
@Data
@ToString(callSuper = true)
public class WeChatMassOpenIdMsgReq {

    public WeChatMassOpenIdMsgReq() {
        this.toUser = Lists.newArrayList();
    }

    @JSONField(name = "touser")
    private List<String> toUser;
    @JSONField(name = "clientmsgid")
    private String clientMsgId;
    @JSONField(name = "msgtype")
    private String msgType;
    @JSONField(name = "mpnews")
    private WeChatMassMpNewsReq weChatMassMpNewsReq;
    @JSONField(name = "text")
    private WeChatMassTextReq weChatMassTextReq;
    @JSONField(name = "voice")
    private WeChatMassVoiceReq weChatMassVoiceReq;
    @JSONField(name = "image")
    private WeChatMassImageReq weChatMassImageReq;
    @JSONField(name = "mpvideo")
    private WeChatMassVideoReq weChatMassVideoReq;
    @JSONField(name = "wxcard")
    private WeChatMassWxCardReq weChatMassWxCardReq;
}
