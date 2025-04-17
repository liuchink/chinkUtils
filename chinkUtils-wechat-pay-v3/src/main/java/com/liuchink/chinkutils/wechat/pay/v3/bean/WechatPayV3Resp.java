package com.liuchink.chinkutils.wechat.pay.v3.bean;

import lombok.Data;

/**
 * @author liugang
 * @since 2025/1/13 16:25
 */
@Data
public class WechatPayV3Resp<T> {
    private Integer httpStatusCode;
    private String responseBody;
    private String errorCode;
    private String errorMessage;
    private T result;

    public WechatPayV3Resp() {
        this.errorCode = "0";
        this.errorMessage = "请求成功";
    }
}
