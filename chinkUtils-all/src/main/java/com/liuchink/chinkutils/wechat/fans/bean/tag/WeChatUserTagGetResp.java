package com.liuchink.chinkutils.wechat.fans.bean.tag;

import com.alibaba.fastjson2.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class WeChatUserTagGetResp extends WeChatCommonResp {

    @JSONField(name = "count")
    private Integer count;

    @JSONField(name = "data")
    private WeChatUserTagGetData data;

    @JSONField(name = "next_openid")
    private String nextOpenId;
}