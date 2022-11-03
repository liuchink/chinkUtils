package com.liuchink.chinkutils.mobile;

import java.util.regex.Pattern;

/**
 * 手机号码
 *
 * @author liugang
 * @since 2022/11/3 9:03
 */
public class MobilePhoneUtils {
	/**
	 * 校验号码是否为合法的手机号码
	 *
	 * @param phone
	 *            手机号码
	 * @return boolean
	 * @author liugang
	 * @since 2020/10/27 16:08 2019/11/1 10:06
	 */
	public static boolean isValidNumber(String phone) {
		String regex = "^((13[0-9])|(14[0-9])|(15[0-9])|(16[0-9])|(17[0-9])|(18[0-9])|(19[0-9]))\\d{8}$";
		return Pattern.compile(regex).matcher(phone).matches();
	}
}
