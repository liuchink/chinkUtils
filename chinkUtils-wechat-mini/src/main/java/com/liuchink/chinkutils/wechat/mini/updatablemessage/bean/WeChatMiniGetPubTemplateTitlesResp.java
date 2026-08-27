package com.liuchink.chinkutils.wechat.mini.updatablemessage.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;

/**
 * @author liugang
 * @since 2026/8/27 8:33
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class WeChatMiniGetPubTemplateTitlesResp extends WeChatCommonResp {

    @JSONField(name = "count")
    private Integer count; // 模板标题列表总数

    @JSONField(name = "data")
    private List<WeChatMiniPubTemplateTitle> data; // 模板标题列表
}