package com.liuchink.chinkutils.wechat.comment.bean;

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
public class WeChatCommentListResp extends WeChatCommonResp {

    @JSONField(name = "comment")
    private List<WeChatComment> comment;

    @JSONField(name = "total")
    private Integer total;
}