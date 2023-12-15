package com.liuchink.chinkutils.net.bean;

import lombok.Data;

/**
 * @author liugang
 * @since 2021/6/1 15:19
 */
@Data
public class HttpProxy {
    private String hostName;
    private Integer port;

    public HttpProxy() {
        this.hostName = "127.0.0.1";
        this.port = 80;
    }
}
