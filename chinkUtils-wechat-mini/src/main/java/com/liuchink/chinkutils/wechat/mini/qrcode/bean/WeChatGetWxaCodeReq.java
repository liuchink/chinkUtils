package com.liuchink.chinkutils.wechat.mini.qrcode.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liugang
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatGetWxaCodeReq {
    @JSONField(name = "path")
    private String path; // 扫码进入的小程序页面路径，最大长度1024字符

    @JSONField(name = "width")
    private Integer width; // 非必填，二维码宽度，默认430，最小280，最大1280

    @JSONField(name = "auto_color")
    private Boolean autoColor; // 非必填，默认false

    @JSONField(name = "line_color")
    private WeChatLineColor lineColor; // 非必填，默认{"r":0,"g":0,"b":0}

    @JSONField(name = "is_hyaline")
    private Boolean isHyaline; // 非必填，默认false

    @JSONField(name = "env_version")
    private String envVersion; // 非必填，release/trial/develop，默认release
}