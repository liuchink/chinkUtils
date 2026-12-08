package com.liuchink.chinkutils.wechat.fans.bean.user;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatUpdateRemarkReq {
    @JSONField(name = "openid")
    private String openId;

    @JSONField(name = "remark")
    private String remark; // 长度必须小于30字节
}