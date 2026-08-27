package com.liuchink.chinkutils.wechat.freepublish;

import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.wechat.common.ChinkWeChatSendRequestUtils;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;
import com.liuchink.chinkutils.wechat.freepublish.bean.*;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

/**
 * @author liugang
 * @since 2026/8/27 8:31
 */
@Slf4j
public class ChinkWeChatfreepublishUtils {
    private ChinkWeChatfreepublishUtils() {

    }

    /**
     * 获取已发布的消息列表
     *
     * @param accessToken accessToken
     * @param weChatFreePublishBatchGetReq 请求参数
     * @return 发布列表响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatFreePublishBatchGetResp batchGetFreePublish(String accessToken,
        WeChatFreePublishBatchGetReq weChatFreePublishBatchGetReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/freepublish/batchget?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatFreePublishBatchGetReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatFreePublishBatchGetResp.class, url, postValue,
            "chinkUtils-publish-batchget");
    }

    /**
     * 删除发布文章
     *
     * @param accessToken accessToken
     * @param weChatFreePublishDeleteReq 请求参数
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp deleteFreePublish(String accessToken,
        WeChatFreePublishDeleteReq weChatFreePublishDeleteReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/freepublish/delete?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatFreePublishDeleteReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatCommonResp.class, url, postValue,
            "chinkUtils-publish-delete");
    }

    /**
     * 发布状态查询
     *
     * @param accessToken accessToken
     * @param weChatFreePublishGetReq 请求参数
     * @return 发布状态响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatFreePublishGetResp getFreePublishStatus(String accessToken,
        WeChatFreePublishGetReq weChatFreePublishGetReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/freepublish/get?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatFreePublishGetReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatFreePublishGetResp.class, url, postValue,
            "chinkUtils-publish-get");
    }

    /**
     * 获取已发布图文信息
     *
     * @param accessToken accessToken
     * @param weChatFreePublishGetArticleReq 请求参数
     * @return 已发布图文信息响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatFreePublishGetArticleResp getFreePublishArticle(String accessToken,
        WeChatFreePublishGetArticleReq weChatFreePublishGetArticleReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/freepublish/getarticle?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatFreePublishGetArticleReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatFreePublishGetArticleResp.class, url, postValue,
            "chinkUtils-publish-getarticle");
    }

    /**
     * 发布草稿
     *
     * @param accessToken accessToken
     * @param weChatFreePublishSubmitReq 请求参数
     * @return 发布任务响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatFreePublishSubmitResp submitFreePublish(String accessToken,
        WeChatFreePublishSubmitReq weChatFreePublishSubmitReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/freepublish/submit?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatFreePublishSubmitReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatFreePublishSubmitResp.class, url, postValue,
            "chinkUtils-publish-submit");
    }

}
