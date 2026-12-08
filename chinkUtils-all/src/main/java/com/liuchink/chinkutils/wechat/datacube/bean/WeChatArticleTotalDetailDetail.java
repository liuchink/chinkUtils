package com.liuchink.chinkutils.wechat.datacube.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

import java.util.List;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatArticleTotalDetailDetail {
    @JSONField(name = "stat_date")
    private String statDate; // 统计日期

    @JSONField(name = "read_user")
    private Integer readUser; // 阅读人数

    @JSONField(name = "read_user_source")
    private List<WeChatArticleTotalDetailReadSource> readUserSource; // 阅读数据（包含来源）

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

    @JSONField(name = "praise_money")
    private Integer praiseMoney; // 赞赏金额，单位分

    @JSONField(name = "read_subscribe_user")
    private Integer readSubscribeUser; // 阅读后关注人数

    @JSONField(name = "read_delivery_rate")
    private Double readDeliveryRate; // 阅读送达率

    @JSONField(name = "read_finish_rate")
    private Double readFinishRate; // 阅读完成率

    @JSONField(name = "read_avg_activetime")
    private Double readAvgActiveTime; // 平均阅读时长，单位分钟

    @JSONField(name = "read_jump_position")
    private List<WeChatArticleTotalDetailJumpPosition> readJumpPosition; // 用户跳出位置
}