package com.liuchink.chinkutils.wechat.mini.qrcode.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liugang
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatQuotaInfo {
    @JSONField(name = "remain_visit_quota")
    private Long remainVisitQuota; // 单天剩余访问次数
}