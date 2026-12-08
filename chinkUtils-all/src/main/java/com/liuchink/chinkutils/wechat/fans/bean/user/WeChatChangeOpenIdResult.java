package com.liuchink.chinkutils.wechat.fans.bean.user;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatChangeOpenIdResult {
    @JSONField(name = "ori_openid")
    private String oriOpenId;

    @JSONField(name = "new_openid")
    private String newOpenId;

    @JSONField(name = "err_msg")
    private String errMsg;
}