package com.liuchink.chinkutils.wechat.statistics;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;

import com.google.common.collect.Maps;
import com.liuchink.chinkutils.json.ChinkFastJsonUtils;
import com.liuchink.chinkutils.wechat.common.ChinkWeChatSendRequestUtils;
import com.liuchink.chinkutils.wechat.statistics.bean.getusercumulate.GetUserCumulateResult;
import com.liuchink.chinkutils.wechat.statistics.bean.getusersummary.GetUserSumMaryResult;

import lombok.extern.slf4j.Slf4j;

/**
 * 用户分析数据接口
 *
 * @author liugang
 * @since 2020/12/28 9:43 2018/5/2 16:05
 */
@Slf4j
public final class ChinkWeChatUserStatisticsUtils {
	private ChinkWeChatUserStatisticsUtils() {

	}

	/**
	 * 获取用户增减数据
	 *
	 * @param accessToken
	 *            access_token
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
	 * @return com.liuchink.chinkutils.wechat.statistics.bean.GetUserSumMaryResult
	 * @author liugang
	 * @since 2020/12/28 9:43
	 */
	public static GetUserSumMaryResult getUserSumMary(String accessToken,
			String beginDate, String endDate) throws IOException,
			NoSuchAlgorithmException, KeyManagementException,
			InstantiationException, IllegalAccessException {
		String url = "https://api.weixin.qq.com/datacube/getusersummary?access_token="
				+ accessToken;
		Map<String, String> map = Maps.newHashMap();
		map.put("begin_date", beginDate);
		map.put("end_date", endDate);
		String postValue = ChinkFastJsonUtils.toJsonStringByNoNull(map);
		return ChinkWeChatSendRequestUtils.sendPostRequest(
				GetUserSumMaryResult.class, url, postValue,
				"<chink工具包-统计模块-获取用户增减数据>");
	}

	/**
	 * 获取累计用户数据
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
	 * @return com.liuchink.chinkutils.wechat.statistics.bean.GetUserCumulateResult
	 * @author liugang
	 * @since 2020/12/28 9:43
	 */
	public static GetUserCumulateResult getUserCumulate(String accessToken,
			String beginDate, String endDate) throws IOException,
			NoSuchAlgorithmException, KeyManagementException,
			InstantiationException, IllegalAccessException {
		String url = "https://api.weixin.qq.com/datacube/getusercumulate?access_token="
				+ accessToken;
		Map<String, String> map = Maps.newHashMap();
		map.put("begin_date", beginDate);
		map.put("end_date", endDate);
		String postValue = ChinkFastJsonUtils.toJsonStringByNoNull(map);
		return ChinkWeChatSendRequestUtils.sendPostRequest(
				GetUserCumulateResult.class, url, postValue, "<chink工具包-统计模块-获取累计用户数据>");
	}
}
