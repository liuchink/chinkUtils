package com.liuchink.chinkutils.wechat.store.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatCreateMapPoiData {
    @JSONField(name = "base_id")
    private Long baseId; // 审核单id

    @JSONField(name = "rich_id")
    private Long richId; // -
}