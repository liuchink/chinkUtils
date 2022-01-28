package com.liuchink.chinkutils.baidu;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.liuchink.chinkutils.baidu.bean.BaiDuMapResponse;
import com.liuchink.chinkutils.baidu.bean.placesearch.PlaceSearchResponse;
import com.liuchink.chinkutils.net.ChinkOkHttpUtils;
import com.liuchink.chinkutils.net.bean.HttpResponse;

import lombok.extern.slf4j.Slf4j;

/**
 * 地点检索V2.0
 *
 * @author liugang
 * @since 2020/9/21 15:35
 */
@Slf4j
public class ChinkBaiDuMapPlaceSearch2 {

	private ChinkBaiDuMapPlaceSearch2() {

	}

	/**
	 * 地点检索
	 *
	 * @param url
	 *            url
	 * @return com.liuchink.chinkutils.baidu.map.bean.placesearch.PlaceSearchResponse
	 * @author liugang
	 * @since 2020/9/21 15:48
	 */
	public static BaiDuMapResponse<PlaceSearchResponse> placeSearch(String url)
			throws NoSuchAlgorithmException, IOException,
			KeyManagementException {
		log.debug("<chink工具包-百度地图-地点检索>：请求报文：【{}】", url);
		HttpResponse httpResponse = ChinkOkHttpUtils.doHttpGet(url);
		BaiDuMapResponse<PlaceSearchResponse> baiDuMapResponse = new BaiDuMapResponse<>();
		log.debug("<chink工具包-百度地图-地点检索>：应答报文：【{}】",
				httpResponse.getResult().getBody());
		if (httpResponse.getStatus().getCode() == 200) {
			baiDuMapResponse = JSON.parseObject(
					httpResponse.getResult().getBody(),
					new TypeReference<BaiDuMapResponse<PlaceSearchResponse>>() {
					});
			if (baiDuMapResponse.getStatus() == 0) {
				baiDuMapResponse = JSON.parseObject(
						httpResponse.getResult().getBody(),
						new TypeReference<BaiDuMapResponse<PlaceSearchResponse>>() {
						});
			}
		} else {
			baiDuMapResponse.setStatus(httpResponse.getStatus().getCode());
			baiDuMapResponse.setMessage("网络请求错误");
		}
		return baiDuMapResponse;
	}

}
