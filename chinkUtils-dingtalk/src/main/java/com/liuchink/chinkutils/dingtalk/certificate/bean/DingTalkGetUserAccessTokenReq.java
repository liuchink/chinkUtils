package com.liuchink.chinkutils.dingtalk.certificate.bean;

import lombok.Data;

/**
 * @author liugang
 * @since 2023/7/7 11:28
 */
@Data
public class DingTalkGetUserAccessTokenReq {
    private String clientId;
    private String clientSecret;
    private String code;
    private String grantType;
    private String refreshToken;
}
