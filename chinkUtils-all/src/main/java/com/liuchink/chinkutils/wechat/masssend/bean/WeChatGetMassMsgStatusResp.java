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
public class WeChatGetMassMsgStatusResp extends WeChatCommonResp {

    @JSONField(name = "msg_id")
    private String msgId;

    @JSONField(name = "msg_status")
    private String msgStatus; // SEND_SUCCESS, SENDING, SEND_FAIL, DELETE
}