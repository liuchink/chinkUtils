package com.liuchink.chinkutils.dingtalk.address.user2.bean;

import lombok.Data;

/**
 * @author liugang
 * @since 2023/7/7 13:58
 */
@Data
public class DingTalkGetUserInfoDetailReq {
    private String accessToken;
    private String userId;
    private String language;
}
