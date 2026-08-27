package com.liuchink.chinkutils.wechat.comment;

import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.wechat.comment.bean.*;
import com.liuchink.chinkutils.wechat.common.ChinkWeChatSendRequestUtils;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

/**
 * @author liugang
 * @since 2026/8/27 8:31
 */
@Slf4j
public class ChinkWeChatCommentUtils {
    private ChinkWeChatCommentUtils() {

    }

    /**
     *
     * 打开已群发文章评论
     *
     * @param accessToken accessToken
     * @param weChatCommentOpenArticleReq weChatCommentOpenArticleReq
     *
     * @return com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp openArticleComment(String accessToken,
        WeChatCommentOpenArticleReq weChatCommentOpenArticleReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/comment/open?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatCommentOpenArticleReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatCommonResp.class, url, postValue,
            "chinkUtils-comment-open");
    }

    /**
     * 查看指定文章的评论数据
     *
     * @param accessToken accessToken
     * @param weChatCommentListReq 请求参数
     * @return 评论列表响应
     * @throws IOException ...
     */
    public static WeChatCommentListResp listComment(String accessToken, WeChatCommentListReq weChatCommentListReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/comment/list?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatCommentListReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatCommentListResp.class, url, postValue,
            "chinkUtils-comment-list");
    }

    /**
     * 关闭已群发文章评论
     *
     * @param accessToken accessToken
     * @param weChatCommentCloseReq 请求参数
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp closeArticleComment(String accessToken, WeChatCommentCloseReq weChatCommentCloseReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/comment/close?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatCommentCloseReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatCommonResp.class, url, postValue,
            "chinkUtils-comment-close");
    }

    /**
     * 评论标记精选
     *
     * @param accessToken accessToken
     * @param weChatCommentMarkElectReq 请求参数
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp markElectComment(String accessToken,
        WeChatCommentMarkElectReq weChatCommentMarkElectReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/comment/markelect?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatCommentMarkElectReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatCommonResp.class, url, postValue,
            "chinkUtils-comment-markelect");
    }

    /**
     * 评论取消精选
     *
     * @param accessToken accessToken
     * @param weChatCommentUnmarkElectReq 请求参数
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp unmarkElectComment(String accessToken,
        WeChatCommentUnmarkElectReq weChatCommentUnmarkElectReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/comment/unmarkelect?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatCommentUnmarkElectReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatCommonResp.class, url, postValue,
            "chinkUtils-comment-unmarkelect");
    }

    /**
     * 删除评论
     *
     * @param accessToken accessToken
     * @param weChatCommentDeleteReq 请求参数
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp deleteComment(String accessToken, WeChatCommentDeleteReq weChatCommentDeleteReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/comment/delete?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatCommentDeleteReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatCommonResp.class, url, postValue,
            "chinkUtils-comment-delete");
    }

    /**
     * 回复评论
     *
     * @param accessToken accessToken
     * @param weChatCommentReplyAddReq 请求参数
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp replyComment(String accessToken, WeChatCommentReplyAddReq weChatCommentReplyAddReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/comment/reply/add?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatCommentReplyAddReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatCommonResp.class, url, postValue,
            "chinkUtils-comment-reply-add");
    }

    /**
     * 删除回复
     *
     * @param accessToken accessToken
     * @param weChatCommentDeleteReplyReq 请求参数
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp deleteReplyComment(String accessToken,
        WeChatCommentDeleteReplyReq weChatCommentDeleteReplyReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/comment/reply/delete?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatCommentDeleteReplyReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatCommonResp.class, url, postValue,
            "chinkUtils-comment-reply-delete");
    }
}
