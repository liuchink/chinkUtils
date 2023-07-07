package com.liuchink.chinkutils.aliyun.sms.bean;

import com.google.common.collect.Lists;
import lombok.Data;

import java.util.List;

/**
 * @author 刘钢
 * @since 2022/5/7 9:37
 */
@Data
public class AliyunSmsBatchSendReq {
    public AliyunSmsBatchSendReq() {
        this.phone = Lists.newArrayList();
        this.signName = Lists.newArrayList();
        this.templateParam = Lists.newArrayList();
        this.smsUpExtendCode = Lists.newArrayList();
    }
    private List<String> phone;
    private List<String> signName;
    private String templateCode;
    private List<String> templateParam;
    private List<String> smsUpExtendCode;
    private String outId;
}
