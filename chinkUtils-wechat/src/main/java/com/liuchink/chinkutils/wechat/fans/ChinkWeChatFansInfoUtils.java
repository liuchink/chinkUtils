package com.liuchink.chinkutils.wechat.fans;

import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.wechat.common.ChinkWeChatSendRequestUtils;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;
import com.liuchink.chinkutils.wechat.fans.bean.user.*;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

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
     * 取消拉黑用户
     *
     * @param accessToken accessToken
     * @param weChatBatchUnblacklistReq 请求参数
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp batchUnblacklist(String accessToken,
        WeChatBatchUnblacklistReq weChatBatchUnblacklistReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/tags/members/batchunblacklist?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatBatchUnblacklistReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatCommonResp.class, url, postValue,
            "chinkUtils-user-blacklist-batchunblacklist");
    }

    /**
     * 获取公众号的黑名单列表
     *
     * @param accessToken accessToken
     * @param weChatGetBlacklistReq 请求参数
     * @return 黑名单列表响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetBlacklistResp getBlacklist(String accessToken, WeChatGetBlacklistReq weChatGetBlacklistReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/tags/members/getblacklist?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatGetBlacklistReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatGetBlacklistResp.class, url, postValue,
            "chinkUtils-user-blacklist-getblacklist");
    }

    /**
     * 获取用户基本信息（默认语言 zh_CN）
     *
     * @param accessToken accessToken
     * @param openId 用户 openid
     * @return 用户信息响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatUserInfoResp getUserInfo(String accessToken, String openId) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        return getUserInfo(accessToken, openId, "zh_CN");
    }

    /**
     * 获取用户基本信息（自定义语言）
     *
     * @param accessToken accessToken
     * @param openId 用户 openid
     * @param lang 语言（zh_CN 简体中文，zh_TW 繁体中文，en 英语）
     * @return 用户信息响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatUserInfoResp getUserInfo(String accessToken, String openId, String lang) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String encodedOpenId = URLEncoder.encode(openId, StandardCharsets.UTF_8.name());
        String url = "https://api.weixin.qq.com/cgi-bin/user/info?access_token=" + accessToken + "&openid="
            + encodedOpenId + "&lang=" + lang;
        return ChinkWeChatSendRequestUtils.sendGetRequest(WeChatUserInfoResp.class, url, "chinkUtils-user-info-get");
    }

    /**
     * 批量获取用户基本信息（最多100条）
     *
     * @param accessToken accessToken
     * @param weChatBatchGetUserInfoReq 请求参数
     * @return 批量用户信息响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatBatchGetUserInfoResp batchGetUserInfo(String accessToken,
        WeChatBatchGetUserInfoReq weChatBatchGetUserInfoReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/user/info/batchget?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatBatchGetUserInfoReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatBatchGetUserInfoResp.class, url, postValue,
            "chinkUtils-user-info-batchget");
    }

    /**
     * 获取关注用户列表（从头开始拉取）
     *
     * @param accessToken accessToken
     * @return 粉丝列表响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetFansResp getFans(String accessToken) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        return getFans(accessToken, null);
    }

    /**
     * 获取关注用户列表（指定 next_openid，用于分页拉取）
     *
     * @param accessToken accessToken
     * @param nextOpenId 上一批列表的最后一个OPENID，不填默认从头开始拉取
     * @return 粉丝列表响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetFansResp getFans(String accessToken, String nextOpenId) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        StringBuilder url =
            new StringBuilder("https://api.weixin.qq.com/cgi-bin/user/get?access_token=").append(accessToken);
        if (nextOpenId != null && !nextOpenId.isEmpty()) {
            url.append("&next_openid=").append(URLEncoder.encode(nextOpenId, StandardCharsets.UTF_8.name()));
        }
        return ChinkWeChatSendRequestUtils.sendGetRequest(WeChatGetFansResp.class, url.toString(),
            "chinkUtils-user-fans-get");
    }

    /**
     * 拉黑用户
     *
     * @param accessToken accessToken
     * @param weChatBatchBlacklistReq 请求参数
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp batchBlacklist(String accessToken, WeChatBatchBlacklistReq weChatBatchBlacklistReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/tags/members/batchblacklist?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatBatchBlacklistReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatCommonResp.class, url, postValue,
            "chinkUtils-user-blacklist-batchblacklist");
    }

    /**
     * 设置用户备注名
     *
     * @param accessToken accessToken
     * @param weChatUpdateRemarkReq 请求参数
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp updateRemark(String accessToken, WeChatUpdateRemarkReq weChatUpdateRemarkReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/user/info/updateremark?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatUpdateRemarkReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatCommonResp.class, url, postValue,
            "chinkUtils-user-info-updateremark");
    }

    /**
     * 转换openid（账号迁移场景）
     *
     * @param accessToken accessToken
     * @param weChatChangeOpenIdReq 请求参数
     * @return 转换结果响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatChangeOpenIdResp changeOpenId(String accessToken, WeChatChangeOpenIdReq weChatChangeOpenIdReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/changeopenid?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatChangeOpenIdReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatChangeOpenIdResp.class, url, postValue,
            "chinkUtils-migration-changeopenid");
    }
}
