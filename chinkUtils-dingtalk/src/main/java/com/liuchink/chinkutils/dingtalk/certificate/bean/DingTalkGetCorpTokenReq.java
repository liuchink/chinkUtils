package com.liuchink.chinkutils.dingtalk.certificate.bean;

import lombok.Data;

/**
 * @author liugang
 * @since 2023/7/7 13:07
 */
@Data
public class DingTalkGetCorpTokenReq {
    private String accessKey;
    private String accessSecret;
    private String suiteTicket;
    private String authCorpid;
}
