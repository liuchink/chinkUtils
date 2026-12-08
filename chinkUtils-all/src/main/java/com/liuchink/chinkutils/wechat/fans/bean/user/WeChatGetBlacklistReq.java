package com.liuchink.chinkutils.wechat.fans.bean.user;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatGetBlacklistReq {
    @JSONField(name = "begin_openid")
    private String beginOpenId; // 非必填，起始OpenID，为空时从开头拉取
}