package com.liuchink.chinkutils.wechat.customerservice.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatWaitCaseInfo {
    @JSONField(name = "latest_time")
    private Integer latestTime; // 用户的最后一条消息的时间，unix时间戳

    @JSONField(name = "openid")
    private String openId;
}