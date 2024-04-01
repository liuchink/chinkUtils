package com.liuchink.chinkutils.tianditu.bean;

import lombok.Data;

/**
 * @author liugang
 * @since 2024/03/20 09:45
 */
@Data
public class GeoCoderResponse {

    private String status;
    private String msg;
    private GeoCoderLocationResponse geoCoderLocationResponse;
}
