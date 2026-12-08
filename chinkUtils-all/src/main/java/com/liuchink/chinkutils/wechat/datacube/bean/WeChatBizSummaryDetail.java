package com.liuchink.chinkutils.wechat.datacube.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

import java.util.List;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatBizSummaryDetail {
    @JSONField(name = "read_user")
    private Integer readUser; // 阅读人数（全部来源）

    @JSONField(name = "read_user_source")
    private List<WeChatBizSummaryReadSource> readUserSource; // 阅读数据（包含来源）

    @JSONField(name = "share_user")
    private Integer shareUser; // 分享人数

    @JSONField(name = "zaikan_user")
    private Integer zaikanUser; // 爱心赞人数

    @JSONField(name = "like_user")
    private Integer likeUser; // 拇指赞人数

    @JSONField(name = "comment_count")
    private Integer commentCount; // 留言条数

    @JSONField(name = "collection_user")
    private Integer collectionUser; // 微信收藏人数

    @JSONField(name = "redirect_ori_page_user")
    private Integer redirectOriPageUser; // 跳转原文人数

    @JSONField(name = "send_page_count")
    private Integer sendPageCount; // 发布篇数
}