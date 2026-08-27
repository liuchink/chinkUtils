package com.liuchink.chinkutils.wechat.mini.customservice.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author liugang
 * @since 2026/8/27 8:33
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class WeChatGetBusinessResp extends WeChatCommonResp {

    @JSONField(name = "business_info")
    private WeChatBusinessInfo businessInfo; // 商户信息
}