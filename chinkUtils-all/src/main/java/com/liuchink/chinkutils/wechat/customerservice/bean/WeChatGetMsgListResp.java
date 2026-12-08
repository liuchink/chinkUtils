package com.liuchink.chinkutils.wechat.customerservice.bean;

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
public class WeChatGetMsgListResp extends WeChatCommonResp {

    @JSONField(name = "recordlist")
    private List<WeChatMsgRecord> recordList;

    @JSONField(name = "number")
    private Integer number; // 消息数量

    @JSONField(name = "msgid")
    private Long msgId; // 消息id
}