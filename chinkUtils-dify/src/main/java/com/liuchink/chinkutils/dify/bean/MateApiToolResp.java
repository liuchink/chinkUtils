package com.liuchink.chinkutils.dify.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author wangluo
 * @since 2024/8/2 7:21
 */
@Data
public class MateApiToolResp {
    @JSONField(name = "background")
    private String background;
    @JSONField(name = "content")
    private String content;
}
