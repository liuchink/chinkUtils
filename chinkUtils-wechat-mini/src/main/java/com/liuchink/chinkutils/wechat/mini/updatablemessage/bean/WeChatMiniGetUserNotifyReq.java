package com.liuchink.chinkutils.wechat.mini.updatablemessage.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liugang
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatMiniGetUserNotifyReq {
    @JSONField(name = "openid")
    private String openId; // 用户身份标识符

    @JSONField(name = "notify_type")
    private Integer notifyType; // 卡片id

    @JSONField(name = "notify_code")
    private String notifyCode; // 动态更新令牌
}