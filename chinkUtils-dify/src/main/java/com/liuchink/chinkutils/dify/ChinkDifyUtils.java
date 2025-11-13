package com.liuchink.chinkutils.dify;

import cn.hutool.core.io.FileUtil;
import com.alibaba.fastjson2.JSON;
import com.google.common.collect.Maps;
import com.google.common.net.HttpHeaders;
import com.liuchink.chinkutils.dify.bean.*;
import com.liuchink.chinkutils.net.ChinkOkHttpV2Utils;
import com.liuchink.chinkutils.net.bean.HttpResponse;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;

/**
 * @author liugang
 * @since 2025/11/12 10:49
 */
@Slf4j
public class ChinkDifyUtils {

    /**
     *
     * 文件上传
     *
     * @param url url
     * @param apiKey apiKey
     * @param fileUploadReq fileUploadReq
     *
     * @return com.liuchink.chinkutils.dify.bean.FileUploadResp
     * @author liugang
     * @since 2025/11/12 11:32
     */
    public static FileUploadResp uploadFile(String url, String apiKey, FileUploadReq fileUploadReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException {
        ChinkOkHttpV2Utils chinkOkHttpV2Utils = new ChinkOkHttpV2Utils();
        Map<String, String> headerMap = Maps.newHashMap();
        headerMap.put(HttpHeaders.AUTHORIZATION, "Bearer " + apiKey);
        Map<String, String> reqMap = Maps.newHashMap();
        reqMap.put("user", fileUploadReq.getUser());
        final HttpResponse httpResponse =
            chinkOkHttpV2Utils.uploadFileByte(url, FileUtil.readBytes(fileUploadReq.getFile()), "file",
                fileUploadReq.getFile().getName(), reqMap, headerMap, false);
        log.debug("dify-uploadFile-resp:{}", httpResponse.getResult().getBody());
        return JSON.parseObject(httpResponse.getResult().getBody(), FileUploadResp.class);
    }

    public static void filePreview(String url, String apiKey)
        throws IOException, NoSuchAlgorithmException, KeyManagementException {
        ChinkOkHttpV2Utils chinkOkHttpV2Utils = new ChinkOkHttpV2Utils();
        Map<String, String> headerMap = Maps.newHashMap();
        headerMap.put(HttpHeaders.AUTHORIZATION, "Bearer " + apiKey);
        final HttpResponse httpResponse = chinkOkHttpV2Utils.doHttpGet(url, null, headerMap, false);
        log.debug("dify-filePreview-resp:{}", httpResponse.getResult().getBody());
    }

    /**
     *
     * 停止响应
     *
     * @param url url
     * @param apiKey apiKey
     * @param stopMessageReq stopMessageReq
     *
     * @return com.liuchink.chinkutils.dify.bean.StopMessageResp
     * @author liugang
     * @since 2025/11/12 13:45
     */
    public static StopMessageResp stopMessage(String url, String apiKey, StopMessageReq stopMessageReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException {
        ChinkOkHttpV2Utils chinkOkHttpV2Utils = new ChinkOkHttpV2Utils();
        Map<String, String> headerMap = Maps.newHashMap();
        headerMap.put(HttpHeaders.AUTHORIZATION, "Bearer " + apiKey);
        String reqBody = JSON.toJSONString(stopMessageReq);
        log.debug("dify-stopMessage-req:{}", reqBody);
        final HttpResponse httpResponse = chinkOkHttpV2Utils.doHttpPost(url, reqBody, headerMap, false);
        log.debug("dify-stopMessage-resp:{}", httpResponse.getResult().getBody());
        return JSON.parseObject(httpResponse.getResult().getBody(), StopMessageResp.class);
    }

    /**
     *
     * 消息反馈（点赞）
     *
     * @param url url
     * @param apiKey apiKey
     * @param feedbacksReq feedbacksReq
     *
     * @return com.liuchink.chinkutils.dify.bean.FeedbacksResp
     * @author liugang
     * @since 2025/11/12 13:45
     */
    public static FeedbacksResp feedbacks(String url, String apiKey, FeedbacksReq feedbacksReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException {
        ChinkOkHttpV2Utils chinkOkHttpV2Utils = new ChinkOkHttpV2Utils();
        Map<String, String> headerMap = Maps.newHashMap();
        headerMap.put(HttpHeaders.AUTHORIZATION, "Bearer " + apiKey);
        String reqBody = JSON.toJSONString(feedbacksReq);
        log.debug("dify-feedbacks-req:{}", reqBody);
        final HttpResponse httpResponse = chinkOkHttpV2Utils.doHttpPost(url, reqBody, headerMap, false);
        log.debug("dify-feedbacks-resp:{}", httpResponse.getResult().getBody());
        return JSON.parseObject(httpResponse.getResult().getBody(), FeedbacksResp.class);
    }

    /**
     *
     * 获取APP的消息点赞和反馈
     *
     * @param url url
     * @param apiKey apiKey
     *
     * @return com.liuchink.chinkutils.dify.bean.AppFeedbacksResp
     * @author liugang
     * @since 2025/11/12 13:45
     */
    public static AppFeedbacksResp appFeedbacks(String url, String apiKey)
        throws IOException, NoSuchAlgorithmException, KeyManagementException {
        ChinkOkHttpV2Utils chinkOkHttpV2Utils = new ChinkOkHttpV2Utils();
        Map<String, String> headerMap = Maps.newHashMap();
        headerMap.put(HttpHeaders.AUTHORIZATION, "Bearer " + apiKey);
        log.debug("dify-appFeedbacks-req:{}", url);
        final HttpResponse httpResponse = chinkOkHttpV2Utils.doHttpGet(url, null, headerMap, false);
        log.debug("dify-appFeedbacks-resp:{}", httpResponse.getResult().getBody());
        return JSON.parseObject(httpResponse.getResult().getBody(), AppFeedbacksResp.class);
    }

    /**
     *
     * 获取下一轮建议问题列表
     *
     * @param url url
     * @param apiKey apiKey
     *
     * @return com.liuchink.chinkutils.dify.bean.SuggestedResp
     * @author liugang
     * @since 2025/11/12 13:45
     */
    public static SuggestedResp suggested(String url, String apiKey)
        throws IOException, NoSuchAlgorithmException, KeyManagementException {
        ChinkOkHttpV2Utils chinkOkHttpV2Utils = new ChinkOkHttpV2Utils();
        Map<String, String> headerMap = Maps.newHashMap();
        headerMap.put(HttpHeaders.AUTHORIZATION, "Bearer " + apiKey);
        log.debug("dify-suggested-req:{}", url);
        final HttpResponse httpResponse = chinkOkHttpV2Utils.doHttpGet(url, null, headerMap, false);
        log.debug("dify-suggested-resp:{}", httpResponse.getResult().getBody());
        return JSON.parseObject(httpResponse.getResult().getBody(), SuggestedResp.class);
    }

    /**
     *
     * 获取会话历史消息
     *
     * @param url url
     * @param apiKey apiKey
     *
     * @return com.liuchink.chinkutils.dify.bean.HistoryMessageResp
     * @author liugang
     * @since 2025/11/12 13:45
     */
    public static HistoryMessageResp historyMessage(String url, String apiKey)
        throws IOException, NoSuchAlgorithmException, KeyManagementException {
        ChinkOkHttpV2Utils chinkOkHttpV2Utils = new ChinkOkHttpV2Utils();
        Map<String, String> headerMap = Maps.newHashMap();
        headerMap.put(HttpHeaders.AUTHORIZATION, "Bearer " + apiKey);
        log.debug("dify-historyMessage-req:{}", url);
        final HttpResponse httpResponse = chinkOkHttpV2Utils.doHttpGet(url, null, headerMap, false);
        log.debug("dify-historyMessage-resp:{}", httpResponse.getResult().getBody());
        return JSON.parseObject(httpResponse.getResult().getBody(), HistoryMessageResp.class);
    }

    /**
     *
     * 获取会话列表
     *
     * @param url url
     * @param apiKey apiKey
     *
     * @return com.liuchink.chinkutils.dify.bean.ConversationsResp
     * @author liugang
     * @since 2025/11/12 13:45
     */
    public static ConversationsResp conversations(String url, String apiKey)
        throws IOException, NoSuchAlgorithmException, KeyManagementException {
        ChinkOkHttpV2Utils chinkOkHttpV2Utils = new ChinkOkHttpV2Utils();
        Map<String, String> headerMap = Maps.newHashMap();
        headerMap.put(HttpHeaders.AUTHORIZATION, "Bearer " + apiKey);
        log.debug("dify-conversations-req:{}", url);
        final HttpResponse httpResponse = chinkOkHttpV2Utils.doHttpGet(url, null, headerMap, false);
        log.debug("dify-conversations-resp:{}", httpResponse.getResult().getBody());
        return JSON.parseObject(httpResponse.getResult().getBody(), ConversationsResp.class);
    }

    /**
     *
     * 删除会话
     *
     * @param url url
     * @param apiKey apiKey
     * @param deleteConversationsReq deleteConversationsReq
     *
     * @return java.lang.Integer
     * @author liugang
     * @since 2025/11/12 13:45
     */
    public static Integer deleteConversations(String url, String apiKey, DeleteConversationsReq deleteConversationsReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException {
        ChinkOkHttpV2Utils chinkOkHttpV2Utils = new ChinkOkHttpV2Utils();
        Map<String, String> headerMap = Maps.newHashMap();
        headerMap.put(HttpHeaders.AUTHORIZATION, "Bearer " + apiKey);
        String reqBody = JSON.toJSONString(deleteConversationsReq);
        log.debug("dify-deleteConversations-req:{}", reqBody);
        final HttpResponse httpResponse = chinkOkHttpV2Utils.doHttpDelete(url, reqBody, headerMap, false);
        log.debug("dify-deleteConversations-resp:{}", httpResponse);
        return httpResponse.getStatus().getCode();
    }

    /**
     *
     * 会话重命名
     *
     * @param url url
     * @param apiKey apiKey
     * @param conversationsNameReq conversationsNameReq
     *
     * @return com.liuchink.chinkutils.dify.bean.ConversationsNameResp
     * @author liugang
     * @since 2025/11/12 13:45
     */
    public static ConversationsNameResp nameConversations(String url, String apiKey,
        ConversationsNameReq conversationsNameReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException {
        ChinkOkHttpV2Utils chinkOkHttpV2Utils = new ChinkOkHttpV2Utils();
        Map<String, String> headerMap = Maps.newHashMap();
        headerMap.put(HttpHeaders.AUTHORIZATION, "Bearer " + apiKey);
        String reqBody = JSON.toJSONString(conversationsNameReq);
        log.debug("dify-nameConversations-req:{}", reqBody);
        final HttpResponse httpResponse = chinkOkHttpV2Utils.doHttpPost(url, reqBody, headerMap, false);
        log.debug("dify-nameConversations-resp:{}", httpResponse.getResult().getBody());
        return JSON.parseObject(httpResponse.getResult().getBody(), ConversationsNameResp.class);
    }

    /**
     *
     * 获取对话变量
     *
     * @param url url
     * @param apiKey apiKey
     *
     * @return com.liuchink.chinkutils.dify.bean.ConversationsVariablesResp
     * @author liugang
     * @since 2025/11/12 13:45
     */
    public static ConversationsVariablesResp variablesConversations(String url, String apiKey)
        throws IOException, NoSuchAlgorithmException, KeyManagementException {
        ChinkOkHttpV2Utils chinkOkHttpV2Utils = new ChinkOkHttpV2Utils();
        Map<String, String> headerMap = Maps.newHashMap();
        headerMap.put(HttpHeaders.AUTHORIZATION, "Bearer " + apiKey);
        log.debug("dify-variablesConversations-req:{}", url);
        final HttpResponse httpResponse = chinkOkHttpV2Utils.doHttpGet(url, null, headerMap, false);
        log.debug("dify-variablesConversations-resp:{}", httpResponse.getResult().getBody());
        return JSON.parseObject(httpResponse.getResult().getBody(), ConversationsVariablesResp.class);
    }

    /**
     *
     * 更新对话变量
     *
     * @param url url
     * @param apiKey apiKey
     *
     * @return com.liuchink.chinkutils.dify.bean.ConversationsUpdateVariablesResp
     * @author liugang
     * @since 2025/11/12 13:45
     */
    public static ConversationsUpdateVariablesResp updateVariablesConversations(String url, String apiKey,
        ConversationsUpdateVariablesReq conversationsUpdateVariablesReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException {
        ChinkOkHttpV2Utils chinkOkHttpV2Utils = new ChinkOkHttpV2Utils();
        Map<String, String> headerMap = Maps.newHashMap();
        headerMap.put(HttpHeaders.AUTHORIZATION, "Bearer " + apiKey);
        String reqBody = JSON.toJSONString(conversationsUpdateVariablesReq);
        log.debug("dify-updateVariablesConversations-req:{}", reqBody);
        final HttpResponse httpResponse = chinkOkHttpV2Utils.doHttpPut(url, reqBody, headerMap, false);
        log.debug("dify-updateVariablesConversations-resp:{}", httpResponse.getResult().getBody());
        return JSON.parseObject(httpResponse.getResult().getBody(), ConversationsUpdateVariablesResp.class);
    }

    /**
     *
     * 语音转文字
     *
     * @param url url
     * @param apiKey apiKey
     * @param audioToTextReq audioToTextReq
     * @return com.liuchink.chinkutils.dify.bean.AudioToTextResp
     * @author liugang
     * @since 2025/11/12 13:45
     */
    public static AudioToTextResp audioToText(String url, String apiKey, AudioToTextReq audioToTextReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException {
        ChinkOkHttpV2Utils chinkOkHttpV2Utils = new ChinkOkHttpV2Utils();
        Map<String, String> headerMap = Maps.newHashMap();
        headerMap.put(HttpHeaders.AUTHORIZATION, "Bearer " + apiKey);
        Map<String, String> reqMap = Maps.newHashMap();
        reqMap.put("user", audioToTextReq.getUser());
        final HttpResponse httpResponse =
            chinkOkHttpV2Utils.uploadFileByte(url, FileUtil.readBytes(audioToTextReq.getFile()), "file",
                audioToTextReq.getFile().getName(), reqMap, headerMap, false);
        log.debug("dify-audioToText-resp:{}", httpResponse.getResult().getBody());
        return JSON.parseObject(httpResponse.getResult().getBody(), AudioToTextResp.class);
    }

    public static InfoResp info(String url, String apiKey)
        throws IOException, NoSuchAlgorithmException, KeyManagementException {
        ChinkOkHttpV2Utils chinkOkHttpV2Utils = new ChinkOkHttpV2Utils();
        Map<String, String> headerMap = Maps.newHashMap();
        headerMap.put(HttpHeaders.AUTHORIZATION, "Bearer " + apiKey);
        final HttpResponse httpResponse = chinkOkHttpV2Utils.doHttpGet(url, null, headerMap, false);
        log.debug("dify-info-resp:{}", httpResponse.getResult().getBody());
        return JSON.parseObject(httpResponse.getResult().getBody(), InfoResp.class);
    }

    public static ParametersResp parameters(String url, String apiKey)
        throws IOException, NoSuchAlgorithmException, KeyManagementException {
        ChinkOkHttpV2Utils chinkOkHttpV2Utils = new ChinkOkHttpV2Utils();
        Map<String, String> headerMap = Maps.newHashMap();
        headerMap.put(HttpHeaders.AUTHORIZATION, "Bearer " + apiKey);
        final HttpResponse httpResponse = chinkOkHttpV2Utils.doHttpGet(url, null, headerMap, false);
        log.debug("dify-parameters-resp:{}", httpResponse.getResult().getBody());
        return JSON.parseObject(httpResponse.getResult().getBody(), ParametersResp.class);
    }

    public static MateResp meta(String url, String apiKey)
        throws IOException, NoSuchAlgorithmException, KeyManagementException {
        ChinkOkHttpV2Utils chinkOkHttpV2Utils = new ChinkOkHttpV2Utils();
        Map<String, String> headerMap = Maps.newHashMap();
        headerMap.put(HttpHeaders.AUTHORIZATION, "Bearer " + apiKey);
        final HttpResponse httpResponse = chinkOkHttpV2Utils.doHttpGet(url, null, headerMap, false);
        log.debug("dify-meta-resp:{}", httpResponse.getResult().getBody());
        return JSON.parseObject(httpResponse.getResult().getBody(), MateResp.class);
    }

    public static SiteResp site(String url, String apiKey)
        throws IOException, NoSuchAlgorithmException, KeyManagementException {
        ChinkOkHttpV2Utils chinkOkHttpV2Utils = new ChinkOkHttpV2Utils();
        Map<String, String> headerMap = Maps.newHashMap();
        headerMap.put(HttpHeaders.AUTHORIZATION, "Bearer " + apiKey);
        final HttpResponse httpResponse = chinkOkHttpV2Utils.doHttpGet(url, null, headerMap, false);
        log.debug("dify-site-resp:{}", httpResponse.getResult().getBody());
        return JSON.parseObject(httpResponse.getResult().getBody(), SiteResp.class);
    }
}
