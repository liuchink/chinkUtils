package com.liuchink.chinkutils.wechat.datacube.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

import java.util.List;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatArticleTotalItem {
    @JSONField(name = "ref_date")
    private String refDate;

    @JSONField(name = "msgid")
    private String msgId;

    @JSONField(name = "title")
    private String title;

    @JSONField(name = "details")
    private List<WeChatArticleTotalDetail> details;
}