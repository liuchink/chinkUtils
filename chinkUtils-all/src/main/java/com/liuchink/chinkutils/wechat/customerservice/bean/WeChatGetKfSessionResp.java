package com.liuchink.chinkutils.wechat.customerservice.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class WeChatGetKfSessionResp extends WeChatCommonResp {

    @JSONField(name = "createtime")
    private Integer createTime; // 会话创建时间，unix时间戳

    @JSONField(name = "kf_account")
    private String kfAccount; // 正在接待的客服账号

    @JSONField(name = "openid")
    private String openId;
}