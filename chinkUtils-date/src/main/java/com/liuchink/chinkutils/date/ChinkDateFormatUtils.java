package com.liuchink.chinkutils.date;

import java.util.Date;

import org.apache.commons.lang3.time.StopWatch;
import org.joda.time.DateTime;
import org.joda.time.Seconds;
import org.joda.time.format.DateTimeFormat;
import org.joda.time.format.DateTimeFormatter;

import lombok.extern.slf4j.Slf4j;

/**
 * 日期格式化工具类
 *
 * @author liugang
 * @since 2020/12/11 9:56
 */
@Slf4j
public class ChinkDateFormatUtils {

	public static final String DATEFORMAT_YYYY = "yyyy";
	public static final String DATEFORMAT_YYYY_MM = "yyyy-MM";
	public static final String DATEFORMAT_YYYYIMM = "yyyy/MM";
	public static final String DATEFORMAT_YYYYMM = "yyyyMM";
	public static final String DATEFORMAT_YYYY_MM_DD = "yyyy-MM-dd";
	public static final String DATEFORMAT_YYYYIMMIDD = "yyyy/MM/dd";
	public static final String DATEFORMAT_YYYYMMDD = "yyyyMMdd";
	public static final String DATEFORMAT_YYYY_MM_DD_HH_MM_SS = "yyyy-MM-dd HH:mm:ss";
	public static final String DATEFORMAT_YYYYIMMIDD_HH_MM_SS = "yyyy/MM/dd HH:mm:ss";
	public static final String DATEFORMAT_YYYYMMDDHHMMSS = "yyyyMMddHHmmss";
	public static final String DATEFORMAT_YYYY_MM_DD_HH_MM_SS_SSS = "yyyy-MM-dd HH:mm:ss SSS";
	public static final String DATEFORMAT_YYYYIMMIDD_HH_MM_SS_SSS = "yyyy/MM/dd HH:mm:ss SSS";
	public static final String DATEFORMAT_YYYYMMDDHHMMSSSSS = "yyyyMMddHHmmssSSS";
	public static final String DATEFORMAT_HH_MM = "HH:mm";
	public static final String DATEFORMAT_HH_MM_SS = "HH:mm:ss";
	public static final int ONE_YEAR_DAY = 365;
	public static final int ONE_DAY_HOURS = 24;
	public static final int ONE_MINUTE_SECOND = 60;
	public static final int ONE_HOUR_SECOND = 3600;
	public static final int MONTH_31 = 31;
	public static final int MONTH_30 = 30;
	public static final int MONTH_28 = 28;

	private ChinkDateFormatUtils() {
	}

