package com.liuchink.chinkutils.wechat.mini.work.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author liugang
 * @since 2026/8/27 8:33
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class WeChatGetKfWorkBoundResp extends WeChatCommonResp {

    @JSONField(name = "entityName")
    private String entityName; // 该小程序的主体名称，未绑定时不返回

    @JSONField(name = "corpid")
    private String corpId; // 企业ID，未绑定时不返回

    @JSONField(name = "bindTime")
    private Long bindTime; // 绑定时间戳（单位：秒），未绑定时不返回
}