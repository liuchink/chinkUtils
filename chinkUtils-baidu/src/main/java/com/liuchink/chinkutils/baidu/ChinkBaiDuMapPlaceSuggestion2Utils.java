package com.liuchink.chinkutils.baidu;

import cn.hutool.core.convert.Convert;
import cn.hutool.core.text.CharSequenceUtil;
import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.TypeReference;
import com.liuchink.chinkutils.baidu.bean.suggestion.PlaceSuggestionReq;
import com.liuchink.chinkutils.baidu.bean.suggestion.PlaceSuggestionResp;
import com.liuchink.chinkutils.baidu.bean.suggestion.PlaceSuggestionRespResult;
import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.net.ChinkOkHttpV2Utils;
import com.liuchink.chinkutils.net.bean.HttpResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;

/**
 * 地点输入提示V2.0
 *
 * @author liugang
 * @since 2020/9/21 15:35
 */
@Slf4j
public class ChinkBaiDuMapPlaceSuggestion2Utils {
    private static final ChinkOkHttpV2Utils CHINK_OKHTTP_V2_UTILS = new ChinkOkHttpV2Utils();

    private ChinkBaiDuMapPlaceSuggestion2Utils() {

    }

    /**
     * 地点输入提示
     *
     * @param placeSuggestionReq placeSuggestionReq
     * @return com.liuchink.chinkutils.baidu.map.bean.placesearch.PlaceSearchResponse
     * @author liugang
     * @since 2020/9/21 15:48
     */
    public static PlaceSuggestionResp<PlaceSuggestionRespResult> suggestion(PlaceSuggestionReq placeSuggestionReq)
        throws NoSuchAlgorithmException, IOException, KeyManagementException {
        StringBuilder url = new StringBuilder("https://api.map.baidu.com/place/v2/suggestion?");
        for (Map.Entry<String, Object> stringEntry : JSON
            .parseObject(ChinkFastJson2Utils.toJsonString(placeSuggestionReq)).entrySet()) {
            if (StringUtils.isNotBlank(Convert.toStr(stringEntry.getValue()))) {
                url.append(stringEntry.getKey()).append("=").append(stringEntry.getValue()).append("&");
            }
        }
        String postUrl = CharSequenceUtil.removeSuffix(url, "&");
        log.debug("chinkUtils-baiduMap-suggestion-req：{}", postUrl);
        HttpResponse httpResponse = CHINK_OKHTTP_V2_UTILS.doHttpGet(postUrl, false);
        PlaceSuggestionResp<PlaceSuggestionRespResult> placeSuggestionBaseResp = new PlaceSuggestionResp<>();
        log.debug("chinkUtils-baiduMap-suggestion-resp：{}", httpResponse.getResult().getBody());
        if (httpResponse.getStatus().getCode() == 200) {
            if ("json".equals(placeSuggestionReq.getOutput())) {
                placeSuggestionBaseResp = JSON.parseObject(httpResponse.getResult().getBody(),
                    new TypeReference<PlaceSuggestionResp<PlaceSuggestionRespResult>>() {});
            } else {
                placeSuggestionBaseResp.setXmlResult(httpResponse.getResult().getBody());
            }
        } else {
            placeSuggestionBaseResp.setStatus(httpResponse.getStatus().getCode());
            placeSuggestionBaseResp.setMessage("网络请求错误");
        }
        return placeSuggestionBaseResp;
    }

}
