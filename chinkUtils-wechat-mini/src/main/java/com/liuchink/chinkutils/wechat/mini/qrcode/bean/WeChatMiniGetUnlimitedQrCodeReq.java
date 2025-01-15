package com.liuchink.chinkutils.wechat.mini.qrcode.bean;

import java.util.Map;

import com.alibaba.fastjson2.annotation.JSONField;
import com.google.common.collect.Maps;

import lombok.Data;
import lombok.ToString;

/**
 * 小程序码
 *
 * @author liugang
 * @since 2018/11/28 10:33
 */
@Data
@ToString(callSuper = true)
public class WeChatMiniGetUnlimitedQrCodeReq {

    public WeChatMiniGetUnlimitedQrCodeReq() {
        this.lineColor = Maps.newHashMap();
    }

    @JSONField(name = "scene")
    private String scene;
    @JSONField(name = "page")
    private String page;
    @JSONField(name = "check_path")
    private Boolean checkPath = true;
    @JSONField(name = "env_version")
    private String envVersion = "release";
    @JSONField(name = "width")
    private Integer width = 430;
    @JSONField(name = "auto_color")
    private Boolean autoColor = false;
    @JSONField(name = "line_color")
    private Map<String, Integer> lineColor;
    @JSONField(name = "is_hyaline")
    private Boolean isHyaline = false;
}
