package com.liuchink.chinkutils.wechat.security;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

import lombok.extern.slf4j.Slf4j;

/**
 * 微信回调地址token验证
 *
 * @author liuchink
 * @since 2020/12/28 9:43 2018/1/4 14:58
 */
@Slf4j
public class ChinkWeChatCallBackTokenUtils {

	private ChinkWeChatCallBackTokenUtils() {
	}

	/**
	 * 微信回调信息地址验证token的signature加密
	 *
	 * @param token
	 *            token
	 * @param timestamp
	 *            时间戳
	 * @param nonce
	 *            随机字符串
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @return java.lang.String
	 * @author liuchink
	 * @since 2020/12/28 9:43
	 */

	public static String getWeChatTokenSign(String token, String timestamp,
			String nonce) throws NoSuchAlgorithmException {
		String[] arr = new String[] { token, timestamp, nonce };
		// 将token、timestamp、nonce三个参数进行字典序排序，按字符串升序
		Arrays.sort(arr);
		StringBuilder content = new StringBuilder();
		for (String anArr : arr) {
			content.append(anArr);
		}
		MessageDigest md;
		String tmpStr;
		// MessageDigest java.login.MessageDigest
		// SHA-1： md5加密算法的一种
		md = MessageDigest.getInstance("SHA-1");
		// 将三个参数字符串拼接成一个字符串进行sha1加密
		byte[] digest;
		digest = md.digest(content.toString().getBytes(StandardCharsets.UTF_8));
		tmpStr = byteToStr(digest);
		return tmpStr;
	}

	private static String byteToHexStr(byte mByte) {
		char[] digit = { '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a',
				'b', 'c', 'd', 'e', 'f' };
		char[] tempArr = new char[2];
		tempArr[0] = digit[(mByte >>> 4) & 0X0F];
		tempArr[1] = digit[mByte & 0X0F];
		return new String(tempArr);
	}

	private static String byteToStr(byte[] byteArray) {
		StringBuilder strDigest = new StringBuilder();
		for (byte aByteArray : byteArray) {
			strDigest.append(byteToHexStr(aByteArray));
		}
		return strDigest.toString();
	}
}
