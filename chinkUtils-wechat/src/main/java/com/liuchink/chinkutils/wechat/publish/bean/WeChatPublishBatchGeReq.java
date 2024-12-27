package com.liuchink.chinkutils.wechat.publish.bean;

import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2018/1/7 21:45
 */
@Data
public class WeChatPublishBatchGeReq {

    @JSONField(name = "access_token")
    private String accessToken;
    @JSONField(name = "offset")
    private Integer offset;
    @JSONField(name = "count")
    private Integer count;
    @JSONField(name = "no_content")
    private Integer noContent;
}
