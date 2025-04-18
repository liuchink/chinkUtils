package com.liuchink.chinkutils.wechat.fans;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Map;

import com.google.common.collect.Maps;
import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.wechat.common.ChinkWeChatSendRequestUtils;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;
import com.liuchink.chinkutils.wechat.fans.bean.user.*;

import lombok.extern.slf4j.Slf4j;

/**
 * 微信粉丝工具类
 *
 * @author liugang
 * @since 2020/12/28 9:43 2018/1/4 13:24
 */
@Slf4j
public final class ChinkWeChatFansInfoUtils {

    private ChinkWeChatFansInfoUtils() {}

    /**
     * 获取微信粉丝信息
     *
     * @param accessToken accessToken
     * @param openId openId
     * @throws IOException IOException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @throws InstantiationException InstantiationException
     * @throws IllegalAccessException IllegalAccessException
     * @return com.liuchink.chinkutils.fans.info.bean.WeChatFansInfoResponse
     * @author liugang
     * @since 2020/12/28 9:43
     */

    public static WeChatFansInfoResp getUserInfo(String accessToken, String openId) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/user/info?access_token=" + accessToken + "&openid=" + openId
            + "&lang=zh_CN";
        return ChinkWeChatSendRequestUtils.sendGetRequest(WeChatFansInfoResp.class, url,
            "chinkUtils-wechat-fans-getUserInfo>");
    }

    /**
     * 获取微信粉丝信息
     *
     * @param accessToken accessToken
     * @param openId openId
     * @throws IOException IOException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @throws InstantiationException InstantiationException
     * @throws IllegalAccessException IllegalAccessException
     * @return com.liuchink.chinkutils.fans.info.bean.WeChatFansInfoResponse
     * @author liugang
     * @since 2020/12/28 9:43
     */

    public static WeChatFansInfoSnsResp getUserInfoSns(String accessToken, String openId) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String url =
            "https://api.weixin.qq.com/sns/userinfo?access_token=" + accessToken + "&openid=" + openId + "&lang=zh_CN";
        return ChinkWeChatSendRequestUtils.sendGetRequest(WeChatFansInfoSnsResp.class, url,
            "chinkUtils-wechat-fans-getUserInfoSns>");
    }

    /**
     * 根据OAuth2.0的Code获取OpenId信息
     *
     * @param appId appid
     * @param appSecret appSecret
     * @param code code
     * @throws IOException IOException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @throws InstantiationException InstantiationException
     * @throws IllegalAccessException IllegalAccessException
     * @return com.liuchink.chinkutils.login.bean.OAuthCodeInfo
     * @author liugang
     * @since 2020/12/28 9:43
     */

    public static WeChatOauthCodeInfoResp getOpenIdByCode(String appId, String appSecret, String code)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/sns/oauth2/access_token?appid=" + appId + "&secret=" + appSecret
            + "&code=" + code + "&grant_type=authorization_code";
        return ChinkWeChatSendRequestUtils.sendGetRequest(WeChatOauthCodeInfoResp.class, url,
            "chinkUtils-wechat-fans-getOpenIdByCode>");
    }

    /**
     * 获取用户列表
     *
     * @param accessToken accessToken
     * @param nextOpenid nextOpenid
     * @throws IOException IOException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @throws InstantiationException InstantiationException
     * @throws IllegalAccessException IllegalAccessException
     * @return com.liuchink.chinkutils.login.bean.OAuthCodeInfo
     * @author liugang
     * @since 2020/12/28 9:43
     */

    public static WeChatFansListResp getFansList(String accessToken, String nextOpenid) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String url =
            "https://api.weixin.qq.com/cgi-bin/user/get?access_token=" + accessToken + "&next_openid=" + nextOpenid;
        return ChinkWeChatSendRequestUtils.sendGetRequest(WeChatFansListResp.class, url,
            "chinkUtils-wechat-fans-getFansList>");
    }

    /**
     * 批量获取用户基本信息
     *
     * @param accessToken accessToken
     * @return com.liuchink.chinkutils.login.bean.OAuthCodeInfo
     * @throws IOException IOException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @throws InstantiationException InstantiationException
     * @throws IllegalAccessException IllegalAccessException
     * @author liugang
     * @since 2020/12/28 9:43
     */

    public static WeChatFansBatchGetResp batchGet(String accessToken, WeChatFansBatchGet weChatFansBatchGet)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {

        String url = "https://api.weixin.qq.com/cgi-bin/user/info/batchget?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatFansBatchGet);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatFansBatchGetResp.class, url, postValue,
            "chinkUtils-wechat-fans-batchGet>");
    }

    /**
     * 拉黑用户
     *
     * @param accessToken accessToken
     * @return com.liuchink.chinkutils.login.bean.OAuthCodeInfo
     * @throws IOException IOException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @throws InstantiationException InstantiationException
     * @throws IllegalAccessException IllegalAccessException
     * @author liugang
     * @since 2020/12/28 9:43
     */

    public static WeChatCommonResp batchBlackList(String accessToken, List<String> listOpenId) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/tags/members/batchblacklist?access_token=" + accessToken;
        Map<String, List<String>> map = Maps.newHashMap();
        map.put("openid_list", listOpenId);
        String postValue = ChinkFastJson2Utils.toJsonString(map);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatCommonResp.class, url, postValue,
            "chinkUtils-wechat-fans-batchBlackList>");
    }

    /**
     * 取消拉黑用户
     *
     * @param accessToken accessToken
     * @return com.liuchink.chinkutils.login.bean.OAuthCodeInfo
     * @throws IOException IOException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @throws InstantiationException InstantiationException
     * @throws IllegalAccessException IllegalAccessException
     * @author liugang
     * @since 2020/12/28 9:43
     */

    public static WeChatCommonResp batchUnBlackList(String accessToken, List<String> listOpenId) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/tags/members/batchunblacklist?access_token=" + accessToken;
        Map<String, List<String>> map = Maps.newHashMap();
        map.put("openid_list", listOpenId);
        String postValue = ChinkFastJson2Utils.toJsonString(map);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatCommonResp.class, url, postValue,
            "chinkUtils-wechat-fans-batchUnBlackList>");
    }

    /**
     * 拉黑用户列表
     *
     * @param accessToken accessToken
     * @return com.liuchink.chinkutils.login.bean.OAuthCodeInfo
     * @throws IOException IOException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @throws InstantiationException InstantiationException
     * @throws IllegalAccessException IllegalAccessException
     * @author liugang
     * @since 2020/12/28 9:43
     */

    public static WeChatGetBlackListResp getBlackList(String accessToken, String openId) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/tags/members/getblacklist?access_token=" + accessToken;
        Map<String, String> map = Maps.newHashMap();
        map.put("begin_openid", openId);
        String postValue = ChinkFastJson2Utils.toJsonString(map);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatGetBlackListResp.class, url, postValue,
            "chinkUtils-wechat-fans-getBlackList>");
    }
}
