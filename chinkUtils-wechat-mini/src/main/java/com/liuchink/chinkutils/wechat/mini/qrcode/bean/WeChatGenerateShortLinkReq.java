package com.liuchink.chinkutils.wechat.mini.qrcode.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liugang
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatGenerateShortLinkReq {
    @JSONField(name = "page_url")
    private String pageUrl; // 必填，小程序页面路径，可携带query，最大1024字符

    @JSONField(name = "page_title")
    private String pageTitle; // 非必填，短链标题，不能包含违法信息

    @JSONField(name = "is_permanent")
    private Boolean isPermanent; // 非必填，默认false，短期有效
}