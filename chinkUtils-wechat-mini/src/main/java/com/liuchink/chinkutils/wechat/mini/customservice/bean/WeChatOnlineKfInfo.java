package com.liuchink.chinkutils.wechat.mini.customservice.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liugang
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatOnlineKfInfo {
    @JSONField(name = "kf_account")
    private String kfAccount; // 完整客服账号

    @JSONField(name = "status")
    private Integer status; // 0-不在线，1-web在线

    @JSONField(name = "kf_id")
    private Integer kfId; // 客服编号

    @JSONField(name = "accepted_case")
    private Integer acceptedCase; // 当前正在接待的会话数

    @JSONField(name = "kf_openid")
    private String kfOpenId; // 客服openid
}