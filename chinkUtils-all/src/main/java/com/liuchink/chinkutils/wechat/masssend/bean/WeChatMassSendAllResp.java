package com.liuchink.chinkutils.wechat.masssend.bean;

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
public class WeChatMassSendAllResp extends WeChatCommonResp {

    @JSONField(name = "type")
    private String type; // 媒体文件类型

    @JSONField(name = "msg_id")
    private Long msgId; // 消息发送任务的ID

    @JSONField(name = "msg_data_id")
    private Long msgDataId; // 消息的数据ID，仅在群发图文时出现
}