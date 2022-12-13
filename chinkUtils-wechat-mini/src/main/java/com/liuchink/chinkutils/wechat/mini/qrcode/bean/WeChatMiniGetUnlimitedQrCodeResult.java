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
public class WeChatMiniGetUnlimitedQrCodeResult {
	private byte[] qrStr;
	private String qrStrBase64;
	private File file;
}
