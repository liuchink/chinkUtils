package com.liuchink.chinkutils.wechat.masssend.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

import java.util.List;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatKeywordAutoreplyRule {
    @JSONField(name = "rule_name")
    private String ruleName;

    @JSONField(name = "create_time")
    private Integer createTime;

    @JSONField(name = "reply_mode")
    private String replyMode; // reply_all, random_one

    @JSONField(name = "keyword_list_info")
    private List<WeChatKeywordInfo> keywordListInfo;

    @JSONField(name = "reply_list_info")
    private List<WeChatReplyInfo> replyListInfo;
}