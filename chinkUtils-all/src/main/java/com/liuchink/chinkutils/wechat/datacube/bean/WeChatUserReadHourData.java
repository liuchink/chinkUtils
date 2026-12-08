package com.liuchink.chinkutils.wechat.datacube.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatUserReadHourData {
    @JSONField(name = "ref_date")
    private String refDate;

    @JSONField(name = "ref_hour")
    private Integer refHour;

    @JSONField(name = "user_source")
    private Integer userSource; // 99999999-全部,0-会话,1-好友,2-朋友圈,4-历史消息页,5-其他,6-看一看,7-搜一搜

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