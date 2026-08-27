package com.liuchink.chinkutils.wechat.mini.customservice.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liugang
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatDeleteKfAccountReq {
    @JSONField(name = "kf_account")
    private String kfAccount; // 完整客服账号，格式：账号前缀@公众号微信号

    @JSONField(name = "business_id")
    private String businessId; // 非必填，客服子商户的business_id
}