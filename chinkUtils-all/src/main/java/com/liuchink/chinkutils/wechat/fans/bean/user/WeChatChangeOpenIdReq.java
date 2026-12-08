package com.liuchink.chinkutils.wechat.fans.bean.user;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

import java.util.List;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatChangeOpenIdReq {
    @JSONField(name = "from_appid")
    private String fromAppId; // 原账号的原始id，不是appid

    @JSONField(name = "openid_list")
    private List<String> openIdList; // 最多100个
}