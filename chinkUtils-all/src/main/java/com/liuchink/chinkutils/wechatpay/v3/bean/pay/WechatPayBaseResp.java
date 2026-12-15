package com.liuchink.chinkutils.wechatpay.v3.bean.pay;

import lombok.Data;

/**
 * @author liuchink
 * @since 2025/1/13 16:25
 */
@Data
public class WechatPayBaseResp {
    private Integer httpStatusCode;
    private String code;
    private String message;

    public WechatPayBaseResp() {
        this.code = "0";
        this.message = "请求成功";
    }
}
