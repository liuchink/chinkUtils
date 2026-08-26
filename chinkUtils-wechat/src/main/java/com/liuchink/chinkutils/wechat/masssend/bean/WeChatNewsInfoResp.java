package com.liuchink.chinkutils.wechat.masssend.bean;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;
import java.util.List;

/**
 * 图文消息信息
 */
@Data
public class WeChatNewsInfoResp {

    @JSONField(name = "list")
    private List<WeChatNewsArticleResp> list;
}