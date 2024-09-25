package com.liuchink.chinkutils.sms.aliyun.bean.resp;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liugang
 * @since 2024/9/25 13:24
 */
@Data
public class AliyunSmsSendDetail {
    @JSONField(name = "ErrCode")
    private String errCode;
    @JSONField(name = "TemplateCode")
    private String templateCode;
    @JSONField(name = "OutId")
    private String outId;
    @JSONField(name = "ReceiveDate")
    private String receiveDate;
    @JSONField(name = "SendDate")
    private String sendDate;
    @JSONField(name = "PhoneNum")
    private String phoneNum;
    @JSONField(name = "Content")
    private String content;
    @JSONField(name = "SendStatus")
    private String sendStatus;
}
