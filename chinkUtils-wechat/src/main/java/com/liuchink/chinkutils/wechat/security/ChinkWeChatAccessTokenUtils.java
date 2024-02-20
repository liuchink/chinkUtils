package com.liuchink.chinkutils.wechat.security;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.Date;

import com.liuchink.chinkutils.wechat.common.ChinkWeChatSendRequestUtils;
import com.liuchink.chinkutils.wechat.security.bean.WeChatAccessTokenResponse;
import com.liuchink.chinkutils.wechat.security.bean.WeChatApiTicketResponse;
import com.liuchink.chinkutils.wechat.security.bean.WeChatJsApiTicketResponse;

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

    public static WeChatAccessTokenResponse createAccessToken(String appId, String appSecret) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/token?grant_type=client_credential&appid=" + appId + "&secret="
            + appSecret;
        WeChatAccessTokenResponse weChatAccessTokenResponse = ChinkWeChatSendRequestUtils
            .sendGetRequest(WeChatAccessTokenResponse.class, url, "<chink工具包-安全模块-微信AccessToken>");
        weChatAccessTokenResponse.setAddTime(new Date());
        return weChatAccessTokenResponse;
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
    public static WeChatApiTicketResponse createApiTicket(String accessToken) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/ticket/getticket?access_token=" + accessToken + "&type=wx_card";
        WeChatApiTicketResponse weChatApiTicketResponse = ChinkWeChatSendRequestUtils
            .sendGetRequest(WeChatApiTicketResponse.class, url, "<chink工具包-安全模块-微信ApiTicket>");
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

    public static WeChatJsApiTicketResponse createJsApiTicket(String accessToken) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        // 获取jsapi_ticket
        String url = "https://api.weixin.qq.com/cgi-bin/ticket/getticket?access_token=" + accessToken + "&type=jsapi";
        WeChatJsApiTicketResponse weChatJsApiTicketResponse = ChinkWeChatSendRequestUtils
            .sendGetRequest(WeChatJsApiTicketResponse.class, url, "<chink工具包-安全模块-微信JsApiTicket>");
        weChatJsApiTicketResponse.setAddTime(new Date());
        return weChatJsApiTicketResponse;
    }

}
