package com.liuchink.chinkutils.alipay.bean;

/**
 * @author liuchink
 * @since 2022/2/9 10:04
 */
public enum AliPayPageExcuteMethod {
    POST("post"), GET("get");

    private final String value;

    AliPayPageExcuteMethod(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
