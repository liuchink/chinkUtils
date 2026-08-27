package com.liuchink.chinkutils.wechat.mini.qrcode.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liugang
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatLineColor {
    @JSONField(name = "r")
    private Integer r; // 红色值，十进制

    @JSONField(name = "g")
    private Integer g; // 绿色值，十进制

    @JSONField(name = "b")
    private Integer b; // 蓝色值，十进制
}