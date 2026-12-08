package com.liuchink.chinkutils.wechat.comment.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatComment {
    @JSONField(name = "user_comment_id")
    private Integer userCommentId;

    @JSONField(name = "create_time")
    private Integer createTime;

    @JSONField(name = "content")
    private String content;

    @JSONField(name = "comment_type")
    private Integer commentType; // 0=非精选，1=精选

    @JSONField(name = "openid")
    private String openid; // 非微信身份评论可能不返回

    @JSONField(name = "reply")
    private WeChatCommentReply reply;
}