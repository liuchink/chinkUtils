package com.liuchink.chinkutils.wechat.qrcode;

import com.google.common.collect.Maps;
import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.wechat.common.ChinkWeChatSendRequestUtils;
import com.liuchink.chinkutils.wechat.qrcode.bean.WeChatQr;
import com.liuchink.chinkutils.wechat.qrcode.bean.WeChatQrResp;
import com.liuchink.chinkutils.wechat.qrcode.bean.WeChatShortUrlResp;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;

/**
 * 微信短连接生成类
 *
 * @author liuchink
 * @since 2020/12/28 9:43 2018/1/4 14:54
 */
@Slf4j
public class ChinkWeChatQrUtils {

    private ChinkWeChatQrUtils() {

    }

    /**
     * 微信获取带参二维码
     *
     * @param accessToken accessToken
     * @param weChatQr weChatQr
     * @throws IOException IOException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @throws InstantiationException InstantiationException
     * @throws IllegalAccessException IllegalAccessException
     * @return com.liuchink.chinkutils.wechat.qrcode.bean.WeChatQrResult
     * @author liuchink
     * @since 2020/12/28 9:43
     */
    public static WeChatQrResp getWeChatParamQr(String accessToken, WeChatQr weChatQr) throws Exception {
        String url = "https://api.weixin.qq.com/cgi-bin/qrcode/create?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(weChatQr);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatQrResp.class, url, postValue,
            "chinkUtils-wechat-qrcode-getWeChatParamQr");
    }

    /**
     * 微信长连接转短连接
     *
     * @param accessToken access_token
     * @param url url
     * @throws IOException IOException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @throws InstantiationException InstantiationException
     * @throws IllegalAccessException IllegalAccessException
     * @return com.liuchink.chinkutils.qrcode.bean.ShortUrlResult
     * @author liuchink
     * @since 2020/12/28 9:43
     */
    public static WeChatShortUrlResp getWeChatShortUrl(String accessToken, String url) throws Exception {
        String postUrl = "https://api.weixin.qq.com/cgi-bin/shorturl?access_token=" + accessToken;
        Map<String, Object> dateMap = Maps.newHashMap();
        dateMap.put("access_token", accessToken);
        dateMap.put("action", "long2short");
        dateMap.put("long_url", url);
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(dateMap);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatShortUrlResp.class, postUrl, postValue,
            "chinkUtils-wechat-qrcode-getWeChatShortUrl");
    }

}
