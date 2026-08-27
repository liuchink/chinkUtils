package com.liuchink.chinkutils.wechat.mini.updatablemessage.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

import java.util.List;

/**
 * @author liugang
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatMiniKeywordEnumValue {
    @JSONField(name = "keywordCode")
    private String keywordCode; // 枚举参数的key

    @JSONField(name = "enumValueList")
    private List<String> enumValueList; // 枚举参数值范围列表
}