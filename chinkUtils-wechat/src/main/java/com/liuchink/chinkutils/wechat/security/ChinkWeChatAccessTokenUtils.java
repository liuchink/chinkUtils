package com.liuchink.chinkutils.wechat.security;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.Date;
import java.util.Map;

import com.google.common.collect.Maps;
import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.wechat.common.ChinkWeChatSendRequestUtils;
import com.liuchink.chinkutils.wechat.security.bean.WeChatAccessTokenResp;
import com.liuchink.chinkutils.wechat.security.bean.WeChatApiTicketResp;
import com.liuchink.chinkutils.wechat.security.bean.WeChatJsApiTicketResp;

import lombok.extern.slf4j.Slf4j;

/**
 * 微信accessToken工具类
 *
 * @author liugang
 * @since 2018/1/4 13:28
 */
@Slf4j
public class ChinkWeChatAccessTokenUtils {

    private ChinkWeChatAccessTokenUtils() {}

    /**
     * AccessToken
     *
     * @param appId appId
     * @param appSecret appSecret
     * @throws IOException IOException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @throws InstantiationException InstantiationException
     * @throws IllegalAccessException IllegalAccessException
     * @return java.lang.String
     * @author liugang
     * @since 2020/11/16 15:45
     */

    public static WeChatAccessTokenResp createAccessToken(String appId, String appSecret) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/token?grant_type=client_credential&appid=" + appId + "&secret="
            + appSecret;
        WeChatAccessTokenResp weChatAccessTokenResp = ChinkWeChatSendRequestUtils
            .sendGetRequest(WeChatAccessTokenResp.class, url, "chinkUtils-wechat-token-createAccessToken");
        weChatAccessTokenResp.setAddTime(new Date());
        return weChatAccessTokenResp;
    }

    public static WeChatAccessTokenResp createStableAccessToken(String appId, String appSecret, boolean forceRefresh)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/stable_token";
        Map<String, Object> map = Maps.newHashMap();
        map.put("appid", appId);
        map.put("secret", appSecret);
        map.put("grant_type", "client_credential");
        map.put("force_refresh", forceRefresh);
        WeChatAccessTokenResp weChatAccessTokenResp =
            ChinkWeChatSendRequestUtils.sendPostRequest(WeChatAccessTokenResp.class, url,
                ChinkFastJson2Utils.toJsonString(map), "chinkUtils-wechat-token-createStableAccessToken");
        weChatAccessTokenResp.setAddTime(new Date());
        return weChatAccessTokenResp;
    }

    /**
     * ApiTicket(卡券)
     *
     * @param accessToken accessToken
     * @throws IOException IOException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @throws InstantiationException InstantiationException
     * @throws IllegalAccessException IllegalAccessException
     * @return com.liuchink.chinkutils.wechat.login.bean.AccessTokenResponse
     * @author liugang
     * @since 2020/11/16 15:45
     */
    public static WeChatApiTicketResp createApiTicket(String accessToken) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/ticket/getticket?access_token=" + accessToken + "&type=wx_card";
        WeChatApiTicketResp weChatApiTicketResponse = ChinkWeChatSendRequestUtils
            .sendGetRequest(WeChatApiTicketResp.class, url, "chinkUtils-wechat-token-createApiTicket");
        weChatApiTicketResponse.setAddTime(new Date());
        return weChatApiTicketResponse;
    }

    /**
     * JsApiTicket
     *
     * @param accessToken accessToken
     * @throws IOException IOException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @throws InstantiationException InstantiationException
     * @throws IllegalAccessException IllegalAccessException
     * @return java.lang.String
     * @author liugang
     * @since 2020/11/16 15:45
     */

    public static WeChatJsApiTicketResp createJsApiTicket(String accessToken) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        // 获取jsapi_ticket
        String url = "https://api.weixin.qq.com/cgi-bin/ticket/getticket?access_token=" + accessToken + "&type=jsapi";
        WeChatJsApiTicketResp weChatJsApiTicketResp = ChinkWeChatSendRequestUtils
            .sendGetRequest(WeChatJsApiTicketResp.class, url, "chinkUtils-wechat-token-createJsApiTicket");
        weChatJsApiTicketResp.setAddTime(new Date());
        return weChatJsApiTicketResp;
    }

}
