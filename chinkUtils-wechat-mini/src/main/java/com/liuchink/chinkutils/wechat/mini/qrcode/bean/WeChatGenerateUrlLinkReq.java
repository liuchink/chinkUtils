package com.liuchink.chinkutils.wechat.mini.qrcode.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liugang
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatGenerateUrlLinkReq {
    @JSONField(name = "path")
    private String path; // 非必填，页面路径，不可携带query

    @JSONField(name = "query")
    private String query; // 非必填，页面query，最大1024字符

    @JSONField(name = "expire_type")
    private Integer expireType; // 非必填，0-失效时间，1-失效间隔天数，默认0

    @JSONField(name = "expire_time")
    private Long expireTime; // 非必填，失效时间，Unix时间戳

    @JSONField(name = "expire_interval")
    private Integer expireInterval; // 非必填，失效间隔天数，最长30天

    @JSONField(name = "cloud_base")
    private WeChatCloudBase cloudBase; // 非必填，云开发静态网站配置

    @JSONField(name = "env_version")
    private String envVersion; // 非必填，release/trial/develop，默认release
}