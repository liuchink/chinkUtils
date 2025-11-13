package com.liuchink.chinkutils.dify.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liugang
 * @since 2025/11/12 10:50
 */
@Data
public class DifyBaseResp {
    @JSONField(name = "code")
    private String code;
    @JSONField(name = "message")
    private String message;
    @JSONField(name = "status")
    private String status;

    public DifyBaseResp() {
        this.code = "0";
        this.message = "success";
        this.status = "200";
    }
}
