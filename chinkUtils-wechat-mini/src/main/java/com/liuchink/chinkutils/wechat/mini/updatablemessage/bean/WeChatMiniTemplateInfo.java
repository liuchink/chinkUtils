package com.liuchink.chinkutils.wechat.mini.updatablemessage.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

import java.util.List;

/**
 * @author liugang
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatMiniTemplateInfo {
    @JSONField(name = "parameter_list")
    private List<WeChatMiniTemplateParameter> parameterList; // 模板中需要修改的参数
}