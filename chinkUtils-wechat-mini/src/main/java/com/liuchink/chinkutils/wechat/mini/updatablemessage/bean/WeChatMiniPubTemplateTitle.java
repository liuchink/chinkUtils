package com.liuchink.chinkutils.wechat.mini.updatablemessage.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liugang
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatMiniPubTemplateTitle {
    @JSONField(name = "tid")
    private Integer tid; // 模板标题id

    @JSONField(name = "title")
    private String title; // 模板标题

    @JSONField(name = "type")
    private Integer type; // 模板类型：2-一次性订阅，3-长期订阅

    @JSONField(name = "categoryId")
    private Integer categoryId; // 模板所属类目id
}