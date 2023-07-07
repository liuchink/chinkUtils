package com.liuchink.chinkutils.dingtalk.certificate.bean;

import lombok.Data;

/**
 * @author liugang
 * @since 2023/7/7 11:21
 */
@Data
public class DingTalkCreateSsoAccessTokenReq {
    private String corpid;
    private String ssoSecret;
}
