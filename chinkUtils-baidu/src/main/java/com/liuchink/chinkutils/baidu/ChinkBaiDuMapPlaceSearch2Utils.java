package com.liuchink.chinkutils.baidu;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.TypeReference;
import com.liuchink.chinkutils.baidu.bean.placesearch.*;
import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.net.ChinkOkHttpV2Utils;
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
public class ChinkBaiDuMapPlaceSearch2Utils {

    private ChinkBaiDuMapPlaceSearch2Utils() {

    }

    /**
     * 地点检索
     *
     * @param placeSearchRegionReq placeSearchRegionReq
     * @return com.liuchink.chinkutils.baidu.map.bean.placesearch.PlaceSearchResponse
     * @author liugang
     * @since 2020/9/21 15:48
     */
    public static PlaceSearchResp<PlaceSearchRespResult> placeSearchRegion(PlaceSearchRegionReq placeSearchRegionReq)
        throws NoSuchAlgorithmException, IOException, KeyManagementException {
        StringBuilder url = new StringBuilder("https://api.map.baidu.com/place/v2/search?");
        for (Map.Entry<String, Object> stringEntry : JSON
            .parseObject(ChinkFastJson2Utils.toJsonString(placeSearchRegionReq)).entrySet()) {
            if (StringUtils.isNotBlank(Convert.toStr(stringEntry.getValue()))) {
                url.append(stringEntry.getKey()).append("=").append(stringEntry.getValue()).append("&");
            }
        }
        String postUrl = CharSequenceUtil.removeSuffix(url, "&");
        log.debug("chinkUtils-baiduMap-placeSearchRegion-req：{}", postUrl);
        ChinkOkHttpV2Utils chinkOkHttpV2Utils = new ChinkOkHttpV2Utils();
        HttpResponse httpResponse = chinkOkHttpV2Utils.doHttpGet(postUrl, false);
        PlaceSearchResp<PlaceSearchRespResult> placeSearchBaseResp = new PlaceSearchResp<>();
        log.debug("chinkUtils-baiduMap-placeSearchRegion-resp：{}", httpResponse.getResult().getBody());
        if (httpResponse.getStatus().getCode() == 200) {
            if ("json".equals(placeSearchRegionReq.getOutput())) {
                placeSearchBaseResp = JSON.parseObject(httpResponse.getResult().getBody(),
                    new TypeReference<PlaceSearchResp<PlaceSearchRespResult>>() {});
            } else {
                placeSearchBaseResp.setXmlResult(httpResponse.getResult().getBody());
            }

        } else {
            placeSearchBaseResp.setStatus(httpResponse.getStatus().getCode());
            placeSearchBaseResp.setMessage("网络请求错误");
        }
        return placeSearchBaseResp;
    }

    /**
     * 地点检索
     *
     * @param placeSearchRadiusReq placeSearchRadiusReq
     * @return com.liuchink.chinkutils.baidu.map.bean.placesearch.PlaceSearchResponse
     * @author liugang
     * @since 2020/9/21 15:48
     */
    public static PlaceSearchResp<PlaceSearchRespResult> placeSearchRadius(PlaceSearchRadiusReq placeSearchRadiusReq)
        throws NoSuchAlgorithmException, IOException, KeyManagementException {
        StringBuilder url = new StringBuilder("https://api.map.baidu.com/place/v2/search?");
        for (Map.Entry<String, Object> stringEntry : JSON
            .parseObject(ChinkFastJson2Utils.toJsonString(placeSearchRadiusReq)).entrySet()) {
            if (StringUtils.isNotBlank(Convert.toStr(stringEntry.getValue()))) {
                url.append(stringEntry.getKey()).append("=").append(stringEntry.getValue()).append("&");
            }
        }
        String postUrl = CharSequenceUtil.removeSuffix(url, "&");
        log.debug("chinkUtils-baiduMap-placeSearchRadius-req：{}", postUrl);
        ChinkOkHttpV2Utils chinkOkHttpV2Utils = new ChinkOkHttpV2Utils();
        HttpResponse httpResponse = chinkOkHttpV2Utils.doHttpGet(postUrl, false);
        PlaceSearchResp<PlaceSearchRespResult> placeSearchBaseResp = new PlaceSearchResp<>();
        log.debug("chinkUtils-baiduMap-placeSearchRadius-resp：{}", httpResponse.getResult().getBody());
        if (httpResponse.getStatus().getCode() == 200) {
            if ("json".equals(placeSearchRadiusReq.getOutput())) {
                placeSearchBaseResp = JSON.parseObject(httpResponse.getResult().getBody(),
                    new TypeReference<PlaceSearchResp<PlaceSearchRespResult>>() {});
            } else {
                placeSearchBaseResp.setXmlResult(httpResponse.getResult().getBody());
            }
        } else {
            placeSearchBaseResp.setStatus(httpResponse.getStatus().getCode());
            placeSearchBaseResp.setMessage("网络请求错误");
        }
        return placeSearchBaseResp;
    }

    /**
     * 地点检索
     *
     * @param placeSearchDetailReq placeSearchRadiusReq
     * @return com.liuchink.chinkutils.baidu.map.bean.placesearch.PlaceSearchResponse
     * @author liugang
     * @since 2020/9/21 15:48
     */
    public static PlaceSearchResp<PlaceSearchRespResult> placeSearchDetail(PlaceSearchDetailReq placeSearchDetailReq)
        throws NoSuchAlgorithmException, IOException, KeyManagementException {
        StringBuilder url = new StringBuilder("https://api.map.baidu.com/place/v2/detail?");
        for (Map.Entry<String, Object> stringEntry : JSON
            .parseObject(ChinkFastJson2Utils.toJsonString(placeSearchDetailReq)).entrySet()) {
            if (StringUtils.isNotBlank(Convert.toStr(stringEntry.getValue()))) {
                url.append(stringEntry.getKey()).append("=").append(stringEntry.getValue()).append("&");
            }
        }
        String postUrl = CharSequenceUtil.removeSuffix(url, "&");
        log.debug("chinkUtils-baiduMap-placeSearchDetail-req：{}", postUrl);
        ChinkOkHttpV2Utils chinkOkHttpV2Utils = new ChinkOkHttpV2Utils();
        HttpResponse httpResponse = chinkOkHttpV2Utils.doHttpGet(postUrl, false);
        PlaceSearchResp<PlaceSearchRespResult> placeSearchBaseResp = new PlaceSearchResp<>();
        log.debug("chinkUtils-baiduMap-placeSearchDetail-resp：{}", httpResponse.getResult().getBody());
        if (httpResponse.getStatus().getCode() == 200) {
            if ("json".equals(placeSearchDetailReq.getOutput())) {
                placeSearchBaseResp = JSON.parseObject(httpResponse.getResult().getBody(),
                    new TypeReference<PlaceSearchResp<PlaceSearchRespResult>>() {});
            } else {
                placeSearchBaseResp.setXmlResult(httpResponse.getResult().getBody());
            }
        } else {
            placeSearchBaseResp.setStatus(httpResponse.getStatus().getCode());
            placeSearchBaseResp.setMessage("网络请求错误");
        }
        return placeSearchBaseResp;
    }
}
