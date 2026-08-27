package com.liuchink.chinkutils.wechat.mini.work;

import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.wechat.common.ChinkWeChatSendRequestUtils;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;
import com.liuchink.chinkutils.wechat.mini.work.bean.WeChatBindKfWorkReq;
import com.liuchink.chinkutils.wechat.mini.work.bean.WeChatGetKfWorkBoundResp;
import com.liuchink.chinkutils.wechat.mini.work.bean.WeChatUnbindKfWorkReq;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

/**
 * @author liugang
 * @since 2026/8/27 8:31
 */
@Slf4j
public class ChinkWeChatMiniWorkUtils {
    private ChinkWeChatMiniWorkUtils() {}

    /**
     * 查询小程序的微信客服绑定情况
     *
     * @param accessToken accessToken
     * @return 微信客服绑定情况响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetKfWorkBoundResp getKfWorkBound(String accessToken) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/customservice/work/get?access_token=" + accessToken;
        return ChinkWeChatSendRequestUtils.sendGetRequest(WeChatGetKfWorkBoundResp.class, url,
            "chinkUtils-customservice-work-get");
    }

    /**
     * 绑定微信客服
     *
     * @param accessToken accessToken
     * @param weChatBindKfWorkReq 请求参数
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp bindKfWork(String accessToken, WeChatBindKfWorkReq weChatBindKfWorkReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/customservice/work/bind?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatBindKfWorkReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatCommonResp.class, url, postValue,
            "chinkUtils-customservice-work-bind");
    }

    /**
     * 解除绑定微信客服
     *
     * @param accessToken accessToken
     * @param weChatUnbindKfWorkReq 请求参数
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp unbindKfWork(String accessToken, WeChatUnbindKfWorkReq weChatUnbindKfWorkReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/customservice/work/unbind?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatUnbindKfWorkReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatCommonResp.class, url, postValue,
            "chinkUtils-customservice-work-unbind");
    }
}