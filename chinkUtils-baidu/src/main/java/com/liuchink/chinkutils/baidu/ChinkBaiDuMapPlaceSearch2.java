package com.liuchink.chinkutils.baidu;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.liuchink.chinkutils.baidu.bean.BaiDuMapResp;
import com.liuchink.chinkutils.baidu.bean.placesearch.PlaceSearchDetailReq;
import com.liuchink.chinkutils.baidu.bean.placesearch.PlaceSearchRadiusReq;
import com.liuchink.chinkutils.baidu.bean.placesearch.PlaceSearchRegionReq;
import com.liuchink.chinkutils.baidu.bean.placesearch.PlaceSearchResp;
import com.liuchink.chinkutils.json.ChinkFastJsonUtils;
import com.liuchink.chinkutils.net.ChinkOkHttpUtils;
import com.liuchink.chinkutils.net.bean.HttpResponse;

import cn.hutool.core.convert.Convert;
import cn.hutool.core.text.CharSequenceUtil;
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
	 * @param placeSearchRegionReq
	 *            placeSearchRegionReq
	 * @return com.liuchink.chinkutils.baidu.map.bean.placesearch.PlaceSearchResponse
	 * @author liugang
	 * @since 2020/9/21 15:48
	 */
	public static BaiDuMapResp<PlaceSearchResp> placeSearchRegion(
			PlaceSearchRegionReq placeSearchRegionReq)
			throws NoSuchAlgorithmException, IOException,
			KeyManagementException {
		StringBuilder url = new StringBuilder(
				"https://api.map.baidu.com/place/v2/search?");
		for (Map.Entry<String, Object> stringEntry : JSON
				.parseObject(
						ChinkFastJsonUtils.toJsonString(placeSearchRegionReq))
				.entrySet()) {
			if (StringUtils.isNotBlank(Convert.toStr(stringEntry.getValue()))) {
				url.append(stringEntry.getKey()).append("=")
						.append(stringEntry.getValue()).append("&");
			}
		}
		String postUrl = CharSequenceUtil.removeSuffix(url, "&");
		log.debug("<chink工具包-百度地图-地点检索>：请求报文：【{}】", postUrl);
		HttpResponse httpResponse = ChinkOkHttpUtils.doHttpGet(postUrl);
		BaiDuMapResp<PlaceSearchResp> baiDuMapResp = new BaiDuMapResp<>();
		log.debug("<chink工具包-百度地图-地点检索>：应答报文：【{}】",
				httpResponse.getResult().getBody());
		if (httpResponse.getStatus().getCode() == 200) {
			if ("json".equals(placeSearchRegionReq.getOutput())) {
				baiDuMapResp = JSON.parseObject(
						httpResponse.getResult().getBody(),
						new TypeReference<BaiDuMapResp<PlaceSearchResp>>() {
						});
				if (baiDuMapResp.getStatus() == 0) {
					baiDuMapResp = JSON.parseObject(
							httpResponse.getResult().getBody(),
							new TypeReference<BaiDuMapResp<PlaceSearchResp>>() {
							});
				}
			} else {
				baiDuMapResp.setXmlResult(httpResponse.getResult().getBody());
			}

		} else {
			baiDuMapResp.setStatus(httpResponse.getStatus().getCode());
			baiDuMapResp.setMessage("网络请求错误");
		}
		return baiDuMapResp;
	}

	/**
	 * 地点检索
	 *
	 * @param placeSearchRadiusReq
	 *            placeSearchRadiusReq
	 * @return com.liuchink.chinkutils.baidu.map.bean.placesearch.PlaceSearchResponse
	 * @author liugang
	 * @since 2020/9/21 15:48
	 */
	public static BaiDuMapResp<PlaceSearchResp> placeSearchRadius(
			PlaceSearchRadiusReq placeSearchRadiusReq)
			throws NoSuchAlgorithmException, IOException,
			KeyManagementException {
		StringBuilder url = new StringBuilder(
				"https://api.map.baidu.com/place/v2/search?");
		for (Map.Entry<String, Object> stringEntry : JSON
				.parseObject(
						ChinkFastJsonUtils.toJsonString(placeSearchRadiusReq))
				.entrySet()) {
			if (StringUtils.isNotBlank(Convert.toStr(stringEntry.getValue()))) {
				url.append(stringEntry.getKey()).append("=")
						.append(stringEntry.getValue()).append("&");
			}
		}
		String postUrl = CharSequenceUtil.removeSuffix(url, "&");
		log.debug("<chink工具包-百度地图-地点检索>：请求报文：【{}】", postUrl);
		HttpResponse httpResponse = ChinkOkHttpUtils.doHttpGet(postUrl);
		BaiDuMapResp<PlaceSearchResp> baiDuMapResp = new BaiDuMapResp<>();
		log.debug("<chink工具包-百度地图-地点检索>：应答报文：【{}】",
				httpResponse.getResult().getBody());
		if (httpResponse.getStatus().getCode() == 200) {
			if ("json".equals(placeSearchRadiusReq.getOutput())) {
				baiDuMapResp = JSON.parseObject(
						httpResponse.getResult().getBody(),
						new TypeReference<BaiDuMapResp<PlaceSearchResp>>() {
						});
				if (baiDuMapResp.getStatus() == 0) {
					baiDuMapResp = JSON.parseObject(
							httpResponse.getResult().getBody(),
							new TypeReference<BaiDuMapResp<PlaceSearchResp>>() {
							});
				}
			} else {
				baiDuMapResp.setXmlResult(httpResponse.getResult().getBody());
			}
		} else {
			baiDuMapResp.setStatus(httpResponse.getStatus().getCode());
			baiDuMapResp.setMessage("网络请求错误");
		}
		return baiDuMapResp;
	}

	/**
	 * 地点检索
	 *
	 * @param placeSearchDetailReq
	 *            placeSearchRadiusReq
	 * @return com.liuchink.chinkutils.baidu.map.bean.placesearch.PlaceSearchResponse
	 * @author liugang
	 * @since 2020/9/21 15:48
	 */
	public static BaiDuMapResp<PlaceSearchResp> placeSearchDetail(
			PlaceSearchDetailReq placeSearchDetailReq)
			throws NoSuchAlgorithmException, IOException,
			KeyManagementException {
		StringBuilder url = new StringBuilder(
				"https://api.map.baidu.com/place/v2/detail?");
		for (Map.Entry<String, Object> stringEntry : JSON
				.parseObject(
						ChinkFastJsonUtils.toJsonString(placeSearchDetailReq))
				.entrySet()) {
			if (StringUtils.isNotBlank(Convert.toStr(stringEntry.getValue()))) {
				url.append(stringEntry.getKey()).append("=")
						.append(stringEntry.getValue()).append("&");
			}
		}
		String postUrl = CharSequenceUtil.removeSuffix(url, "&");
		log.debug("<chink工具包-百度地图-地点详情>：请求报文：【{}】", postUrl);
		HttpResponse httpResponse = ChinkOkHttpUtils.doHttpGet(postUrl);
		BaiDuMapResp<PlaceSearchResp> baiDuMapResp = new BaiDuMapResp<>();
		log.debug("<chink工具包-百度地图-地点详情>：应答报文：【{}】",
				httpResponse.getResult().getBody());
		if (httpResponse.getStatus().getCode() == 200) {
			if ("json".equals(placeSearchDetailReq.getOutput())) {
				baiDuMapResp = JSON.parseObject(
						httpResponse.getResult().getBody(),
						new TypeReference<BaiDuMapResp<PlaceSearchResp>>() {
						});
				if (baiDuMapResp.getStatus() == 0) {
					baiDuMapResp = JSON.parseObject(
							httpResponse.getResult().getBody(),
							new TypeReference<BaiDuMapResp<PlaceSearchResp>>() {
							});
				}
			} else {
				baiDuMapResp.setXmlResult(httpResponse.getResult().getBody());
			}
		} else {
			baiDuMapResp.setStatus(httpResponse.getStatus().getCode());
			baiDuMapResp.setMessage("网络请求错误");
		}
		return baiDuMapResp;
	}
}
