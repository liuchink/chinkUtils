package com.liuchink.chinkutils.baidu;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.liuchink.chinkutils.baidu.bean.BaiDuMapResp;
import com.liuchink.chinkutils.baidu.bean.suggestion.PlaceSuggestionResponse;
import com.liuchink.chinkutils.net.ChinkOkHttpUtils;
import com.liuchink.chinkutils.net.bean.HttpResponse;

import lombok.extern.slf4j.Slf4j;

/**
 * 地点输入提示V2.0
 *
 * @author liugang
 * @since 2020/9/21 15:35
 */
@Slf4j
public class ChinkBaiDuMapPlaceSuggestion2 {

	private ChinkBaiDuMapPlaceSuggestion2() {

	}

	/**
	 * 地点输入提示
	 *
	 * @param url
	 *            url
	 * @return com.liuchink.chinkutils.baidu.map.bean.placesearch.PlaceSearchResponse
	 * @author liugang
	 * @since 2020/9/21 15:48
	 */
	public static BaiDuMapResp<PlaceSuggestionResponse> suggestion(
			String url) throws NoSuchAlgorithmException, IOException,
			KeyManagementException {
		log.debug("<chink工具包-百度地图-地点输入提示>：请求报文：【{}】", url);
		HttpResponse httpResponse = ChinkOkHttpUtils.doHttpGet(url);
		BaiDuMapResp<PlaceSuggestionResponse> BaiDuMapResp = new BaiDuMapResp<>();
		log.debug("<chink工具包-百度地图-地点输入提示>：应答报文：【{}】",
				httpResponse.getResult().getBody());
		if (httpResponse.getStatus().getCode() == 200) {
			BaiDuMapResp = JSON.parseObject(
					httpResponse.getResult().getBody(),
					new TypeReference<BaiDuMapResp<PlaceSuggestionResponse>>() {
					});
			if (BaiDuMapResp.getStatus() == 0) {
				BaiDuMapResp = JSON.parseObject(
						httpResponse.getResult().getBody(),
						new TypeReference<BaiDuMapResp<PlaceSuggestionResponse>>() {
						});
			}
		} else {
			BaiDuMapResp.setStatus(httpResponse.getStatus().getCode());
			BaiDuMapResp.setMessage("网络请求错误");
		}
		return BaiDuMapResp;
	}

}
