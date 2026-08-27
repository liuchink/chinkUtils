package com.liuchink.chinkutils.wechat.mini.updatablemessage.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liugang
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatMiniGetPubTemplateTitlesReq {
    @JSONField(name = "ids")
    private String ids; // 类目id，多个用英文逗号隔开

    @JSONField(name = "start")
    private Integer start; // 分页起始位置，从0开始

    @JSONField(name = "limit")
    private Integer limit; // 拉取条数，最大30
}