	/**
	 * 将给定的日期类型转换成字符串类型
	 *
	 * @param date
	 *            日期
	 * @return java.lang.String 转换后的日期
	 * @author liugang
	 * @since 2020/12/11 9:56
	 */
	public static String dateToString(Date date) {
		return dateToString(date, DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
	}

	/**
	 * 将给定的日期类型转换成字符串类型
	 *
	 * @param date
	 *            日期
	 * @param format
	 *            格式
	 * @return java.lang.String 转换后的日期
	 * @author liugang
	 * @since 2020/12/11 9:56
	 */
	public static String dateToString(Date date, String format) {
		DateTime dateTime = new DateTime(date);
		return dateTime.toString(format);
	}

	/**
	 * 根据给定的秒数，格式化为HH:mm:ss格式
	 *
	 * @param secondValue
	 *            秒数
	 * @return java.lang.String 格式化后的字符串
	 * @author liugang
	 * @since 2020/12/11 9:56
	 */
	public static String formatSecond(int secondValue) {
		Seconds seconds = Seconds.seconds(secondValue);
		int hours = seconds.toStandardHours().getHours();
		int minutes = seconds.toStandardMinutes().getMinutes()
				% ONE_MINUTE_SECOND;
		int second = secondValue % ONE_HOUR_SECOND % ONE_MINUTE_SECOND;
		return hours + ":" + minutes + ":" + second;
	}

	/**
	 * 将日期格式化为指定的格式
	 *
	 * @param date
	 *            日期
	 * @param format
	 *            格式
	 * @return java.lang.String 格式化后的字符串
	 * @author liugang
	 * @since 2020/12/11 9:56
	 */
	public static String formatDate(Date date, String format) {
		return formatDate(dateToString(date, DATEFORMAT_YYYY_MM_DD_HH_MM_SS),
				DATEFORMAT_YYYY_MM_DD_HH_MM_SS, format);
	}

	/**
	 * 将日期格式化为指定的格式
	 *
	 * @param date
	 *            日期
	 * @param dateFormat
	 *            日期格式
	 * @param retFormat
	 *            格式化后的格式
	 * @return java.lang.String 格式化后的字符串
	 * @author liugang
	 * @since 2020/12/11 9:56
	 */
	public static String formatDate(Date date, String dateFormat,
			String retFormat) {
		return formatDate(dateToString(date, dateFormat), dateFormat,
				retFormat);
	}

	/**
	 * 将日期格式化为指定的格式
	 *
	 * @param date
	 *            日期
	 * @param dateFormat
	 *            日期格式
	 * @param retFormat
	 *            格式化后的格式
	 * @return java.lang.String 格式化后的字符串
	 * @author liugang
	 * @since 2020/12/11 9:56
	 */
	public static String formatDate(String date, String dateFormat,
			String retFormat) {
		DateTimeFormatter dateTimeFormatter = DateTimeFormat
				.forPattern(dateFormat);
		DateTime dateTime = new DateTime(dateTimeFormatter.parseDateTime(date));
		return dateTime.toString(retFormat);
	}

	/**
	 * 将日期格式化为指定的格式
	 *
	 * @param date
	 *            日期
	 * @param dateFormat
	 *            日期格式
	 * @param retFormat
	 *            格式化后的格式
	 * @return java.lang.String 格式化后的字符串
	 * @author liugang
	 * @since 2020/12/11 9:56
	 */
	public static String formatDateReutrnDate(Date date, String dateFormat,
			String retFormat) {
		return formatDate(dateToString(date, dateFormat), dateFormat,
				retFormat);
	}

	/**
	 * 将日期格式化为指定的格式
	 *
	 * @param date
	 *            日期
	 * @param dateFormat
	 *            日期格式
	 * @param retFormat
	 *            格式化后的格式
	 * @return java.lang.String 格式化后的字符串
	 * @author liugang
	 * @since 2020/12/11 9:56
	 */
	public static Date formatDateReutrnDate(String date, String dateFormat,
			String retFormat) {
		DateTimeFormatter dateTimeFormatter = DateTimeFormat
				.forPattern(dateFormat);
		DateTime dateTime = new DateTime(dateTimeFormatter.parseDateTime(date));
		return stringToDate(dateTime.toString(retFormat));
	}

	/**
	 * 字符串转日期
	 *
	 * @param date
	 *            日期
	 * @return java.lang.String 转换结果
	 * @author liugang
	 * @since 2020/12/11 9:56
	 */
	public static Date stringToDate(String date) {
		return stringToDate(date, DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
	}

	/**
	 * 字符串转日期
	 *
	 * @param date
	 *            日期
	 * @param format
	 *            日期格式
	 * @return java.lang.String 转换结果
	 * @author liugang
	 * @since 2020/12/11 9:56
	 */
	public static Date stringToDate(String date, String format) {
		DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(format);
		return DateTime.parse(date, dateTimeFormatter).toDate();
	}

	/**
	 * 简单时间计数器，没有具体功能，只是作为样例代码记录
	 */
	private void stopWatch() {
		StopWatch st = new StopWatch();
		st.start();
		// 具体业务逻辑
		st.stop();
		log.debug("花费时间：" + st.getTime() + "毫秒");
	}
}
