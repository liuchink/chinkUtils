package com.liuchink.chinkutils.wechat.mini.customservice.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liugang
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatListBusinessReq {
    @JSONField(name = "offset")
    private Integer offset; // 必填，用于分页拉取，从0开始

    @JSONField(name = "count")
    private Integer count; // 必填，一次拉取的商户个数，最多为200
}