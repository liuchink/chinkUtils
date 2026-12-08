package com.liuchink.chinkutils.wechatmini.updatablemessage.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class WeChatMiniGetPubTemplateKeywordsResp extends WeChatCommonResp {

    @JSONField(name = "data")
    private List<WeChatMiniPubTemplateKeyword> data; // 关键词列表
}