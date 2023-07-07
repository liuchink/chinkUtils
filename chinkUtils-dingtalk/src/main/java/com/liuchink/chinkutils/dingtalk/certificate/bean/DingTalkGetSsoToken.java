package com.liuchink.chinkutils.dingtalk.certificate.bean;

import lombok.Data;

/**
 * @author liugang
 * @since 2023/7/7 13:13
 */
@Data
public class DingTalkGetSsoToken {
    private String corpId;
    private String corpSecret;
}
