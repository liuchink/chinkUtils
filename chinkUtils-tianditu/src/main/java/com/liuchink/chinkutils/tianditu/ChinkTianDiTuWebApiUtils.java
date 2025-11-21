package com.liuchink.chinkutils.tianditu;

import cn.hutool.core.convert.Convert;
import com.alibaba.fastjson.JSON;
import com.google.common.collect.Maps;
import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.net.ChinkOkHttpV2Utils;
import com.liuchink.chinkutils.net.bean.HttpResponse;
import com.liuchink.chinkutils.tianditu.bean.GeoCoderRequest;
import com.liuchink.chinkutils.tianditu.bean.GeoCoderResponse;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;

/**
 * @author liugang
 * @since 2024/03/20 09:44
 */
public class ChinkTianDiTuWebApiUtils {
    private static final ChinkOkHttpV2Utils CHINK_OKHTTP_V2_UTILS = new ChinkOkHttpV2Utils();

    private ChinkTianDiTuWebApiUtils() {}

    public static GeoCoderResponse geocoder(GeoCoderRequest geoCoderRequest)
        throws NoSuchAlgorithmException, IOException, KeyManagementException {
        Map<String, String> keyWordMap = Maps.newHashMap();
        keyWordMap.put("keyWord", geoCoderRequest.getKeyWord());
        String ds = ChinkFastJson2Utils.toJsonString(keyWordMap);
        String url = "http://api.tianditu.gov.cn/geocoder?ds=" + ds + "&tk=" + geoCoderRequest.getTk();
        final HttpResponse httpResponse = CHINK_OKHTTP_V2_UTILS.doHttpGet(url, false);
        GeoCoderResponse geoCoderResponse = new GeoCoderResponse();
        if (httpResponse.getStatus().getCode() == 200) {
            return JSON.parseObject(httpResponse.getResult().getBody(), GeoCoderResponse.class);
        } else {
            geoCoderResponse.setStatus(Convert.toStr(httpResponse.getStatus().getCode()));
            geoCoderResponse.setMsg(httpResponse.getStatus().getMessage());
        }
        return geoCoderResponse;
    }
}
