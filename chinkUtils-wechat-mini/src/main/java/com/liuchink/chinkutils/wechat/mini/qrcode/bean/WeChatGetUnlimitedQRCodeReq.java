package com.liuchink.chinkutils.wechat.mini.qrcode.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liugang
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatGetUnlimitedQRCodeReq {
    @JSONField(name = "scene")
    private String scene; // 最大32个可见字符，不能使用urlencode

    @JSONField(name = "page")
    private String page; // 非必填，默认主页

    @JSONField(name = "check_path")
    private Boolean checkPath; // 非必填，默认true

    @JSONField(name = "env_version")
    private String envVersion; // 非必填，release/trial/develop，默认release

    @JSONField(name = "width")
    private Integer width; // 非必填，默认430，最小280，最大1280

    @JSONField(name = "auto_color")
    private Boolean autoColor; // 非必填，默认false

    @JSONField(name = "line_color")
    private WeChatLineColor lineColor; // 非必填，默认{"r":0,"g":0,"b":0}

    @JSONField(name = "is_hyaline")
    private Boolean isHyaline; // 非必填，默认false
}