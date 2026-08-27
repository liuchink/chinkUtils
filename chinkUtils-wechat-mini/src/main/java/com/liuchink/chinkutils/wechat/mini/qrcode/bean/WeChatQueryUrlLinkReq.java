package com.liuchink.chinkutils.wechat.mini.qrcode.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liugang
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatQueryUrlLinkReq {
    @JSONField(name = "url_link")
    private String urlLink; // 非必填，小程序加密 url_link

    @JSONField(name = "query_type")
    private Integer queryType; // 非必填，0-查询url_link信息，1-查询剩余访问次数
}