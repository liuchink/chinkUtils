package com.liuchink.chinkutils.aliyun.sms;

import com.aliyun.dysmsapi20170525.models.QuerySendDetailsResponse;
import com.aliyun.dysmsapi20170525.models.SendBatchSmsResponse;
import com.aliyun.dysmsapi20170525.models.SendSmsResponse;
import com.liuchink.chinkutils.aliyun.AliyunClient;
import com.liuchink.chinkutils.aliyun.sms.bean.AliyunSmsBatchSendReq;
import com.liuchink.chinkutils.aliyun.sms.bean.AliyunSmsQuerySendDetailsReq;
import com.liuchink.chinkutils.aliyun.sms.bean.AliyunSmsSendReq;
import com.liuchink.chinkutils.json.ChinkFastJson2Utils;

import lombok.extern.slf4j.Slf4j;

/**
 * 阿里云短信
 *
 * @author liugang
 * @since 2023/7/6 16:20
 */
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
     * 发送
     *
     * @param aliyunSmsSendReq aliyunSmsSendReq
     *
     * @return com.aliyuncs.dysmsapi.model.v20170525.SendSmsResponse
     * @author liugang
     * @since 2023/7/6 16:23
     */
    public SendSmsResponse send(AliyunSmsSendReq aliyunSmsSendReq) throws Exception {
        AliyunClient aliyunClient = new AliyunClient(accessKeyId, accessKeySecret);
        com.aliyun.dysmsapi20170525.models.SendSmsRequest sendSmsRequest =
            new com.aliyun.dysmsapi20170525.models.SendSmsRequest().setPhoneNumbers(aliyunSmsSendReq.getPhone())
                .setSignName(aliyunSmsSendReq.getSignName()).setTemplateCode(aliyunSmsSendReq.getTemplateCode())
                .setTemplateParam(aliyunSmsSendReq.getTemplateParam())
                .setSmsUpExtendCode(aliyunSmsSendReq.getSmsUpExtendCode()).setOutId(aliyunSmsSendReq.getOutId());
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        log.debug("阿里云-单条短信发送-请求报文：{}", ChinkFastJson2Utils.toJsonString(aliyunSmsSendReq));
        SendSmsResponse sendSmsResponse =
            aliyunClient.getDysmsapi20170525Client().sendSmsWithOptions(sendSmsRequest, runtime);
        log.debug("阿里云-单条短信发送-应答报文：{}", ChinkFastJson2Utils.toJsonString(sendSmsResponse));
        return sendSmsResponse;
    }

    /**
     *
     * 发送
     *
     * @param aliyunSmsBatchSendReq aliyunSmsBatchSendReq
     *
     * @return com.aliyuncs.dysmsapi.model.v20170525.SendSmsResponse
     * @author liugang
     * @since 2023/7/6 16:23
     */
    public SendBatchSmsResponse batchSend(AliyunSmsBatchSendReq aliyunSmsBatchSendReq) throws Exception {
        AliyunClient aliyunClient = new AliyunClient(accessKeyId, accessKeySecret);
        com.aliyun.dysmsapi20170525.models.SendBatchSmsRequest sendBatchSmsRequest =
            new com.aliyun.dysmsapi20170525.models.SendBatchSmsRequest()
                .setPhoneNumberJson(ChinkFastJson2Utils.toJsonString(aliyunSmsBatchSendReq.getPhone()))
                .setSignNameJson(ChinkFastJson2Utils.toJsonString(aliyunSmsBatchSendReq.getSignName()))
                .setTemplateCode(aliyunSmsBatchSendReq.getTemplateCode())
                .setTemplateParamJson(ChinkFastJson2Utils.toJsonString(aliyunSmsBatchSendReq.getTemplateParam()))
                .setOutId(aliyunSmsBatchSendReq.getOutId());
        if (!aliyunSmsBatchSendReq.getSmsUpExtendCode().isEmpty()) {
            sendBatchSmsRequest
                .setSmsUpExtendCodeJson(ChinkFastJson2Utils.toJsonString(aliyunSmsBatchSendReq.getSmsUpExtendCode()));
        }
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        log.debug("阿里云-批量短信发送-请求报文：{}", ChinkFastJson2Utils.toJsonString(aliyunSmsBatchSendReq));
        SendBatchSmsResponse sendBatchSmsResponse =
            aliyunClient.getDysmsapi20170525Client().sendBatchSmsWithOptions(sendBatchSmsRequest, runtime);
        log.debug("阿里云-批量短信发送-应答报文：{}", ChinkFastJson2Utils.toJsonString(sendBatchSmsResponse));
        return sendBatchSmsResponse;
    }

    /**
     *
     * 查询短信发送详情
     *
     * @param aliyunSmsQuerySendDetailsReq aliyunSmsQuerySendDetailsReq
     *
     * @return com.aliyuncs.dysmsapi.model.v20170525.SendSmsResponse
     * @author liugang
     * @since 2023/7/6 16:23
     */
    public QuerySendDetailsResponse querySendDetails(AliyunSmsQuerySendDetailsReq aliyunSmsQuerySendDetailsReq)
        throws Exception {
        AliyunClient aliyunClient = new AliyunClient(accessKeyId, accessKeySecret);
        com.aliyun.dysmsapi20170525.models.QuerySendDetailsRequest querySendDetailsRequest =
            new com.aliyun.dysmsapi20170525.models.QuerySendDetailsRequest()
                .setPhoneNumber(aliyunSmsQuerySendDetailsReq.getPhoneNumber())
                .setBizId(aliyunSmsQuerySendDetailsReq.getBizId())
                .setSendDate(aliyunSmsQuerySendDetailsReq.getSendDate())
                .setPageSize(aliyunSmsQuerySendDetailsReq.getPageSize())
                .setCurrentPage(aliyunSmsQuerySendDetailsReq.getCurrentPage());
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        log.debug("阿里云-查询短信发送详情-请求报文：{}", ChinkFastJson2Utils.toJsonString(aliyunSmsQuerySendDetailsReq));
        QuerySendDetailsResponse querySendDetailsResponse =
            aliyunClient.getDysmsapi20170525Client().querySendDetailsWithOptions(querySendDetailsRequest, runtime);
        log.debug("阿里云-查询短信发送详情-应答报文：{}", ChinkFastJson2Utils.toJsonString(querySendDetailsResponse));
        return querySendDetailsResponse;
    }
}
