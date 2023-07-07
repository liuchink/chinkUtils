package com.liuchink.chinkutils.aliyun.dypns.bean;

import lombok.Data;

/**
 * @author 刘钢
 * @since 2022/5/7 9:37
 */
@Data
public class AliyunDypnsVerifyMobileReq {
    private String accessCode;
    private String phoneNumber;
    private String outId;
}
