package com.liuchink.chinkutils.baidu;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.TypeReference;
import com.liuchink.chinkutils.baidu.bean.weather.WeatherReq;
import com.liuchink.chinkutils.baidu.bean.weather.WeatherResp;
import com.liuchink.chinkutils.baidu.bean.weather.WeatherRespResult;
import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.net.ChinkOkHttpV2Utils;
import com.liuchink.chinkutils.net.bean.HttpResponse;

import cn.hutool.core.convert.Convert;
import cn.hutool.core.text.CharSequenceUtil;
import lombok.extern.slf4j.Slf4j;

/**
 * 天气
 *
 * @author liugang
 * @since 2020/10/27 16:27
 */
@Slf4j
public class ChinkBaiDuMapWeatherUtils {
    public ChinkBaiDuMapWeatherUtils() {

    }

    /**
     * 天气
     *
     * @param weatherReq weatherReq
     * @return com.liuchink.chinkutils.baidu.map.bean.WeatherBaseResp
     * @author liugang
     * @since 2020/10/27 16:41
     */
    public static WeatherResp<WeatherRespResult> weather(WeatherReq weatherReq)
        throws NoSuchAlgorithmException, IOException, KeyManagementException {
        StringBuilder url = new StringBuilder("https://api.map.baidu.com/weather/v1/?");
        for (Map.Entry<String, Object> stringEntry : JSON.parseObject(ChinkFastJson2Utils.toJsonString(weatherReq))
            .entrySet()) {
            if (StringUtils.isNotBlank(Convert.toStr(stringEntry.getValue()))) {
                url.append(stringEntry.getKey()).append("=").append(stringEntry.getValue()).append("&");
            }
        }
        String postUrl = CharSequenceUtil.removeSuffix(url, "&");
        log.debug("chinkUtils-baiduMap-weather-req：{}", postUrl);
        ChinkOkHttpV2Utils chinkOkHttpV2Utils = new ChinkOkHttpV2Utils();
        HttpResponse httpResponse = chinkOkHttpV2Utils.doHttpGet(postUrl, false);
        WeatherResp<WeatherRespResult> weatherBaseResp = new WeatherResp<>();
        log.debug("chinkUtils-baiduMap-weather-resp：{}", httpResponse.getResult().getBody());
        if (httpResponse.getStatus().getCode() == 200) {
            weatherBaseResp = JSON.parseObject(httpResponse.getResult().getBody(),
                new TypeReference<WeatherResp<WeatherRespResult>>() {});
        } else {
            weatherBaseResp.setStatus(httpResponse.getStatus().getCode());
            weatherBaseResp.setMessage("网络请求错误");
        }
        return weatherBaseResp;
    }
}
