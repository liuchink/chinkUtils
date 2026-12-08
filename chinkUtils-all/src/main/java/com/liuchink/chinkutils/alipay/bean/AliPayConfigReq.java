package com.liuchink.chinkutils.alipay.bean;

import lombok.Data;

/**
 * @author liuchink
 * @since 2025/3/5 8:31
 */
@Data
public class AliPayConfigReq {
    private String payAppId;
    private String payPrivateKey;
    private String payPublicKey;
}
