package com.liuchink.chinkutils.wechat.datacube.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatGetUpstreamMsgDistMonthReq {
    @JSONField(name = "begin_date")
    private String beginDate; // 格式 yyyy-MM-dd，跨度不超过15天

    @JSONField(name = "end_date")
    private String endDate; // 格式 yyyy-MM-dd
}