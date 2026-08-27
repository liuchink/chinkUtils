package com.liuchink.chinkutils.wechat.mini.qrcode.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liugang
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatGetUnlimitedQRCodeResp {
    // 成功时返回图片二进制内容
    private byte[] buffer;

    // 失败时返回错误信息
    @JSONField(name = "errcode")
    private Integer errcode;

    @JSONField(name = "errmsg")
    private String errmsg;

    /**
     * 判断是否调用成功
     *
     * @return true-成功，false-失败
     */
    public boolean isSuccess() {
        return errcode == null || errcode == 0;
    }
}