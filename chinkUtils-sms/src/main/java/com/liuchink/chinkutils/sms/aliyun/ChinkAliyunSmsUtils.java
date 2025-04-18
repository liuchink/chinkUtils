package com.liuchink.chinkutils.sms.aliyun;

import java.util.Map;

import com.alibaba.fastjson2.JSON;
import com.google.common.collect.Maps;
import com.liuchink.chinkutils.net.ChinkHttpMediaType;
import com.liuchink.chinkutils.net.ChinkOkHttpV2Utils;
import com.liuchink.chinkutils.net.bean.HttpResponse;
import com.liuchink.chinkutils.sms.aliyun.bean.req.AliyunQuerySendDetailsReq;
import com.liuchink.chinkutils.sms.aliyun.bean.req.AliyunSmsSendReq;
import com.liuchink.chinkutils.sms.aliyun.bean.resp.AliyunQuerySendDetailsResp;
import com.liuchink.chinkutils.sms.aliyun.bean.resp.AliyunSendSmsResp;
import com.liuchink.chinkutils.sms.aliyun.util.AliyunSmsOpenApiUtils;

import lombok.extern.slf4j.Slf4j;

/**
 * 阿里云短信
 *
 * @author liugang
 * @since 2023/7/6 16:20
 */
@Deprecated
@Slf4j
public class ChinkAliyunSmsUtils {
    public ChinkAliyunSmsUtils(String accessKeyId, String accessKeySecret) {
        this.accessKeyId = accessKeyId;
        this.accessKeySecret = accessKeySecret;
    }

    private final String accessKeyId;
    private final String accessKeySecret;

    /**
     *
     * 短信发送
     *
     * @param aliyunSmsSendReq aliyunSmsSendReq
     *
     * @author liugang
     * @since 2024/9/25 10:45
     */
    public AliyunSendSmsResp sendSms(AliyunSmsSendReq aliyunSmsSendReq) throws Exception {
        Map<String, String> paramMap = AliyunSmsOpenApiUtils.genSendSms(aliyunSmsSendReq);
        String body = AliyunSmsOpenApiUtils.genBody(AliyunSmsOpenApiUtils.genSendSms(aliyunSmsSendReq));
        Map<String, String> headMap = Maps.newHashMap();
        headMap.put("Content-Type", "application/x-www-form-urlencoded");
        String url = AliyunSmsOpenApiUtils.genRequestUrl("SendSms", paramMap, accessKeyId, accessKeySecret);
        log.debug("aliyun-sendSms-requestUrl：{}", url);
        log.debug("aliyun-sendSms-requestBody：{}", body);
        ChinkOkHttpV2Utils chinkOkHttpV2Utils = new ChinkOkHttpV2Utils();
        final HttpResponse httpResponse = chinkOkHttpV2Utils.doHttpPost(url, body, headMap,
            ChinkHttpMediaType.APPLICATION_X_WWW_FORM_URLENCODED, false);
        String respStr = httpResponse.getResult().getBody();
        log.info("aliyun-sendSms-httpResponse:{}", respStr);
        final AliyunSendSmsResp aliyunSendSmsResp = JSON.parseObject(respStr, AliyunSendSmsResp.class);
        log.info("aliyun-sendSms-aliyunSendSmsResp:{}", aliyunSendSmsResp);
        aliyunSendSmsResp.setSuccess("OK".equalsIgnoreCase(aliyunSendSmsResp.getCode()));
        return aliyunSendSmsResp;
    }

    /**
     *
     * 查询短信发送详情
     *
     * @param aliyunQuerySendDetailsReq aliyunSmsSendReq
     *
     * @author liugang
     * @since 2024/9/25 10:45
     */
    public AliyunQuerySendDetailsResp querySendDetails(AliyunQuerySendDetailsReq aliyunQuerySendDetailsReq)
        throws Exception {
        Map<String, String> paramMap = AliyunSmsOpenApiUtils.genQuerySendDetails(aliyunQuerySendDetailsReq);
        String body = AliyunSmsOpenApiUtils.genBody(paramMap);
        Map<String, String> headMap = Maps.newHashMap();
        headMap.put("Content-Type", "application/x-www-form-urlencoded");
        String url = AliyunSmsOpenApiUtils.genRequestUrl("QuerySendDetails", paramMap, accessKeyId, accessKeySecret);
        log.debug("aliyun-querySendDetails-requestUrl：{}", url);
        log.debug("aliyun-querySendDetails-requestBody：{}", body);
        ChinkOkHttpV2Utils chinkOkHttpV2Utils = new ChinkOkHttpV2Utils();
        final HttpResponse httpResponse = chinkOkHttpV2Utils.doHttpPost(url, body, headMap,
            ChinkHttpMediaType.APPLICATION_X_WWW_FORM_URLENCODED, false);
        String respStr = httpResponse.getResult().getBody();
        log.info("aliyun-querySendDetails-httpResponse:{}", respStr);
        final AliyunQuerySendDetailsResp aliyunQuerySendDetailsResp =
            JSON.parseObject(respStr, AliyunQuerySendDetailsResp.class);
        log.info("aliyun-querySendDetails-aliyunQuerySendDetailsResp:{}", aliyunQuerySendDetailsResp);
        aliyunQuerySendDetailsResp.setSuccess("OK".equalsIgnoreCase(aliyunQuerySendDetailsResp.getCode()));
        return aliyunQuerySendDetailsResp;
    }

}
