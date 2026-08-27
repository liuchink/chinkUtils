package com.liuchink.chinkutils.wechat.mini.qrcode.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liugang
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatUrlLinkInfo {
    @JSONField(name = "appid")
    private String appId; // 小程序 appid

    @JSONField(name = "path")
    private String path; // 小程序页面路径

    @JSONField(name = "query")
    private String query; // 小程序页面 query

    @JSONField(name = "create_time")
    private Long createTime; // 创建时间，Unix 时间戳

    @JSONField(name = "expire_time")
    private Long expireTime; // 到期失效时间，Unix 时间戳，0 表示永久生效

    @JSONField(name = "env_version")
    private String envVersion; // release/trial/develop

    @JSONField(name = "cloud_base")
    private WeChatCloudBaseInfo cloudBase; // 云开发静态网站配置
}