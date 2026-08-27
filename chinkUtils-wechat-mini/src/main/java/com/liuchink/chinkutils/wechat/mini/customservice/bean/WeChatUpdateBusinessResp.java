package com.liuchink.chinkutils.wechat.mini.customservice.bean;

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
public class WeChatUpdateBusinessResp extends WeChatCommonResp {
    // 无额外字段，直接使用父类的 errcode 和 errmsg
}