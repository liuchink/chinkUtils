package com.liuchink.chinkutils.wechat.masssend.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatDeleteMassMsgReq {
    @JSONField(name = "msg_id")
    private Long msgId; // 非必填，发送出去的消息ID

    @JSONField(name = "article_idx")
    private Integer articleIdx; // 必填，要删除的内容在消息中的位置，从1开始，不填或0删除全部

    @JSONField(name = "url")
    private String url; // 非必填，要删除的内容url，当msg_id未指定时生效
}