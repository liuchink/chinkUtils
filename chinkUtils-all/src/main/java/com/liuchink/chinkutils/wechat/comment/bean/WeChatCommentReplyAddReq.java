package com.liuchink.chinkutils.wechat.comment.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatCommentReplyAddReq {
    @JSONField(name = "msg_data_id")
    private Integer msgDataId;

    @JSONField(name = "index")
    private Integer index; // 非必填，多图文时指定第几篇，从0开始

    @JSONField(name = "user_comment_id")
    private Integer userCommentId;

    @JSONField(name = "content")
    private String content;
}