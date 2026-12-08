package com.liuchink.chinkutils.wechat.freepublish.bean;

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
public class WeChatFreePublishSubmitResp extends WeChatCommonResp {

    @JSONField(name = "publish_id")
    private String publishId;

    @JSONField(name = "msg_data_id")
    private String msgDataId;
}