package com.liuchink.chinkutils.wechat.mini.security;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.Date;
import java.util.Map;

import com.google.common.collect.Maps;
import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.wechat.common.ChinkWeChatSendRequestUtils;
import com.liuchink.chinkutils.wechat.security.bean.WeChatAccessTokenResp;

import lombok.extern.slf4j.Slf4j;

/**
 * 微信accessToken工具类
 *
 * @author liugang
 * @since 2018/1/4 13:28
 */
@Slf4j
public class ChinkWeChatMiniAccessTokenUtils {

    private ChinkWeChatMiniAccessTokenUtils() {}

    /**
     * AccessToken
     *
     * @param appId appId
     * @param appSecret appSecret
     * @return java.lang.String
     * @throws IOException IOException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @throws InstantiationException InstantiationException
     * @throws IllegalAccessException IllegalAccessException
     * @author liugang
     * @since 2020/11/16 15:45
     */

    public static WeChatAccessTokenResp createAccessToken(String appId, String appSecret) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/token?grant_type=client_credential&appid=" + appId + "&secret="
            + appSecret;
        WeChatAccessTokenResp weChatAccessTokenResp = ChinkWeChatSendRequestUtils
            .sendGetRequest(WeChatAccessTokenResp.class, url, "<chink工具包-安全模块-微信AccessToken>");
        weChatAccessTokenResp.setAddTime(new Date());
        return weChatAccessTokenResp;
    }

    /**
     * StableAccessToken
     *
     * @param appId appId
     * @param appSecret appSecret
     * @return java.lang.String
     * @throws IOException IOException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @throws InstantiationException InstantiationException
     * @throws IllegalAccessException IllegalAccessException
     * @author liugang
     * @since 2020/11/16 15:45
     */
    public static WeChatAccessTokenResp createStableAccessToken(String appId, String appSecret,
                                                                boolean forceRefresh) throws IOException, NoSuchAlgorithmException, KeyManagementException,
        InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/stable_token";
        Map<String, Object> map = Maps.newHashMap();
        map.put("grant_type", "client_credential");
        map.put("appid", appId);
        map.put("secret", appSecret);
        map.put("force_refresh", forceRefresh);
        WeChatAccessTokenResp weChatAccessTokenResp =
            ChinkWeChatSendRequestUtils.sendPostRequest(WeChatAccessTokenResp.class, url,
                ChinkFastJson2Utils.toJsonString(map), "<chink工具包-安全模块-微信StableAccessToken>");
        weChatAccessTokenResp.setAddTime(new Date());
        return weChatAccessTokenResp;
    }

    /**
     * StableAccessToken
     *
     * @param appId appId
     * @param appSecret appSecret
     * @return java.lang.String
     * @throws IOException IOException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @throws InstantiationException InstantiationException
     * @throws IllegalAccessException IllegalAccessException
     * @author liugang
     * @since 2020/11/16 15:45
     */
    public static WeChatAccessTokenResp createStableAccessToken(String appId, String appSecret) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/stable_token";
        Map<String, Object> map = Maps.newHashMap();
        map.put("grant_type", "client_credential");
        map.put("appid", appId);
        map.put("secret", appSecret);
        WeChatAccessTokenResp weChatAccessTokenResp =
            ChinkWeChatSendRequestUtils.sendPostRequest(WeChatAccessTokenResp.class, url,
                ChinkFastJson2Utils.toJsonString(map), "<chink工具包-安全模块-微信StableAccessToken>");
        weChatAccessTokenResp.setAddTime(new Date());
        return weChatAccessTokenResp;
    }
}
