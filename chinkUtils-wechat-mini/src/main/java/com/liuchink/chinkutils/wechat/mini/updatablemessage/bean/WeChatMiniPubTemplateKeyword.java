package com.liuchink.chinkutils.wechat.mini.updatablemessage.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liugang
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatMiniPubTemplateKeyword {
    @JSONField(name = "kid")
    private Integer kid; // 关键词id，选用模板时需要

    @JSONField(name = "name")
    private String name; // 关键词内容

    @JSONField(name = "example")
    private String example; // 关键词内容对应的示例

    @JSONField(name = "rule")
    private String rule; // 参数类型
}