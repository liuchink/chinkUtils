package com.liuchink.chinkutils.wechat.ai.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatCodeResult {
    @JSONField(name = "type_name")
    private String typeName; // 码的类型

    @JSONField(name = "data")
    private String data; // 码的信息

    @JSONField(name = "pos")
    private WeChatQrCodePos pos; // 码的坐标
}