package com.liuchink.chinkutils.sms.aliyun.bean.resp;

import java.util.List;

import org.apache.commons.compress.utils.Lists;

import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2024/9/25 13:23
 */
@Data
public class AliyunSmsSendDetails {
    @JSONField(name = "SmsSendDetailDTO")
    List<AliyunSmsSendDetail> listAliyunSmsSendDetail;

    public AliyunSmsSendDetails() {
        this.listAliyunSmsSendDetail = Lists.newArrayList();
    }
}
