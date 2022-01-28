package com.liuchink.chinkutils.wechat.statistics;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;

import com.google.common.collect.Maps;
import com.liuchink.chinkutils.json.ChinkFastJsonUtils;
import com.liuchink.chinkutils.wechat.common.ChinkWeChatSendRequestUtils;
import com.liuchink.chinkutils.wechat.statistics.bean.getupstreammsg.GetUpStreamMsgResult;
import com.liuchink.chinkutils.wechat.statistics.bean.getupstreammsgdist.GetUpStreamMsgDistResult;
import com.liuchink.chinkutils.wechat.statistics.bean.getupstreammsgdistmonth.GetUpStreamMsgDistMonthResult;
import com.liuchink.chinkutils.wechat.statistics.bean.getupstreammsgdistweek.GetUpStreamMsgDistWeekResult;
import com.liuchink.chinkutils.wechat.statistics.bean.getupstreammsghour.GetUpStreamMsgHourResult;
import com.liuchink.chinkutils.wechat.statistics.bean.getupstreammsgmonth.GetUpStreamMsgMonthResult;
import com.liuchink.chinkutils.wechat.statistics.bean.getupstreammsgweek.GetUpStreamMsgWeekResult;

import lombok.extern.slf4j.Slf4j;

/**
 * 消息分析数据接口
 *
 * @author liugang
 * @since 2020/12/28 9:43  2018/5/3 9:01
 */
@Slf4j
public final class ChinkWeChatMessageStatisticsUtils {
	private ChinkWeChatMessageStatisticsUtils() {

	}

	/**
	 * 获取消息发送概况数据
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
	 * @return com.liuchink.chinkutils.wechat.statistics.bean.GetUpStreamMsgResult
	 * @author liugang
	 * @since 2020/12/28 9:43
	 */
	public static GetUpStreamMsgResult getUpStreamMsg(String accessToken,
			String beginDate, String endDate) throws IOException,
			NoSuchAlgorithmException, KeyManagementException,
			InstantiationException, IllegalAccessException {
		String url = "https://api.weixin.qq.com/datacube/getupstreammsg?access_token="
				+ accessToken;
		Map<String, String> map = Maps.newHashMap();
		map.put("begin_date", beginDate);
		map.put("end_date", endDate);
		String postValue = ChinkFastJsonUtils.toJsonStringByNoNull(map);
		return ChinkWeChatSendRequestUtils.sendPostRequest(
				GetUpStreamMsgResult.class, url, postValue, "<chink工具包-统计模块-获取消息发送概况数据>");
	}

