package com.liuchink.chinkutils.wechat.datacube.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatInterfaceSummaryHourData {
    @JSONField(name = "ref_date")
    private String refDate;

    @JSONField(name = "ref_hour")
    private Integer refHour; // 数据的小时

    @JSONField(name = "callback_count")
    private Integer callbackCount; // 被动回复用户消息的次数

    @JSONField(name = "fail_count")
    private Integer failCount; // 上述动作的失败次数

    @JSONField(name = "total_time_cost")
    private Integer totalTimeCost; // 总耗时，除以callback_count即为平均耗时

    @JSONField(name = "max_time_cost")
    private Integer maxTimeCost; // 最大耗时
}