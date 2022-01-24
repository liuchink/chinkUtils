package com.liuchink.chinkutils.baidu;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.liuchink.chinkutils.baidu.bean.BaiDuMapResponse;
import com.liuchink.chinkutils.baidu.bean.geocoding.GeocodingResponse;
import com.liuchink.chinkutils.baidu.bean.geocoding.ReverseGeocodingResponse;
import com.liuchink.chinkutils.net.ChinkOkHttpUtils;
import com.liuchink.chinkutils.net.bean.HttpResponse;

import lombok.extern.slf4j.Slf4j;

/**
 * 地理编码V3.0
 *
 * @author liugang
 * @since 2020/10/27 15:40
 */
@Slf4j
public class ChinkBaiDuMapGeocoding3 {

	private ChinkBaiDuMapGeocoding3() {

	}

	/**
	 * 地理编码解析
	 *
	 * @param url
	 *            url
	 * @return com.liuchink.chinkutils.baidu.map.bean.BaiDuMapResponse
	 * @author liugang
	 * @since 2020/10/27 15:49
	 */
	public static BaiDuMapResponse<GeocodingResponse> geocoding(String url)
			throws NoSuchAlgorithmException, IOException,
			KeyManagementException {
		log.debug("<Chink工具包-百度地图-地理编码解析>：请求报文：【{}】", url);
		HttpResponse httpResponse = ChinkOkHttpUtils.doHttpGet(url);
		BaiDuMapResponse<GeocodingResponse> baiDuMapResponse = new BaiDuMapResponse<>();
		log.debug("<Chink工具包-百度地图-地理编码解析>：应答报文：【{}】",
				httpResponse.getResult().getBody());
		if (httpResponse.getStatus().getCode() == 200) {
			baiDuMapResponse = JSON.parseObject(
					httpResponse.getResult().getBody(),
					new TypeReference<BaiDuMapResponse<GeocodingResponse>>() {
					});
			if (baiDuMapResponse.getStatus() == 0) {
				baiDuMapResponse = JSON.parseObject(
						httpResponse.getResult().getBody(),
						new TypeReference<BaiDuMapResponse<GeocodingResponse>>() {
						});
			}
		} else {
			baiDuMapResponse.setStatus(httpResponse.getStatus().getCode());
			baiDuMapResponse.setMessage("网络请求错误");
		}
		return baiDuMapResponse;
	}

	/**
	 * 逆地理编码解析
	 *
	 * @param url
	 *            url
	 * @return com.liuchink.chinkutils.baidu.map.bean.BaiDuMapRespons
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static BaiDuMapResponse<ReverseGeocodingResponse> reverGeocoding(
			String url) throws NoSuchAlgorithmException, IOException,
			KeyManagementException {
		log.debug("<Chink工具包-百度地图-逆地理编码解析>：请求报文：【{}】", url);
		HttpResponse httpResponse = ChinkOkHttpUtils.doHttpGet(url);
		BaiDuMapResponse<ReverseGeocodingResponse> baiDuMapResponse = new BaiDuMapResponse<>();
		log.debug("<Chink工具包-百度地图-逆地理编码解析>：应答报文：【{}】",
				httpResponse.getResult().getBody());
		if (httpResponse.getStatus().getCode() == 200) {
			baiDuMapResponse = JSON.parseObject(
					httpResponse.getResult().getBody(),
					new TypeReference<BaiDuMapResponse<ReverseGeocodingResponse>>() {
					});
			if (baiDuMapResponse.getStatus() == 0) {
				baiDuMapResponse = JSON.parseObject(
						httpResponse.getResult().getBody(),
						new TypeReference<BaiDuMapResponse<ReverseGeocodingResponse>>() {
						});
			}
		} else {
			baiDuMapResponse.setStatus(httpResponse.getStatus().getCode());
			baiDuMapResponse.setMessage("网络请求错误");
		}
		return baiDuMapResponse;
	}
}
