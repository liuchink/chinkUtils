package com.liuchink.chinkutils.wechat.mini.user;

import com.google.common.collect.Maps;
import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.wechat.mini.common.ChinkWeChatMiniSendRequestUtils;
import com.liuchink.chinkutils.wechat.mini.user.bean.*;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;

/**
 * 用户
 *
 * @author liugang
 * @since 2018/1/4 13:28
 */
@Slf4j
public class ChinkWeChatMiniUserUtils {

    private ChinkWeChatMiniUserUtils() {}

    /**
     *
     * 获得插件用户标志凭证
     *
     * @param accessToken accessToken
     * @param code code
     *
     * @return com.liuchink.hcutils.wechat.mini.auth.bean.GetPluginOpenPidResp
     * @author liugang
     * @since 2021/12/28 13:07
     */
    public static WeChatMiniGetPluginOpenPidResp getPluginOpenPid(String accessToken, String code)
        throws NoSuchAlgorithmException, IOException, KeyManagementException, IllegalAccessException,
        InstantiationException, InvocationTargetException, NoSuchMethodException {
        String url = "https://api.weixin.qq.com/wxa/getpluginopenpid?access_token=" + accessToken;
        Map<String, String> map = Maps.newHashMap();
        map.put("code", code);
        String body = ChinkFastJson2Utils.toJsonString(map);
        return ChinkWeChatMiniSendRequestUtils.sendPostRequest(WeChatMiniGetPluginOpenPidResp.class, url, body,
            "chinkUtils-wechatMini-getPluginOpenPid");
    }

    /**
     * 检查加密信息
     *
     * @param accessToken accessToken
     * @param encryptedMsgHash encryptedMsgHash
     *
     * @return com.liuchink.hcutils.wechat.mini.auth.bean.CheckEncryptedDataResp
     * @author liugang
     * @since 2021/12/28 11:08
     */
    public static WeChatMiniCheckEncryptedDataResp checkEncryptedData(String accessToken, String encryptedMsgHash)
        throws NoSuchAlgorithmException, IOException, KeyManagementException, IllegalAccessException,
        InstantiationException, InvocationTargetException, NoSuchMethodException {
        String url = "https://api.weixin.qq.com/wxa/business/checkencryptedmsg?access_token=" + accessToken;
        return ChinkWeChatMiniSendRequestUtils.sendPostRequest(WeChatMiniCheckEncryptedDataResp.class, url,
            encryptedMsgHash, "chinkUtils-wechatMini-checkEncryptedData");
    }

    /**
     *
     * 获取该用户的UnionId
     *
     * @param accessToken accessToken
     * @param openid openid
     *
     * @return com.liuchink.hcutils.wechat.mini.auth.bean.GetPaidUnionIdResp
     * @author liugang
     * @since 2021/12/28 11:12
     */
    public static WeChatMiniGetPaidUnionIdResp getPaidUnionId(String accessToken, String openid)
        throws NoSuchAlgorithmException, IOException, KeyManagementException, IllegalAccessException,
        InstantiationException, InvocationTargetException, NoSuchMethodException {
        String url = "https://api.weixin.qq.com/wxa/getpaidunionid?access_token=" + accessToken + "&openid=" + openid;
        return ChinkWeChatMiniSendRequestUtils.sendGetRequest(WeChatMiniGetPaidUnionIdResp.class, url,
            "chinkUtils-wechatMini-getPaidUnionId");
    }

    /**
     *
     * 获取用户encryptKey
     *
     * @param weChatMiniGetUserEncryptKey getUserEncryptKeyReq
     *
     * @return com.liuchink.chinkutils.wechat.mini.auth.bean.GetUserEncryptKeyResp
     * @author liugang
     * @since 2022/12/5 10:21
     */
    public static WeChatMiniGetUserEncryptKeyResp
        getUserEncryptKey(WeChatMiniGetUserEncryptKey weChatMiniGetUserEncryptKey)
            throws NoSuchAlgorithmException, IOException, KeyManagementException, IllegalAccessException,
            InstantiationException, InvocationTargetException, NoSuchMethodException {
        String url = "https://api.weixin.qq.com/wxa/business/getuserencryptkey?access_token="
            + weChatMiniGetUserEncryptKey.getAccessToken();
        String body = ChinkFastJson2Utils.toJsonString(weChatMiniGetUserEncryptKey);
        return ChinkWeChatMiniSendRequestUtils.sendPostRequest(WeChatMiniGetUserEncryptKeyResp.class, url, body,
            "chinkUtils-wechatMini-getUserEncryptKey");
    }

    /**
     * 获取用户手机号
     *
     * @param accessToken accessToken
     * @param code code
     *
     * @return com.liuchink.hcutils.wechat.mini.auth.bean.CheckEncryptedDataResp
     * @author liugang
     * @since 2021/12/28 11:08
     */
    public static WeChatMiniGetUserPhoneNumberResp getUserPhoneNumber(String accessToken, String code)
        throws NoSuchAlgorithmException, IOException, KeyManagementException, IllegalAccessException,
        InstantiationException, InvocationTargetException, NoSuchMethodException {
        String url = "https://api.weixin.qq.com/wxa/business/getuserphonenumber?access_token=" + accessToken;
        Map<String, String> map = Maps.newHashMap();
        map.put("code", code);
        String body = ChinkFastJson2Utils.toJsonString(map);
        return ChinkWeChatMiniSendRequestUtils.sendPostRequest(WeChatMiniGetUserPhoneNumberResp.class, url, body,
            "chinkUtils-wechatMini-getUserPhoneNumber");
    }
}
