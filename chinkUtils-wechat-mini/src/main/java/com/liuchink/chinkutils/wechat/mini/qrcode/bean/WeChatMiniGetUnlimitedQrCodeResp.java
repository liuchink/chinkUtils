package com.liuchink.chinkutils.wechat.mini.qrcode.bean;

import java.io.File;

import lombok.Data;
import lombok.ToString;

/**
 * @author liugang
 * @since 2018/11/28 10:37
 */
@Data
@ToString(callSuper = true)
public class WeChatMiniGetUnlimitedQrCodeResp {
	private static final long serialVersionUID = 6168931151295090214L;
	private byte[] qrStr;
	private String qrStrBase64;
	private File file;
}
