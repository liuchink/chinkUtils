package com.liuchink.chinkutils.wechat.datacube.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatArticleSummaryData {
    @JSONField(name = "ref_date")
    private String refDate;

    @JSONField(name = "msgid")
    private String msgId; // 格式: msg_data_id_index，如 12003_3

    @JSONField(name = "title")
    private String title;

    @JSONField(name = "int_page_read_user")
    private Integer intPageReadUser; // 图文页阅读人数

    @JSONField(name = "int_page_read_count")
    private Integer intPageReadCount; // 图文页阅读次数

    @JSONField(name = "ori_page_read_user")
    private Integer oriPageReadUser; // 原文页阅读人数

    @JSONField(name = "ori_page_read_count")
    private Integer oriPageReadCount; // 原文页阅读次数

    @JSONField(name = "share_user")
    private Integer shareUser; // 分享人数

    @JSONField(name = "share_count")
    private Integer shareCount; // 分享次数

    @JSONField(name = "add_to_fav_user")
    private Integer addToFavUser; // 收藏人数

    @JSONField(name = "add_to_fav_count")
    private Integer addToFavCount; // 收藏次数
}