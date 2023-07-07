package com.liuchink.chinkutils.dingtalk.identity.bean;

import lombok.Data;

/**
 * @author liugang
 * @since 2023/7/7 13:30
 */
@Data
public class DingTalkGetAdminUserInfoReq {
    private String accessToken;
    private String code;
}
