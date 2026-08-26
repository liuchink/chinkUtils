package com.liuchink.chinkutils.wechat.masssend.bean;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;
import java.util.List;

/**
 * 关键词自动回复信息
 */
@Data
public class WeChatKeywordAutoreplyInfoResp {

    @JSONField(name = "list")
    private List<WeChatKeywordReplyRuleResp> list;
}