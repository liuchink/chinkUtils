package com.liuchink.chinkutils.wechat.freepublish.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatFreePublishBatchGetReq {
    @JSONField(name = "offset")
    private Integer offset;

    @JSONField(name = "count")
    private Integer count; // 1~20

    @JSONField(name = "no_content")
    private Integer noContent; // 非必填，0正常返回，1不返回content字段
}