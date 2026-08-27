package com.liuchink.chinkutils.wechat.mini.qrcode.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liugang
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatGenerateNFCSchemeReq {
    @JSONField(name = "jump_wxa")
    private WeChatJumpWxa jumpWxa; // 非必填，跳转目标小程序信息

    @JSONField(name = "model_id")
    private String modelId; // 必填，scheme对应的设备model_id

    @JSONField(name = "sn")
    private String sn; // 非必填，scheme对应的设备sn，仅一机一码时填写
}