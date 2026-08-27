package com.liuchink.chinkutils.wechat.mini.qrcode.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liugang
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatJumpWxa {
    @JSONField(name = "path")
    private String path; // 非必填，页面路径，不可携带query

    @JSONField(name = "query")
    private String query; // 非必填，页面query，最大1024字符

    @JSONField(name = "env_version")
    private String envVersion; // 非必填，release/trial/develop，默认release
}