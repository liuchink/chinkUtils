package com.liuchink.chinkutils.wechat.fans.bean.tag;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatUserTagGetReq {
    @JSONField(name = "tagid")
    private Integer tagId; // 非必填，标签ID

    @JSONField(name = "next_openid")
    private String nextOpenId; // 非必填，第一个拉取的OPENID，不填默认从头开始拉取
}