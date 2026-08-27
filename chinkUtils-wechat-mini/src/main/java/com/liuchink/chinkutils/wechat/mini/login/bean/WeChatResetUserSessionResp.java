package com.liuchink.chinkutils.wechat.mini.login.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author liugang
 * @since 2026/8/27 8:33
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class WeChatResetUserSessionResp extends WeChatCommonResp {

    @JSONField(name = "openid")
    private String openId; // 用户唯一标识符

    @JSONField(name = "session_key")
    private String sessionKey; // 重置后的用户登录态
}