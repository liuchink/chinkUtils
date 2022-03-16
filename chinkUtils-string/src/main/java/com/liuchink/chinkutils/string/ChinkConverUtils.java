package com.liuchink.chinkutils.string;

import javax.xml.bind.DatatypeConverter;

import lombok.extern.slf4j.Slf4j;

/**
 * @author liugang
 * @since 2022/3/16 13:32
 */
@Slf4j
public class ChinkConverUtils {
	private ChinkConverUtils() {

	}

	/**
	 * 
	 * 16进制字节数据转整形
	 * 
	 * @param bytes
	 *            bytes
	 * 
	 * @return int
	 * @author liugang
	 * @since 2022/3/16 13:39
	 */
	public static int printHexBinary(byte[] bytes) {
		return Integer.parseInt(DatatypeConverter.printHexBinary(bytes), 16);
	}

	/**
	 * 字节数组转16进制字符串
	 *
	 * @param src
	 *            src
	 * @return java.lang.String
	 * @author liugang
	 * @since 2022/2/28 15:16
	 */
	public static String bytes2Str(byte[] src) {
		StringBuilder stringBuilder = new StringBuilder();
		if (src == null || src.length <= 0) {
			return "";
		}
		for (byte b : src) {
			int v = b & 0xFF;
			String hv = Integer.toHexString(v);
			if (hv.length() < 2) {
				stringBuilder.append(0);
			}
			stringBuilder.append(hv);
		}
		return stringBuilder.toString();
	}

	/**
	 * 16进制字符串转字节数组
	 *
	 * @param src
	 *            src
	 * @return byte[]
	 * @author liugang
	 * @since 2022/3/16 13:20
	 */
	public static byte[] hexString2Bytes(String src) {
		int l = src.length() / 2;
		byte[] ret = new byte[l];
		for (int i = 0; i < l; i++) {
			ret[i] = Integer.valueOf(src.substring(i * 2, i * 2 + 2), 16)
					.byteValue();
		}
		return ret;
	}

	/**
	 * 字符串转16进制字符串
	 *
	 * @param strPart
	 *            strPart
	 * @return java.lang.String
	 * @author liugang
	 * @since 2022/3/16 13:21
	 */
	public static String string2HexString(String strPart) {
		StringBuilder hexString = new StringBuilder();
		for (int i = 0; i < strPart.length(); i++) {
			int ch = strPart.charAt(i);
			String strHex = Integer.toHexString(ch);
			hexString.append(strHex);
		}
		return hexString.toString();
	}

	/**
	 * 16进制字符串转字符串
	 *
	 * @param src
	 *            src
	 * @return java.lang.String
	 * @author liugang
	 * @since 2022/3/16 13:23
	 */
	public static String hexString2String(String src) {
		StringBuilder temp = new StringBuilder();
		for (int i = 0; i < src.length() / 2; i++) {
			temp.append((char) Integer
					.valueOf(src.substring(i * 2, i * 2 + 2), 16).byteValue());
		}
		return temp.toString();
	}

	/**
	 * 字符转成字节数据
	 *
	 * @param src
	 *            src
	 * @return java.lang.Byte
	 * @author liugang
	 * @since 2022/3/16 13:25
	 */
	public static Byte char2Byte(Character src) {
		return Integer.valueOf((int) src).byteValue();
	}

	/**
	 *
	 * 10进制数字转成16进制
	 *
	 * @param a
	 *            a
	 * @param len
	 *            len
	 * @return java.lang.String
	 * @author liugang
	 * @since 2022/3/16 13:26
	 */
	public static String intToHexString(int a, int len) {
		len <<= 1;
		StringBuilder hexString = new StringBuilder(Integer.toHexString(a));
		int b = len - hexString.length();
		if (b > 0) {
			for (int i = 0; i < b; i++) {
				hexString.insert(0, "0");
			}
		}
		return hexString.toString();
	}
}
