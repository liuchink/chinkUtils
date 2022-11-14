package com.liuchink.chinkutils.qr.code;

import cn.hutool.core.codec.Base64;
import org.junit.Test;

import java.io.ByteArrayOutputStream;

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

	@Test
	public void encodeLogoQrCode() {
		String filePath = "c:\\xyz.png";
		String logoPath = "c:\\logo.png";
		String text = "http://www.baidu.com";
		ChinkQrCodeUtils.encodeLogoQrCode(filePath, logoPath, text, 400, 400);
	}

	@Test
	public void test1() {
		String text = "http://www.baidu.com";
		ByteArrayOutputStream byteArrayOutputStream = ChinkQrCodeUtils
				.encodeQrCode(text);
		String encode = Base64.encode(byteArrayOutputStream.toByteArray());
		System.out.println(encode);
	}

	@Test
	public void test2() {
		String logoPath = "c:\\logo.png";
		String text = "http://www.baidu.com";
		ByteArrayOutputStream byteArrayOutputStream = ChinkQrCodeUtils
				.encodeLogoQrCode(logoPath, text, 400, 400);
		String encode = Base64.encode(byteArrayOutputStream.toByteArray());
		System.out.println(encode);
	}
}