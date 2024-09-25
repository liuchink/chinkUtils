package com.liuchink.chinkutils.sms.aliyun.bean.resp;

import com.alibaba.fastjson2.annotation.JSONField;
import com.liuchink.chinkutils.date.ChinkDateValueUtils;

import lombok.Data;

/**
 * @author liugang
 * @since 2024/9/24 10:22
 */
@Data
public class AliyunSmsBaseResp {
    private boolean success;
    @JSONField(name = "Code")
    private String code;
    @JSONField(name = "Message")
    private String message;
    @JSONField(name = "RequestId")
    private String requestId;
    private String timestamp;

    public AliyunSmsBaseResp() {
        this.success = true;
        this.code = "OK";
        this.message = "OK";
        this.timestamp = ChinkDateValueUtils.getNowDateTime().toString();
    }
}
