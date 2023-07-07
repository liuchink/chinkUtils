package com.liuchink.chinkutils.dingtalk.identity.bean;

import lombok.Data;

/**
 * @author liugang
 * @since 2023/7/7 13:30
 */
@Data
public class DingTalkGetUserInfoByCodeReq {
    private String accessKey;
    private String accessSecret;
    private String suiteTicket;
    private String tmpAuthCode;
}
