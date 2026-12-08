package com.liuchink.chinkutils.wechat.publish.bean;

import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

import java.util.List;

/**
 * @author liuchink
 * @since 2018/1/7 21:45
 */
@Data
public class WeChatPublishBatchGeContentResp {

    @JSONField(name = "news_item")
    private List<WeChatPublishBatchGeNewItemResp> listWeChatPublishBatchGeNewItemResp;
    @JSONField(name = "update_time")
    private String updateTime;
}
