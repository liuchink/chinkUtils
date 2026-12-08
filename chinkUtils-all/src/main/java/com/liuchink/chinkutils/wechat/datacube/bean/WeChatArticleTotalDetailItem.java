package com.liuchink.chinkutils.wechat.datacube.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

import java.util.List;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatArticleTotalDetailItem {
    @JSONField(name = "ref_date")
    private String refDate; // 文章发表日期

    @JSONField(name = "msgid")
    private String msgId; // 格式: msg_data_id_index

    @JSONField(name = "publish_type")
    private Integer publishType; // 0-已通知, 1-未开启通知

    @JSONField(name = "title")
    private String title; // 文章标题

    @JSONField(name = "content_url")
    private String contentUrl; // 文章链接

    @JSONField(name = "detail_list")
    private List<WeChatArticleTotalDetailDetail> detailList; // 每篇文章的详细数据
}