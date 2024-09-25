package com.liuchink.chinkutils.sms.aliyun.bean.req;

import lombok.Data;

/**
 * @author liugang
 * @since 2024/9/25 10:47
 */
@Data
public class AliyunQuerySendDetailsReq {
    private String phoneNumber;
    private String bizId;
    private String sendDate;
    private Integer pageSize;
    private Integer currentPage;
}
