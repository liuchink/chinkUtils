package com.liuchink.chinkutils.wechat.mini.customservice.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liugang
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatCancelKfAdminReq {
    @JSONField(name = "kf_openid")
    private String kfOpenId; // 账号openid

    @JSONField(name = "business_id")
    private String businessId; // 非必填，客服子商户的business_id
}