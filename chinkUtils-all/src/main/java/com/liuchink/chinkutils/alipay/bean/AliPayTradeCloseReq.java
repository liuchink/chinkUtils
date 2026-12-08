package com.liuchink.chinkutils.alipay.bean;

import lombok.Data;

/**
 * @author liuchink
 * @since 2025/4/17 10:33
 */
@Data
public class AliPayTradeCloseReq {
    private String tradeNo;
    private String outTradeNo;
}
