package com.liuchink.chinkutils.wechat.customerservice.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatSessionInfo {
    @JSONField(name = "createtime")
    private Integer createTime; // 会话接入时间，unix时间戳

    @JSONField(name = "openid")
    private String openId;
}