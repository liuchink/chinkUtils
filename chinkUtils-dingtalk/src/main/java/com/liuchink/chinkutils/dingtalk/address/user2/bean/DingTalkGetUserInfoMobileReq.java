package com.liuchink.chinkutils.dingtalk.address.user2.bean;

import lombok.Data;

/**
 * @author liugang
 * @since 2023/7/7 13:58
 */
@Data
public class DingTalkGetUserInfoMobileReq {
    private String accessToken;
    private String mobile;
    private String supportExclusiveAccountSearch;
}
