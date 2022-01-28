package com.liuchink.chinkutils.wechat.statistics;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;

import com.google.common.collect.Maps;
import com.liuchink.chinkutils.json.ChinkFastJsonUtils;
import com.liuchink.chinkutils.wechat.common.ChinkWeChatSendRequestUtils;
import com.liuchink.chinkutils.wechat.statistics.bean.getarticlesummary.GetArticleSummaryResult;
import com.liuchink.chinkutils.wechat.statistics.bean.getarticletotal.GetArticleTotalResult;
import com.liuchink.chinkutils.wechat.statistics.bean.getuserread.GetUserReadResult;
import com.liuchink.chinkutils.wechat.statistics.bean.getuserreadhour.GetUserReadHourResult;
import com.liuchink.chinkutils.wechat.statistics.bean.getusershare.GetUsershareResult;
import com.liuchink.chinkutils.wechat.statistics.bean.getusersharehour.GetUserShareHourResult;

import lombok.extern.slf4j.Slf4j;

/**
 * 图文分析数据
 *
 * @author liugang
 * @since 2020/12/28 9:43 2018/5/3 13:21
 */
@Slf4j
public final class ChinkWeChatImageTextStatisticsUtils {
	private ChinkWeChatImageTextStatisticsUtils() {

	}

	/**
	 * 获取图文群发每日数据
	 *
	 * @param accessToken
	 *            accessToken
	 * @param beginDate
	 *            beginDate
	 * @param endDate
	 *            endDate
	 * @throws IOException
	 *             IOException
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @throws InstantiationException
	 *             InstantiationException
	 * @throws IllegalAccessException
	 *             IllegalAccessException
	 * @return com.liuchink.chinkutils.wechat.statistics.bean.GetArticleSummaryResult
	 * @author liugang
	 * @since 2020/12/28 9:43
	 */
	public static GetArticleSummaryResult getArticleSummary(String accessToken,
			String beginDate, String endDate) throws IOException,
			NoSuchAlgorithmException, KeyManagementException,
			InstantiationException, IllegalAccessException {
		String url = "https://api.weixin.qq.com/datacube/getarticlesummary?access_token="
				+ accessToken;
		Map<String, String> map = Maps.newHashMap();
		map.put("begin_date", beginDate);
		map.put("end_date", endDate);
		String postValue = ChinkFastJsonUtils.toJsonStringByNoNull(map);
		return ChinkWeChatSendRequestUtils.sendPostRequest(
				GetArticleSummaryResult.class, url, postValue,
				"<chink工具包-统计模块-获取图文群发每日数据>");
	}

	/**
	 * 获取图文群发总数据
	 *
	 * @param accessToken
	 *            accessToken
	 * @param beginDate
	 *            beginDate
	 * @param endDate
	 *            endDate
	 * @throws IOException
	 *             IOException
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @throws InstantiationException
	 *             InstantiationException
	 * @throws IllegalAccessException
	 *             IllegalAccessException
	 * @return com.liuchink.chinkutils.wechat.statistics.bean.GetArticleTotalResult
	 * @author liugang
	 * @since 2020/12/28 9:43
	 */
	public static GetArticleTotalResult getArticleTotal(String accessToken,
			String beginDate, String endDate) throws IOException,
			NoSuchAlgorithmException, KeyManagementException,
			InstantiationException, IllegalAccessException {
		String url = "https://api.weixin.qq.com/datacube/getarticletotal?access_token="
				+ accessToken;
		Map<String, String> map = Maps.newHashMap();
		map.put("begin_date", beginDate);
		map.put("end_date", endDate);
		String postValue = ChinkFastJsonUtils.toJsonStringByNoNull(map);
		return ChinkWeChatSendRequestUtils.sendPostRequest(
				GetArticleTotalResult.class, url, postValue,
				"<chink工具包-统计模块-获取图文群发总数据>");
	}

