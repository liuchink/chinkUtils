package com.liuchink.chinkutils.wechat.mini.customservice.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liugang
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatGetBusinessReq {
    @JSONField(name = "business_id")
    private String businessId; // 非必填，与account_name选填一个

    @JSONField(name = "account_name")
    private String accountName; // 非必填，与business_id选填一个
}