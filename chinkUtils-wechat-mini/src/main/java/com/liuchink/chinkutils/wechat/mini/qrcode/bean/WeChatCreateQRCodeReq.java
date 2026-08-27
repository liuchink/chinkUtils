package com.liuchink.chinkutils.wechat.mini.qrcode.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liugang
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatCreateQRCodeReq {
    @JSONField(name = "path")
    private String path; // 扫码进入的小程序页面路径，最大长度128个字符

    @JSONField(name = "width")
    private Integer width; // 非必填，二维码宽度，默认430，最小280，最大1280
}