package com.liuchink.chinkutils.wechat.comment.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatCommentListReq {
    @JSONField(name = "msg_data_id")
    private Integer msgDataId;
    @JSONField(name = "index")
    private Integer index; // 非必填
    @JSONField(name = "begin")
    private Integer begin;
    @JSONField(name = "count")
    private Integer count;
    @JSONField(name = "type")
    private Integer type; // 0,1,2
}