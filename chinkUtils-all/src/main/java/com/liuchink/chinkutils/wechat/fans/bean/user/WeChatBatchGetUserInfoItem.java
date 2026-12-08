package com.liuchink.chinkutils.wechat.fans.bean.user;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatBatchGetUserInfoItem {
    @JSONField(name = "openid")
    private String openId;

    @JSONField(name = "lang")
    private String lang; // 非必填，zh_CN 简体，zh_TW 繁体，en 英语
}