package com.liuchink.chinkutils.baidu;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.liuchink.chinkutils.baidu.bean.BaiDuMapResp;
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
	 * @return com.liuchink.chinkutils.baidu.map.bean.BaiDuMapResp
	 * @author liugang
	 * @since 2020/10/27 16:41
	 */
	public static BaiDuMapResp<WeatherResponse> weather(String url)
			throws NoSuchAlgorithmException, IOException,
			KeyManagementException {
		log.debug("<chink工具包-百度地图-天气>：请求报文：【{}】", url);
		HttpResponse httpResponse = ChinkOkHttpUtils.doHttpGet(url);
		BaiDuMapResp<WeatherResponse> BaiDuMapResp = new BaiDuMapResp<>();
		log.debug("<chink工具包-百度地图-天气>：应答报文：【{}】",
				httpResponse.getResult().getBody());
		if (httpResponse.getStatus().getCode() == 200) {
			BaiDuMapResp = JSON.parseObject(
					httpResponse.getResult().getBody(),
					new TypeReference<BaiDuMapResp<WeatherResponse>>() {
					});
			if (BaiDuMapResp.getStatus() == 0) {
				BaiDuMapResp = JSON.parseObject(
						httpResponse.getResult().getBody(),
						new TypeReference<BaiDuMapResp<WeatherResponse>>() {
						});
			}
		} else {
			BaiDuMapResp.setStatus(httpResponse.getStatus().getCode());
			BaiDuMapResp.setMessage("网络请求错误");
		}
		return BaiDuMapResp;
	}
}
