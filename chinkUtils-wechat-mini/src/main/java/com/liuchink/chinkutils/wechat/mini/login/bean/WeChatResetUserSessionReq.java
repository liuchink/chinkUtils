package com.liuchink.chinkutils.wechat.mini.login.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liugang
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatResetUserSessionReq {
    @JSONField(name = "openid")
    private String openId; // 用户唯一标识符

    @JSONField(name = "signature")
    private String signature; // 用户登录态签名，hmac_sha256(session_key, "")

    @JSONField(name = "sig_method")
    private String sigMethod; // 签名哈希方法，目前只支持 hmac_sha256
}