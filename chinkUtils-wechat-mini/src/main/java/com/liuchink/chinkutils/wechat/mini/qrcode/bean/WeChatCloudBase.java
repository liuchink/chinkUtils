package com.liuchink.chinkutils.wechat.mini.qrcode.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liugang
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatCloudBase {
    @JSONField(name = "env")
    private String env; // 必填，云开发环境

    @JSONField(name = "domain")
    private String domain; // 非必填，静态网站自定义域名

    @JSONField(name = "path")
    private String path; // 非必填，云开发静态网站 H5 页面路径

    @JSONField(name = "query")
    private String query; // 非必填，H5 页面 query 参数

    @JSONField(name = "resource_appid")
    private String resourceAppid; // 非必填，第三方批量代云开发时必填
}