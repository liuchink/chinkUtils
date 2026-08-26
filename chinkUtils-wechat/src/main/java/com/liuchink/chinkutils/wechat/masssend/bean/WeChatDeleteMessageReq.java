package com.liuchink.chinkutils.wechat.masssend.bean;

import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2018/12/4 13:56
 */
@Data
public class WeChatDeleteMessageReq {
    @JSONField(name = "msg_id")
    private Integer msgId;
    @JSONField(name = "article_idx")
    private Integer articleIdx;
    @JSONField(name = "url")
    private String url;
}
