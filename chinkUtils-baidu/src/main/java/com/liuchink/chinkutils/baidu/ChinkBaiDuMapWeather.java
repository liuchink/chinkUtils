package com.liuchink.chinkutils.baidu;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.liuchink.chinkutils.baidu.bean.BaiDuMapResponse;
import com.liuchink.chinkutils.baidu.bean.weather.WeatherResponse;
import com.liuchink.chinkutils.net.ChinkOkHttpUtils;
import com.liuchink.chinkutils.net.bean.HttpResponse;

import lombok.extern.slf4j.Slf4j;

/**
 * 天气
 *
 * @author liugang
 * @since 2020/10/27 16:27
 */
@Slf4j
public class ChinkBaiDuMapWeather {
	/**
	 * 天气
	 *
	 * @param url
	 *            url
	 * @return com.liuchink.chinkutils.baidu.map.bean.BaiDuMapResponse
	 * @author liugang
	 * @since 2020/10/27 16:41
	 */
	public static BaiDuMapResponse<WeatherResponse> weather(String url)
			throws NoSuchAlgorithmException, IOException,
			KeyManagementException {
		log.debug("<chink工具包-百度地图-天气>：请求报文：【{}】", url);
		HttpResponse httpResponse = ChinkOkHttpUtils.doHttpGet(url);
		BaiDuMapResponse<WeatherResponse> baiDuMapResponse = new BaiDuMapResponse<>();
		log.debug("<chink工具包-百度地图-天气>：应答报文：【{}】",
				httpResponse.getResult().getBody());
		if (httpResponse.getStatus().getCode() == 200) {
			baiDuMapResponse = JSON.parseObject(
					httpResponse.getResult().getBody(),
					new TypeReference<BaiDuMapResponse<WeatherResponse>>() {
					});
			if (baiDuMapResponse.getStatus() == 0) {
				baiDuMapResponse = JSON.parseObject(
						httpResponse.getResult().getBody(),
						new TypeReference<BaiDuMapResponse<WeatherResponse>>() {
						});
			}
		} else {
			baiDuMapResponse.setStatus(httpResponse.getStatus().getCode());
			baiDuMapResponse.setMessage("网络请求错误");
		}
		return baiDuMapResponse;
	}
}
