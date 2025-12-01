package com.liuchink.chinkutils.sms.aliyun.util;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

import org.joda.time.DateTime;

import com.liuchink.chinkutils.date.ChinkDateFormatUtils;
import com.liuchink.chinkutils.date.ChinkDateOperationUtils;
import com.liuchink.chinkutils.date.ChinkDateValueUtils;
import com.liuchink.chinkutils.sms.aliyun.bean.req.AliyunQuerySendDetailsReq;
import com.liuchink.chinkutils.sms.aliyun.bean.req.AliyunSmsSendReq;

import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.IdUtil;
import cn.hutool.crypto.digest.HMac;
import cn.hutool.crypto.digest.HmacAlgorithm;

/**
 * @author liugang
 * @since 2024/9/25 10:36
 */
public class AliyunSmsOpenApiUtils {
    private static final String ALGORITHM = "HMAC-SHA1";
    private static final String HOST = "https://dysmsapi.aliyuncs.com";
    private static final String VERSION = "2017-05-25";
    private static final String REGIONID = "cn-hangzhou";

    private AliyunSmsOpenApiUtils() {

    }

    /**
     *
     * 短信发送
     *
     * @param aliyunSmsSendReq aliyunSmsSendReq
     *
     *
     * @author liugang
     * @since 2024/9/25 10:50
     */
    public static Map<String, String> genSendSms(AliyunSmsSendReq aliyunSmsSendReq) {
        Map<String, String> map = new HashMap<>(6);
        map.put("PhoneNumbers", aliyunSmsSendReq.getPhone());
        map.put("SignName", aliyunSmsSendReq.getSignName());
        map.put("TemplateCode", aliyunSmsSendReq.getTemplateCode());
        map.put("TemplateParam", aliyunSmsSendReq.getTemplateParam());
        map.put("SmsUpExtendCode", aliyunSmsSendReq.getSmsUpExtendCode());
        map.put("OutId", aliyunSmsSendReq.getOutId());
        return map;
    }

    /**
     *
     * 短信发送详情
     *
     * @param aliyunQuerySendDetailsReq aliyunSmsSendReq
     *
     * @author liugang
     * @since 2024/9/25 10:50
     */
    public static Map<String, String> genQuerySendDetails(AliyunQuerySendDetailsReq aliyunQuerySendDetailsReq) {
        Map<String, String> map = new HashMap<>(6);
        map.put("PhoneNumber", aliyunQuerySendDetailsReq.getPhoneNumber());
        map.put("BizId", aliyunQuerySendDetailsReq.getBizId());
        map.put("SendDate", aliyunQuerySendDetailsReq.getSendDate());
        map.put("PageSize", Convert.toStr(aliyunQuerySendDetailsReq.getPageSize()));
        map.put("CurrentPage", Convert.toStr(aliyunQuerySendDetailsReq.getCurrentPage()));
        return map;
    }

    public static String genRequestUrl(String action, Map<String, String> paramMap, String accessKeyId,
        String accessKeySecret) throws Exception {
        Map<String, String> publicParamMap = new HashMap<>(6);
        // 1. 公共请求参数
        publicParamMap.put("SignatureMethod", ALGORITHM);
        publicParamMap.put("SignatureNonce", IdUtil.fastSimpleUUID());
        publicParamMap.put("AccessKeyId", accessKeyId);
        publicParamMap.put("SignatureVersion", "1.0");
        final DateTime nowDateTime =
            ChinkDateOperationUtils.subtractionHours(ChinkDateValueUtils.getNowDateTime().toDate(), 8);
        publicParamMap.put("Timestamp", nowDateTime.toString(ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD) + "T"
            + nowDateTime.toString(ChinkDateFormatUtils.DATEFORMAT_HH_MM_SS) + "Z");
        publicParamMap.put("Format", "JSON");
        publicParamMap.put("Action", action);
        publicParamMap.put("Version", VERSION);
        publicParamMap.put("RegionId", REGIONID);
        // 2. 业务API参数 paramMap
        // 3. 参数KEY排序
        Map<String, String> sortParam = new TreeMap<>(publicParamMap);
        sortParam.putAll(paramMap);
        // 4. 构造待签名的字符串
        StringBuilder sortQueryStringTmp = new StringBuilder();
        for (Map.Entry<String, String> entry : sortParam.entrySet()) {
            if (entry.getValue() != null) {
                sortQueryStringTmp.append("&").append(AliyunSmsOpenApiUtils.specialUrlEncode(entry.getKey()))
                    .append("=").append(AliyunSmsOpenApiUtils.specialUrlEncode(sortParam.get(entry.getKey())));
            }
        }
        String stringToSign = "POST" + "&" + AliyunSmsOpenApiUtils.specialUrlEncode("/") + "&"
            + AliyunSmsOpenApiUtils.specialUrlEncode(sortQueryStringTmp.substring(1));
        String signature = AliyunSmsOpenApiUtils.sign(accessKeySecret + "&", stringToSign);
        // 5. 生成请求的url参数
        StringBuilder sortQueryString = new StringBuilder();
        for (Map.Entry<String, String> entry : publicParamMap.entrySet()) {
            if (entry.getValue() != null) {
                sortQueryString.append("&").append(AliyunSmsOpenApiUtils.specialUrlEncode(entry.getKey())).append("=")
                    .append(AliyunSmsOpenApiUtils.specialUrlEncode(publicParamMap.get(entry.getKey())));
            }
        }
        // 6.生成合法请求URL
        return HOST + "/?Signature=" + AliyunSmsOpenApiUtils.specialUrlEncode(signature) + sortQueryString;

    }

    public static String genBody(Map<String, String> paramMap) throws Exception {
        StringBuilder sortQueryString = new StringBuilder();
        for (Map.Entry<String, String> entry : paramMap.entrySet()) {
            if (entry.getValue() != null) {
                sortQueryString.append("&").append(specialUrlEncode(entry.getKey())).append("=")
                    .append(specialUrlEncode(entry.getValue()));
            }
        }
        return sortQueryString.substring(1);
    }

    /**
     * url编码
     */
    private static String specialUrlEncode(String value) throws UnsupportedEncodingException {
        return URLEncoder.encode(value, StandardCharsets.UTF_8.name()).replace("+", "%20").replace("*", "%2A")
            .replace("%7E", "~");
    }

    /**
     * 生成签名
     *
     * @param accessSecret accessSecret
     * @param stringToSign 待生成签名的字符串
     */
    private static String sign(String accessSecret, String stringToSign) {
        HMac hMac = new HMac(HmacAlgorithm.HmacSHA1, accessSecret.getBytes());
        return hMac.digestBase64(stringToSign, StandardCharsets.UTF_8, false);
    }
}
