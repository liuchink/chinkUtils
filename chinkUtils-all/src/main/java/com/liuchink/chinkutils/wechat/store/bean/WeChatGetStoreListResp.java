package com.liuchink.chinkutils.wechat.store.bean;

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
public class WeChatGetStoreListResp extends WeChatCommonResp {

    @JSONField(name = "business_list")
    private List<WeChatStoreListItem> businessList; // 门店列表

    @JSONField(name = "total_count")
    private Integer totalCount; // 门店总数
}