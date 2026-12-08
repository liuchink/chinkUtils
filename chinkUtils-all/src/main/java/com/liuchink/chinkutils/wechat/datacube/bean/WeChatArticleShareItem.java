package com.liuchink.chinkutils.wechat.datacube.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatArticleShareItem {
    @JSONField(name = "ref_date")
    private String refDate;

    @JSONField(name = "msgid")
    private String msgId; // 格式: msg_data_id_index

    @JSONField(name = "detail")
    private WeChatArticleShareDetail detail;
}