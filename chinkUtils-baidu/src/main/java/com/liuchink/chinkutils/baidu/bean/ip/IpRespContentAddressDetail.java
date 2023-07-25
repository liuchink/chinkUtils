package com.liuchink.chinkutils.baidu.bean.ip;


import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2022/2/9 15:47
 */
@Data
public class IpRespContentAddressDetail  {
    private String city;
    @JSONField(name = "city_code")
    private String cityCode;
}
