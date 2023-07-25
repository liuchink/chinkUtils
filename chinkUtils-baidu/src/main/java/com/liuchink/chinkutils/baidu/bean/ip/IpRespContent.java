package com.liuchink.chinkutils.baidu.bean.ip;


import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2022/2/9 15:47
 */
@Data
public class IpRespContent  {
    private String address;
    @JSONField(name = "address_detail")
    private IpRespContentAddressDetail ipRespContentAddressDetail;
    @JSONField(name = "point")
    private IpRespContentPoint ipRespContentPoint;
}
