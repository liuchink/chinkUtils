package com.liuchink.chinkutils.dingtalk.certificate.bean;

import lombok.Data;

/**
 * @author liugang
 * @since 2023/7/7 11:25
 */
@Data
public class DingTalkCreateCorpAccessTokenReq {
    private String suiteKey;
    private String suiteSecret;
    private String authCorpId;
    private String suiteTicket;
}
