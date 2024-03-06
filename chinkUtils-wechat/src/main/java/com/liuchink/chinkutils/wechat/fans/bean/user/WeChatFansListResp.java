package com.liuchink.chinkutils.wechat.fans.bean.user;

import com.alibaba.fastjson2.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author 刘钢
 * @since 2022/12/6 13:20
 */
@Data
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class WeChatFansListResp extends WeChatCommonResp {
    @JSONField(name = "total")
    private Integer total;
    @JSONField(name = "count")
    private Integer count;
    @JSONField(name = "data")
    private WeChatFansListDataResp weChatFansListDataResp;
    @JSONField(name = "next_openid")
    private String nextOpenid;
}
