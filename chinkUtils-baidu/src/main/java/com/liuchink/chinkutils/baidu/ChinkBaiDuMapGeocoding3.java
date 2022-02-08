package com.liuchink.chinkutils.baidu;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.liuchink.chinkutils.baidu.bean.BaiDuMapResp;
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
	 * @return com.liuchink.chinkutils.baidu.map.bean.BaiDuMapResp
	 * @author liugang
	 * @since 2020/10/27 15:49
	 */
	public static BaiDuMapResp<GeocodingResponse> geocoding(String url)
			throws NoSuchAlgorithmException, IOException,
			KeyManagementException {
		log.debug("<chink工具包-百度地图-地理编码解析>：请求报文：【{}】", url);
		HttpResponse httpResponse = ChinkOkHttpUtils.doHttpGet(url);
		BaiDuMapResp<GeocodingResponse> baiDuMapResp = new BaiDuMapResp<>();
		log.debug("<chink工具包-百度地图-地理编码解析>：应答报文：【{}】",
				httpResponse.getResult().getBody());
		if (httpResponse.getStatus().getCode() == 200) {
			baiDuMapResp = JSON.parseObject(
					httpResponse.getResult().getBody(),
					new TypeReference<BaiDuMapResp<GeocodingResponse>>() {
					});
			if (baiDuMapResp.getStatus() == 0) {
				baiDuMapResp = JSON.parseObject(
						httpResponse.getResult().getBody(),
						new TypeReference<BaiDuMapResp<GeocodingResponse>>() {
						});
			}
		} else {
			baiDuMapResp.setStatus(httpResponse.getStatus().getCode());
			baiDuMapResp.setMessage("网络请求错误");
		}
		return baiDuMapResp;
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
	public static BaiDuMapResp<ReverseGeocodingResponse> reverGeocoding(
			String url) throws NoSuchAlgorithmException, IOException,
			KeyManagementException {
		log.debug("<chink工具包-百度地图-逆地理编码解析>：请求报文：【{}】", url);
		HttpResponse httpResponse = ChinkOkHttpUtils.doHttpGet(url);
		BaiDuMapResp<ReverseGeocodingResponse> baiDuMapResp = new BaiDuMapResp<>();
		log.debug("<chink工具包-百度地图-逆地理编码解析>：应答报文：【{}】",
				httpResponse.getResult().getBody());
		if (httpResponse.getStatus().getCode() == 200) {
			baiDuMapResp = JSON.parseObject(
					httpResponse.getResult().getBody(),
					new TypeReference<BaiDuMapResp<ReverseGeocodingResponse>>() {
					});
			if (baiDuMapResp.getStatus() == 0) {
				baiDuMapResp = JSON.parseObject(
						httpResponse.getResult().getBody(),
						new TypeReference<BaiDuMapResp<ReverseGeocodingResponse>>() {
						});
			}
		} else {
			baiDuMapResp.setStatus(httpResponse.getStatus().getCode());
			baiDuMapResp.setMessage("网络请求错误");
		}
		return baiDuMapResp;
	}
}
