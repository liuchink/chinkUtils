package com.liuchink.chinkutils.alipay.bean;

import lombok.Data;

/**
 * @author liugang
 * @since 2025/3/5 8:31
 */
@Data
public class AliPayConfigReq {
    private String payAppId;
    private String appPrivateKey;
    private String appPublicKey;
}
