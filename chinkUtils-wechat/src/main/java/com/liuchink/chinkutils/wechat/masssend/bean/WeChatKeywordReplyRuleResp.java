package com.liuchink.chinkutils.wechat.masssend.bean;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;
import java.util.List;

/**
 * 关键词自动回复规则
 */
@Data
public class WeChatKeywordReplyRuleResp {

    @JSONField(name = "rule_name")
    private String ruleName;

    @JSONField(name = "create_time")
    private Long createTime;

    @JSONField(name = "reply_mode")
    private String replyMode;

    @JSONField(name = "keyword_list_info")
    private List<WeChatKeywordInfoResp> keywordListInfo;

    @JSONField(name = "reply_list_info")
    private List<WeChatReplyInfoResp> replyListInfo;
}