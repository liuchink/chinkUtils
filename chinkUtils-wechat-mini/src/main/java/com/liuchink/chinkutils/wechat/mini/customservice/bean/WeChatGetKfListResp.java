package com.liuchink.chinkutils.wechat.mini.customservice.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;

/**
 * @author liugang
 * @since 2026/8/27 8:33
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class WeChatGetKfListResp extends WeChatCommonResp {

    @JSONField(name = "kf_list")
    private List<WeChatKfInfo> kfList; // 客服列表
}