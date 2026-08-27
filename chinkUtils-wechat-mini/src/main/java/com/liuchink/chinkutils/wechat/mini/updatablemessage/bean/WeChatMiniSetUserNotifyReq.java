package com.liuchink.chinkutils.wechat.mini.updatablemessage.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liugang
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatMiniSetUserNotifyReq {
    @JSONField(name = "openid")
    private String openId; // 用户身份标识符

    @JSONField(name = "notify_type")
    private Integer notifyType; // 卡片id

    @JSONField(name = "notify_code")
    private String notifyCode; // 动态更新令牌

    @JSONField(name = "content_json")
    private String contentJson; // 卡片状态与状态相关字段

    @JSONField(name = "check_json")
    private String checkJson; // 非必填，微信支付订单号验证字段
}