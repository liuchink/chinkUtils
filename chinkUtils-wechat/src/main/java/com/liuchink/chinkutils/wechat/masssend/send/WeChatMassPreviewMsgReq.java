package com.liuchink.chinkutils.wechat.masssend.send;

import com.alibaba.fastjson2.annotation.JSONField;
import com.liuchink.chinkutils.wechat.masssend.bean.*;
import lombok.Data;
import lombok.ToString;

/**
 * 根据标签群发
 *
 * @author liugang
 * @since 2018/1/4 13:48
 */
@Data
@ToString(callSuper = true)
public class WeChatMassPreviewMsgReq {
    @JSONField(name = "touser")
    private String toUser;
    @JSONField(name = "towxname")
    private String toWxname;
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
