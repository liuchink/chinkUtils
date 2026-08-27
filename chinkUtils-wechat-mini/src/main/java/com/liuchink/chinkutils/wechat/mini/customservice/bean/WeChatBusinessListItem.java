package com.liuchink.chinkutils.wechat.mini.customservice.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liugang
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatBusinessListItem {
    @JSONField(name = "business_id")
    private String businessId; // 商户ID

    @JSONField(name = "account_name")
    private String accountName; // 商户账号名称

    @JSONField(name = "nickname")
    private String nickname; // 商户昵称

    @JSONField(name = "icon_media_id")
    private String iconMediaId; // 商户头像
}