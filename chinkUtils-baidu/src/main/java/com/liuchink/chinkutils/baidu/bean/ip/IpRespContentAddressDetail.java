package com.liuchink.chinkutils.baidu.bean.ip;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2022/2/9 15:47
 */
@Data
public class IpRespContentAddressDetail implements Serializable {
    private static final long serialVersionUID = -1719761766991035369L;
    private String city;
    @JSONField(name = "city_code")
    private String cityCode;
}
