package com.liuchink.chinkutils.dify.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author wangluo
 * @since 2024/8/2 7:21
 */
@Data
public class MateToolIconsResp {
    @JSONField(name = "dalle2")
    private String dalle2;
    @JSONField(name = "api_tool")
    private MateApiToolResp apiTool;
}