	/**
	 * 获取图文统计数据
	 *
	 * @param accessToken
	 *            accessToken
	 * @param beginDate
	 *            beginDate
	 * @param endDate
	 *            endDate
	 * @throws IOException
	 *             IOException
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @throws InstantiationException
	 *             InstantiationException
	 * @throws IllegalAccessException
	 *             IllegalAccessException
	 * @return com.liuchink.chinkutils.wechat.statistics.bean.GetUserReadResult
	 * @author liugang
	 * @since 2020/12/28 9:43
	 */
	public static GetUserReadResult getUserRead(String accessToken,
			String beginDate, String endDate) throws IOException,
			NoSuchAlgorithmException, KeyManagementException,
			InstantiationException, IllegalAccessException {
		String url = "https://api.weixin.qq.com/datacube/getuserread?access_token="
				+ accessToken;
		Map<String, String> map = Maps.newHashMap();
		map.put("begin_date", beginDate);
		map.put("end_date", endDate);
		String postValue = ChinkFastJsonUtils.toJsonStringByNoNull(map);
		return ChinkWeChatSendRequestUtils.sendPostRequest(GetUserReadResult.class,
				url, postValue, "获取图文统计数据");
	}

	/**
	 * 获取图文统计分时数据
	 *
	 * @param accessToken
	 *            accessToken
	 * @param beginDate
	 *            beginDate
	 * @param endDate
	 *            endDate
	 * @throws IOException
	 *             IOException
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @throws InstantiationException
	 *             InstantiationException
	 * @throws IllegalAccessException
	 *             IllegalAccessException
	 * @return com.liuchink.chinkutils.wechat.statistics.bean.GetUserReadHourResult
	 * @author liugang
	 * @since 2020/12/28 9:43
	 */
	public static GetUserReadHourResult getUserReadHour(String accessToken,
			String beginDate, String endDate) throws IOException,
			NoSuchAlgorithmException, KeyManagementException,
			InstantiationException, IllegalAccessException {
		String url = "https://api.weixin.qq.com/datacube/getuserreadhour?access_token="
				+ accessToken;
		Map<String, String> map = Maps.newHashMap();
		map.put("begin_date", beginDate);
		map.put("end_date", endDate);
		String postValue = ChinkFastJsonUtils.toJsonStringByNoNull(map);
		return ChinkWeChatSendRequestUtils.sendPostRequest(
				GetUserReadHourResult.class, url, postValue,
				"<chink工具包-统计模块-获取图文统计分时数据>");
	}

	/**
	 * 获取图文分享转发数据
	 *
	 * @param accessToken
	 *            accessToken
	 * @param beginDate
	 *            beginDate
	 * @param endDate
	 *            endDate
	 * @throws IOException
	 *             IOException
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @throws InstantiationException
	 *             InstantiationException
	 * @throws IllegalAccessException
	 *             IllegalAccessException
	 * @return com.liuchink.chinkutils.wechat.statistics.bean.GetUsershareResult
	 * @author liugang
	 * @since 2020/12/28 9:43
	 */
	public static GetUsershareResult getUsershare(String accessToken,
			String beginDate, String endDate) throws IOException,
			NoSuchAlgorithmException, KeyManagementException,
			InstantiationException, IllegalAccessException {
		String url = "https://api.weixin.qq.com/datacube/getusershare?access_token="
				+ accessToken;
		Map<String, String> map = Maps.newHashMap();
		map.put("begin_date", beginDate);
		map.put("end_date", endDate);
		String postValue = ChinkFastJsonUtils.toJsonStringByNoNull(map);
		return ChinkWeChatSendRequestUtils.sendPostRequest(
				GetUsershareResult.class, url, postValue,
				"<chink工具包-统计模块-获取图文分享转发数据>");
	}

	/**
	 * 获取图文分享转发分时数据
	 *
	 * @param accessToken
	 *            accessToken
	 * @param beginDate
	 *            beginDate
	 * @param endDate
	 *            endDate
	 * @throws IOException
	 *             IOException
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @throws InstantiationException
	 *             InstantiationException
	 * @throws IllegalAccessException
	 *             IllegalAccessException
	 * @return com.liuchink.chinkutils.wechat.statistics.bean.GetUserShareHourResult
	 * @author liugang
	 * @since 2020/12/28 9:43
	 */
	public static GetUserShareHourResult getUserShareHour(String accessToken,
			String beginDate, String endDate) throws IOException,
			NoSuchAlgorithmException, KeyManagementException,
			InstantiationException, IllegalAccessException {
		String url = "https://api.weixin.qq.com/datacube/getusersharehour?access_token="
				+ accessToken;
		Map<String, String> map = Maps.newHashMap();
		map.put("begin_date", beginDate);
		map.put("end_date", endDate);
		String postValue = ChinkFastJsonUtils.toJsonStringByNoNull(map);
		return ChinkWeChatSendRequestUtils.sendPostRequest(
				GetUserShareHourResult.class, url, postValue,
				"<chink工具包-统计模块-获取图文分享转发分时数据>");
	}
}
