package com.liuchink.chinkutils.qr.code;

import org.junit.Test;

import static org.junit.Assert.*;

/**
 * @author liugang
 * @since 2022/11/10 15:38
 */
public class ChinkQrCodeUtilsTest {

	@Test
	public void encodeQrCode() {
		String filePath = "c:\\xyz.exe";
		String text = "http://www.baidu.com";
		ChinkQrCodeUtils.encodeQrCode(filePath, text);
	}

}