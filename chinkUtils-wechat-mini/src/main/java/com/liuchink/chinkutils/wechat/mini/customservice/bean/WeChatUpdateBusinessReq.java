package com.liuchink.chinkutils.wechat.mini.customservice.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liugang
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatUpdateBusinessReq {
    @JSONField(name = "business_id")
    private String businessId; // 必填，创建商户时得到的商户id

    @JSONField(name = "nickname")
    private String nickname; // 非必填，商户昵称，为空则不更新

    @JSONField(name = "icon_media_id")
    private String iconMediaId; // 非必填，头像临时素材mediaid，为空则不更新
}