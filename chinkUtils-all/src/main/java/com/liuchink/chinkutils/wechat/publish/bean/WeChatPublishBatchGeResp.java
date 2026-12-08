package com.liuchink.chinkutils.wechat.publish.bean;

import com.alibaba.fastjson2.annotation.JSONField;

import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;

/**
 * @author liuchink
 * @since 2018/1/7 21:45
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatPublishBatchGeResp extends WeChatCommonResp {

    @JSONField(name = "total_count")
    private String totalCount;
    @JSONField(name = "item_count")
    private String itemCount;
    @JSONField(name = "item")
    private List<WeChatPublishBatchGeItemResp> listWeChatPublishBatchGeItemResp;
}
