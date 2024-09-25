package com.liuchink.chinkutils.sms.aliyun.bean.req;

import lombok.Data;

/**
 * @author 刘钢
 * @since 2022/5/7 9:37
 */
@Data
public class AliyunSmsSendReq {
    private String phone;
    private String signName;
    private String templateCode;
    private String templateParam;
    private String smsUpExtendCode;
    private String outId;
}
