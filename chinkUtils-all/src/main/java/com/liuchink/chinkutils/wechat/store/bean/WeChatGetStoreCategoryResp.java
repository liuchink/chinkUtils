package com.liuchink.chinkutils.wechat.store.bean;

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
public class WeChatGetStoreCategoryResp extends WeChatCommonResp {

    @JSONField(name = "data")
    private WeChatStoreData data;

    @Data
    public static class WeChatStoreData {
        @JSONField(name = "all_category_info")
        private WeChatAllCategoryInfo allCategoryInfo;
    }
}