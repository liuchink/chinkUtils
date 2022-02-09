package com.liuchink.chinkutils.baidu.bean.ip;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2022/2/9 15:47
 */
@Data
public class IpRespContent implements Serializable {
    private static final long serialVersionUID = -1719761766991035369L;
    private String address;
    @JSONField(name = "address_detail")
    private IpRespContentAddressDetail ipRespContentAddressDetail;
    @JSONField(name = "point")
    private IpRespContentPoint ipRespContentPoint;
}
