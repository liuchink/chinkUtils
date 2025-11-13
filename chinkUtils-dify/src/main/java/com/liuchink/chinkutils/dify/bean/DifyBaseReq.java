package com.liuchink.chinkutils.dify.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liugang
 * @since 2025/11/12 10:50
 */
@Data
public class DifyBaseReq {
    @JSONField(name = "user")
    private String user;
}
