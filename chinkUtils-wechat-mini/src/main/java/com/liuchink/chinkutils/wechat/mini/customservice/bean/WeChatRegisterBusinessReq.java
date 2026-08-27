package com.liuchink.chinkutils.wechat.mini.customservice.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liugang
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatRegisterBusinessReq {
    @JSONField(name = "account_name")
    private String accountName; // 商户账号名，6-30字符，英文、数字、下划线

    @JSONField(name = "nickname")
    private String nickname; // 商户昵称，4-30字符（中文视为2字符）

    @JSONField(name = "icon_media_id")
    private String iconMediaId; // 头像临时素材mediaid

    @JSONField(name = "transfer_to_commkf")
    private Boolean transferToCommkf; // 非必填，是否转发到通用客服
}