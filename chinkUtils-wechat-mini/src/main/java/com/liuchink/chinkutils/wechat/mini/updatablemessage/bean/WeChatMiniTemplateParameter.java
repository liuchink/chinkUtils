package com.liuchink.chinkutils.wechat.mini.updatablemessage.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liugang
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatMiniTemplateParameter {
    @JSONField(name = "name")
    private String name; // 要修改的参数名

    @JSONField(name = "value")
    private String value; // 修改后的参数值
}