package com.liuchink.chinkutils.wechat.mini.customservice.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liugang
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatKfInfo {
    @JSONField(name = "kf_account")
    private String kfAccount; // 完整客服账号

    @JSONField(name = "kf_nick")
    private String kfNick; // 客服昵称

    @JSONField(name = "kf_id")
    private String kfId; // 客服编号

    @JSONField(name = "kf_headimgurl")
    private String kfHeadImgUrl; // 客服头像

    @JSONField(name = "kf_wx")
    private String kfWx; // 已绑定的微信号

    @JSONField(name = "invite_wx")
    private String inviteWx; // 邀请绑定的微信号

    @JSONField(name = "invite_expire_time")
    private String inviteExpireTime; // 邀请过期时间，Unix 时间戳

    @JSONField(name = "invite_status")
    private String inviteStatus; // waiting, rejected, expired

    @JSONField(name = "kf_openid")
    private String kfOpenId; // 客服 openid
}