	/**
	 * 获取消息分送分时数据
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
	 * @return com.liuchink.chinkutils.wechat.statistics.bean.GetUpStreamMsgHourResult
	 * @author liugang
	 * @since 2020/12/28 9:43
	 */
	public static GetUpStreamMsgHourResult getUpStreamMsgHour(
			String accessToken, String beginDate, String endDate)
			throws IOException, NoSuchAlgorithmException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		String url = "https://api.weixin.qq.com/datacube/getupstreammsghour?access_token="
				+ accessToken;
		Map<String, String> map = Maps.newHashMap();
		map.put("begin_date", beginDate);
		map.put("end_date", endDate);
		String postValue = ChinkFastJsonUtils.toJsonStringByNoNull(map);
		return ChinkWeChatSendRequestUtils.sendPostRequest(
				GetUpStreamMsgHourResult.class, url, postValue, "<chink工具包-统计模块-获取消息分送分时数据>");
	}

	/**
	 * 获取消息发送周数据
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
	 * @return com.liuchink.chinkutils.wechat.statistics.bean.GetUpStreamMsgWeekResult
	 * @author liugang
	 * @since 2020/12/28 9:43
	 */
	public static GetUpStreamMsgWeekResult getUpStreamMsgWeek(
			String accessToken, String beginDate, String endDate)
			throws IOException, NoSuchAlgorithmException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		String url = "https://api.weixin.qq.com/datacube/getupstreammsgweek?access_token="
				+ accessToken;
		Map<String, String> map = Maps.newHashMap();
		map.put("begin_date", beginDate);
		map.put("end_date", endDate);
		String postValue = ChinkFastJsonUtils.toJsonStringByNoNull(map);
		return ChinkWeChatSendRequestUtils.sendPostRequest(
				GetUpStreamMsgWeekResult.class, url, postValue, "<chink工具包-统计模块-获取消息发送周数据>");
	}

	/**
	 * 获取消息发送月数据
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
	 * @return com.liuchink.chinkutils.wechat.statistics.bean.GetUpStreamMsgMonthResult
	 * @author liugang
	 * @since 2020/12/28 9:43
	 */
	public static GetUpStreamMsgMonthResult getUpStreamMsgMonth(
			String accessToken, String beginDate, String endDate)
			throws IOException, NoSuchAlgorithmException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		String url = "https://api.weixin.qq.com/datacube/getupstreammsgmonth?access_token="
				+ accessToken;
		Map<String, String> map = Maps.newHashMap();
		map.put("begin_date", beginDate);
		map.put("end_date", endDate);
		String postValue = ChinkFastJsonUtils.toJsonStringByNoNull(map);
		return ChinkWeChatSendRequestUtils.sendPostRequest(
				GetUpStreamMsgMonthResult.class, url, postValue, "<chink工具包-统计模块-获取消息发送月数据>");
	}

	/**
	 * 获取消息发送分布数据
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
	 * @return com.liuchink.chinkutils.wechat.statistics.bean.GetUpStreamMsgDistResult
	 * @author liugang
	 * @since 2020/12/28 9:43
	 */
	public static GetUpStreamMsgDistResult getUpStreamMsgDist(
			String accessToken, String beginDate, String endDate)
			throws IOException, NoSuchAlgorithmException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		String url = "https://api.weixin.qq.com/datacube/getupstreammsgdist?access_token="
				+ accessToken;
		Map<String, String> map = Maps.newHashMap();
		map.put("begin_date", beginDate);
		map.put("end_date", endDate);
		String postValue = ChinkFastJsonUtils.toJsonStringByNoNull(map);
		return ChinkWeChatSendRequestUtils.sendPostRequest(
				GetUpStreamMsgDistResult.class, url, postValue, "<chink工具包-统计模块-获取消息发送分布数据>");
	}

	/**
	 * 获取消息发送分布周数据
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
	 * @return com.liuchink.chinkutils.wechat.statistics.bean.GetUpStreamMsgDistWeekResult
	 * @author liugang
	 * @since 2020/12/28 9:43
	 */
	public static GetUpStreamMsgDistWeekResult getUpStreamMsgDistWeek(
			String accessToken, String beginDate, String endDate)
			throws IOException, NoSuchAlgorithmException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		String url = "https://api.weixin.qq.com/datacube/getupstreammsgdistweek?access_token="
				+ accessToken;
		Map<String, String> map = Maps.newHashMap();
		map.put("begin_date", beginDate);
		map.put("end_date", endDate);
		String postValue = ChinkFastJsonUtils.toJsonStringByNoNull(map);
		return ChinkWeChatSendRequestUtils.sendPostRequest(
				GetUpStreamMsgDistWeekResult.class, url, postValue,
				"<chink工具包-统计模块-获取消息发送分布周数据>");
	}

	/**
	 * 获取消息发送分布月数据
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
	 * @return com.liuchink.chinkutils.wechat.statistics.bean.GetUpStreamMsgDistMonthResult
	 * @author liugang
	 * @since 2020/12/28 9:43
	 */
	public static GetUpStreamMsgDistMonthResult getUpStreamMsgDistMonth(
			String accessToken, String beginDate, String endDate)
			throws IOException, NoSuchAlgorithmException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		String url = "https://api.weixin.qq.com/datacube/getupstreammsgdistmonth?access_token="
				+ accessToken;
		Map<String, String> map = Maps.newHashMap();
		map.put("begin_date", beginDate);
		map.put("end_date", endDate);
		String postValue = ChinkFastJsonUtils.toJsonStringByNoNull(map);
		return ChinkWeChatSendRequestUtils.sendPostRequest(
				GetUpStreamMsgDistMonthResult.class, url, postValue,
				"<chink工具包-统计模块-获取消息发送分布月数据>");
	}
}
