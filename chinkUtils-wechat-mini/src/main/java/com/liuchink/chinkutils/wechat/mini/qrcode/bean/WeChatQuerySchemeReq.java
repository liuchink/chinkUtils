package com.liuchink.chinkutils.wechat.mini.qrcode.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liugang
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatQuerySchemeReq {
    @JSONField(name = "scheme")
    private String scheme; // 非必填，小程序 scheme 码

    @JSONField(name = "query_type")
    private Integer queryType; // 非必填，0-查询scheme信息，1-查询剩余访问次数
}