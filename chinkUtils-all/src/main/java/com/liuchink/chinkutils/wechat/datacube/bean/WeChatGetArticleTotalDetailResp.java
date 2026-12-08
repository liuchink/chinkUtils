package com.liuchink.chinkutils.wechat.datacube.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class WeChatGetArticleTotalDetailResp extends WeChatCommonResp {

    @JSONField(name = "list")
    private List<WeChatArticleTotalDetailItem> list;

    @JSONField(name = "is_delay")
    private Boolean isDelay; // false表示数据最新
}