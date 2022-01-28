package com.liuchink.chinkutils.wechat.statistics;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;

import com.google.common.collect.Maps;
import com.liuchink.chinkutils.json.ChinkFastJsonUtils;
import com.liuchink.chinkutils.wechat.common.ChinkWeChatSendRequestUtils;
import com.liuchink.chinkutils.wechat.statistics.bean.getinterfacesummary.GetInterfaceSummaryResult;
import com.liuchink.chinkutils.wechat.statistics.bean.getinterfacesummaryhour.GetInterfaceSummaryHourResult;

import lombok.extern.slf4j.Slf4j;

/**
 * 接口分析数据接口
 *
 * @author liugang
 * @since 2020/12/28 9:43 2018/5/3 9:01
 */
@Slf4j
public final class ChinkWeChatInterFaceStatisticsUtils {

	private ChinkWeChatInterFaceStatisticsUtils() {

	}

	/**
	 * 获取接口分析数据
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
	 * @return com.liuchink.chinkutils.wechat.statistics.bean.GetInterfaceSummaryResult
	 * @author liugang
	 * @since 2020/12/28 9:43
	 */
	public static GetInterfaceSummaryResult getInterfaceSummary(
			String accessToken, String beginDate, String endDate)
			throws IOException, NoSuchAlgorithmException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		String url = "https://api.weixin.qq.com/datacube/getinterfacesummary?access_token="
				+ accessToken;
		Map<String, String> map = Maps.newHashMap();
		map.put("begin_date", beginDate);
		map.put("end_date", endDate);
		String postValue = ChinkFastJsonUtils.toJsonStringByNoNull(map);
		return ChinkWeChatSendRequestUtils.sendPostRequest(
				GetInterfaceSummaryResult.class, url, postValue,
				"<chink工具包-统计模块-获取接口分析数据>");
	}

	/**
	 * 获取接口分析分时数据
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
	 * @return com.liuchink.chinkutils.wechat.statistics.bean.GetInterfaceSummaryHourResult
	 * @author liugang
	 * @since 2020/12/28 9:43
	 */
	public static GetInterfaceSummaryHourResult getInterfaceSummaryHour(
			String accessToken, String beginDate, String endDate)
			throws IOException, NoSuchAlgorithmException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		String url = "https://api.weixin.qq.com/datacube/getinterfacesummaryhour?access_token="
				+ accessToken;
		Map<String, String> map = Maps.newHashMap();
		map.put("begin_date", beginDate);
		map.put("end_date", endDate);
		String postValue = ChinkFastJsonUtils.toJsonStringByNoNull(map);
		return ChinkWeChatSendRequestUtils.sendPostRequest(
				GetInterfaceSummaryHourResult.class, url, postValue,
				"<chink工具包-统计模块-获取接口分析分时数据>");
	}
}
