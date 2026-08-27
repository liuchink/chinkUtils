package com.liuchink.chinkutils.wechat.mini.updatablemessage;

import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.wechat.common.ChinkWeChatSendRequestUtils;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;
import com.liuchink.chinkutils.wechat.mini.updatablemessage.bean.WeChatMiniCreateActivityIdResp;
import com.liuchink.chinkutils.wechat.mini.updatablemessage.bean.WeChatMiniSetChatToolMsgReq;
import com.liuchink.chinkutils.wechat.mini.updatablemessage.bean.WeChatMiniSetUpdatableMsgReq;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

/**
 * @author liugang
 * @since 2026/8/27 8:31
 */
@Slf4j
public class ChinkWeChatMiniUpdatableMessageUtils {
    private ChinkWeChatMiniUpdatableMessageUtils() {}

    /**
     * 创建 activity_id（通过 openid）
     *
     * @param accessToken accessToken
     * @param openId 用户 openid
     * @return 创建 activity_id 响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatMiniCreateActivityIdResp createActivityIdByOpenId(String accessToken, String openId)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        return createActivityId(accessToken, openId, null);
    }

    /**
     * 创建 activity_id（通过 unionid）
     *
     * @param accessToken accessToken
     * @param unionId 用户 unionid
     * @return 创建 activity_id 响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatMiniCreateActivityIdResp createActivityIdByUnionId(String accessToken, String unionId)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        return createActivityId(accessToken, null, unionId);
    }

    /**
     * 创建 activity_id（自定义 openid 和 unionid）
     *
     * @param accessToken accessToken
     * @param openId 用户 openid（与 unionid 二选一）
     * @param unionId 用户 unionid（与 openid 二选一）
     * @return 创建 activity_id 响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatMiniCreateActivityIdResp createActivityId(String accessToken, String openId, String unionId)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        StringBuilder url =
            new StringBuilder("https://api.weixin.qq.com/cgi-bin/message/wxopen/activityid/create?access_token=")
                .append(accessToken);

        if (openId != null && !openId.isEmpty()) {
            url.append("&openid=").append(URLEncoder.encode(openId, StandardCharsets.UTF_8.name()));
        }
        if (unionId != null && !unionId.isEmpty()) {
            url.append("&unionid=").append(URLEncoder.encode(unionId, StandardCharsets.UTF_8.name()));
        }

        return ChinkWeChatSendRequestUtils.sendGetRequest(WeChatMiniCreateActivityIdResp.class, url.toString(),
            "chinkUtils-mini-updatablemessage-createactivityid");
    }

    /**
     * 修改动态消息
     *
     * @param accessToken accessToken
     * @param weChatMiniSetUpdatableMsgReq 请求参数
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp setUpdatableMsg(String accessToken,
        WeChatMiniSetUpdatableMsgReq weChatMiniSetUpdatableMsgReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/message/wxopen/updatablemsg/send?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatMiniSetUpdatableMsgReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatCommonResp.class, url, postValue,
            "chinkUtils-mini-updatablemessage-set");
    }

    /**
     * 修改小程序聊天工具的动态卡片消息
     *
     * @param accessToken accessToken
     * @param weChatMiniSetChatToolMsgReq 请求参数
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp setChatToolMsg(String accessToken,
        WeChatMiniSetChatToolMsgReq weChatMiniSetChatToolMsgReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/message/wxopen/chattoolmsg/send?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatMiniSetChatToolMsgReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatCommonResp.class, url, postValue,
            "chinkUtils-mini-chattoolmsg-send");
    }
}