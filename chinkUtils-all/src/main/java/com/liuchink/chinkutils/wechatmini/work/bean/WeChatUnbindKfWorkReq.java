package com.liuchink.chinkutils.wechatmini.work.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatUnbindKfWorkReq {
    @JSONField(name = "corpid")
    private String corpId; // 企业ID
}