package com.liuchink.chinkutils.dify.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

import java.util.List;

/**
 * @author wangluo
 * @since 2024/8/2 7:21
 */
@Data
public class ParametersFileTypeConfigResp {
    @JSONField(name = "enabled")
    private Boolean enabled;
    @JSONField(name = "number_limits")
    private int numberLimits = 3;
    @JSONField(name = "transfer_methods")
    private List<String> transferMethods;
}
