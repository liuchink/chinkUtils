package com.liuchink.chinkutils.string;

import org.apache.commons.lang3.StringUtils;

import lombok.extern.slf4j.Slf4j;

/**
 * 字符串工具类
 *
 * @author liuchink
 * @since 2018/1/4 11:37
 */
@Slf4j
public class ChinkStringUtils {

	private ChinkStringUtils() {

	}

	/**
	 * 提供默认值
	 *
	 * @param str
	 *            str
	 * @param defaultStr
	 *            defaultStr
	 * @return java.lang.String
	 * @author liuchink
	 * @since 2017/12/27 15:22
	 */
	public static String blankToDefault(String str, String defaultStr) {
		return StringUtils.isBlank(str) ? defaultStr : str;
	}

	/**
	 * 提供默认值
	 *
	 * @param number
	 *            number
	 * @param defaultNumber
	 *            defaultNumber
	 * @return java.lang.Integer
	 * @author liuchink
	 * @since 2017/12/27 15:22
	 */
	public static Integer blankToDefault(Integer number,
			Integer defaultNumber) {
		return number == null ? defaultNumber : number;
	}

	/**
	 * 提供默认值
	 *
	 * @param defaultNumber
	 *            defaultNumber
	 * @param number
	 *            number
	 * @return java.lang.Integer
	 * @author liuchink
	 * @since 2019/10/15 20:32
	 */
	public static Integer blankToDefaultWithZero(Integer number,
			Integer defaultNumber) {
		if (number == null || number == 0) {
			return defaultNumber;
		} else {
			return number;
		}
	}

	/**
	 * 提供默认值
	 *
	 * @param number
	 *            number
	 * @param defaultNumber
	 *            defaultNumber
	 * @return java.lang.Long
	 * @author liuchink
	 * @since 2017/12/27 15:22
	 */
	public static Long blankToDefault(Long number, Long defaultNumber) {
		return number == null ? defaultNumber : number;
	}

	/**
	 * 提供默认值
	 *
	 * @param defaultNumber
	 *            defaultNumber
	 * @param number
	 *            number
	 * @return java.lang.Integer
	 * @author liuchink
	 * @since 2019/10/15 20:32
	 */
	public static Long blankToDefaultWithZero(Long number, Long defaultNumber) {
		if (number == null || number == 0) {
			return defaultNumber;
		} else {
			return number;
		}
	}

	/**
	 * 提供默认值
	 *
	 * @param number
	 *            number
	 * @param defaultNumber
	 *            defaultNumber
	 * @return java.lang.Double
	 * @author liuchink
	 * @since 2017/12/27 15:22
	 */
	public static Double blankToDefault(Double number, Double defaultNumber) {
		return number == null ? defaultNumber : number;
	}

	/**
	 * 提供默认值
	 *
	 * @param defaultNumber
	 *            defaultNumber
	 * @param number
	 *            number
	 * @return java.lang.Integer
	 * @author liuchink
	 * @since 2019/10/15 20:32
	 */
	public static Double blankToDefaultWithZero(Double number,
			Double defaultNumber) {
		if (number == null || number == 0) {
			return defaultNumber;
		} else {
			return number;
		}
	}

	/**
	 * 提供默认值
	 *
	 * @param number
	 *            number
	 * @param defaultNumber
	 *            defaultNumber
	 * @return java.lang.Double
	 * @author liuchink
	 * @since 2017/12/27 15:22
	 */
	public static Float blankToDefault(Float number, Float defaultNumber) {
		return number == null ? defaultNumber : number;
	}

	/**
	 * 提供默认值
	 *
	 * @param defaultNumber
	 *            defaultNumber
	 * @param number
	 *            number
	 * @return java.lang.Integer
	 * @author liuchink
	 * @since 2019/10/15 20:32
	 */
	public static Float blankToDefaultWithZero(Float number,
			Float defaultNumber) {
		if (number == null || number == 0) {
			return defaultNumber;
		} else {
			return number;
		}
	}

	/**
	 * 提供默认值
	 *
	 * @param character
	 *            character
	 * @param defaultCharacter
	 *            defaultCharacter
	 * @return java.lang.Double
	 * @author liuchink
	 * @since 2017/12/27 15:22
	 */
	public static Character blankToDefault(Character character,
			Character defaultCharacter) {
		if (character == null || character.equals(' ')) {
			return defaultCharacter;
		}
		return character;
	}
}
