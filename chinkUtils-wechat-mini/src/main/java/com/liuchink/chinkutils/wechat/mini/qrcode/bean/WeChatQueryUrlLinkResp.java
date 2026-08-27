package com.liuchink.chinkutils.wechat.mini.qrcode.bean;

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
public class WeChatQueryUrlLinkResp extends WeChatCommonResp {

    @JSONField(name = "url_link_info")
    private WeChatUrlLinkInfo urlLinkInfo; // url_link 配置

    @JSONField(name = "quota_info")
    private WeChatQuotaInfo quotaInfo; // quota 配置
}