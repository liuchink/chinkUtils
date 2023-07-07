package com.liuchink.chinkutils.dingtalk.certificate.bean;

import lombok.Data;

/**
 * @author liugang
 * @since 2023/7/7 11:23
 */
@Data
public class DingTalkCreateAccessTokenReq {
    private String appKey;
    private String appSecret;
}
