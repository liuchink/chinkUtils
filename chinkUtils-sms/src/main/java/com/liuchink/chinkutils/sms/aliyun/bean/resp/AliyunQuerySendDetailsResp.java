package com.liuchink.chinkutils.sms.aliyun.bean.resp;

import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author liugang
 * @since 2024/9/24 10:22
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class AliyunQuerySendDetailsResp extends AliyunSmsBaseResp {
    @JSONField(name = "TotalCount")
    private String totalCount;
    @JSONField(name = "SmsSendDetailDTOs")
    private AliyunSmsSendDetails aliyunSmsSendDetails;

}
