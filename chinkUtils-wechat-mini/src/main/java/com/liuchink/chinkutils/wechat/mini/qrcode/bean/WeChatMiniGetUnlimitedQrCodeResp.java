package com.liuchink.chinkutils.wechat.mini.qrcode.bean;

import java.io.File;

import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author liugang
 * @since 2018/11/28 10:37
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatMiniGetUnlimitedQrCodeResp extends WeChatCommonResp {
    private byte[] qrStr;
    private String qrStrBase64;
    private File file;
}
