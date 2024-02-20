package com.liuchink.chinkutils.wechat.fans.bean.user;

import com.alibaba.fastjson2.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResponse;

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
public class WeChatGetBlackListResponse extends WeChatCommonResponse {
    @JSONField(name = "total")
    private Integer total;
    @JSONField(name = "count")
    private Integer count;
    @JSONField(name = "data")
    private WeChatGetBlackListDataResponse weChatGetBlackListDataResponse;
    @JSONField(name = "next_openid")
    private String nextOpenid;
}
