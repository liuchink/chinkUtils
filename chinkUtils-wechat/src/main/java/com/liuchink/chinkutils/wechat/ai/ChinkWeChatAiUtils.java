package com.liuchink.chinkutils.wechat.ai;

import com.alibaba.fastjson2.JSON;
import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.wechat.ai.bean.WeChatQueryRecoResultForTextResp;
import com.liuchink.chinkutils.wechat.ai.bean.WeChatTranslateContentReq;
import com.liuchink.chinkutils.wechat.ai.bean.WeChatTranslateContentResp;
import com.liuchink.chinkutils.wechat.common.ChinkWeChatSendRequestUtils;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;
import lombok.extern.slf4j.Slf4j;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

/**
 * @author liugang
 * @since 2026/8/27 8:31
 */
@Slf4j
public class ChinkWeChatAiUtils {
    private ChinkWeChatAiUtils() {}

    /**
     * 文本内容翻译（中译英，默认）
     *
     * @param accessToken accessToken
     * @param content 待翻译的文本内容
     * @return 翻译结果响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatTranslateContentResp translateContent(String accessToken, String content) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        return translateContent(accessToken, content, "zh_CN", "en_US");
    }

    /**
     * 文本内容翻译（自定义源语言和目标语言）
     *
     * @param accessToken accessToken
     * @param content 待翻译的文本内容（utf8格式，最多600字节）
     * @param lfrom 源语言，zh_CN 或 en_US
     * @param lto 目标语言，zh_CN 或 en_US
     * @return 翻译结果响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatTranslateContentResp translateContent(String accessToken, String content, String lfrom,
        String lto) throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        // 构建URL（查询参数 access_token, lfrom, lto）
        String encodedLfrom = URLEncoder.encode(lfrom, StandardCharsets.UTF_8.name());
        String encodedLto = URLEncoder.encode(lto, StandardCharsets.UTF_8.name());
        String url = "https://api.weixin.qq.com/cgi-bin/media/voice/translatecontent?access_token=" + accessToken
            + "&lfrom=" + encodedLfrom + "&lto=" + encodedLto;

        // 构建请求体
        WeChatTranslateContentReq req = new WeChatTranslateContentReq();
        req.setContent(content);
        String postValue = ChinkFastJson2Utils.toJsonString(req);

        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatTranslateContentResp.class, url, postValue,
            "chinkUtils-ai-translate");
    }

    /**
     * 上传语音文件（默认中文）
     *
     * @param accessToken accessToken
     * @param voiceId 语音唯一标识
     * @param filePath 语音文件路径（mp3格式，16k，单声道，最大1M）
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp addVoiceToRecoForText(String accessToken, String voiceId, String filePath)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        return addVoiceToRecoForText(accessToken, voiceId, "mp3", "zh_CN", new File(filePath));
    }

    /**
     * 上传语音文件（默认中文）
     *
     * @param accessToken accessToken
     * @param voiceId 语音唯一标识
     * @param file 语音文件（mp3格式，16k，单声道，最大1M）
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp addVoiceToRecoForText(String accessToken, String voiceId, File file)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        return addVoiceToRecoForText(accessToken, voiceId, "mp3", "zh_CN", file);
    }

    /**
     * 上传语音文件（自定义格式和语言）
     *
     * @param accessToken accessToken
     * @param voiceId 语音唯一标识
     * @param format 文件格式，只支持mp3
     * @param lang 语言，zh_CN 或 en_US，默认中文
     * @param filePath 语音文件路径
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp addVoiceToRecoForText(String accessToken, String voiceId, String format, String lang,
        String filePath) throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        return addVoiceToRecoForText(accessToken, voiceId, format, lang, new File(filePath));
    }

    /**
     * 上传语音文件（自定义格式和语言）
     *
     * @param accessToken accessToken
     * @param voiceId 语音唯一标识
     * @param format 文件格式，只支持mp3
     * @param lang 语言，zh_CN 或 en_US，默认中文
     * @param file 语音文件
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp addVoiceToRecoForText(String accessToken, String voiceId, String format, String lang,
        File file) throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        // 构建URL（查询参数 access_token, format, voice_id, lang）
        String encodedFormat = URLEncoder.encode(format, StandardCharsets.UTF_8.name());
        String encodedVoiceId = URLEncoder.encode(voiceId, StandardCharsets.UTF_8.name());
        String encodedLang = URLEncoder.encode(lang, StandardCharsets.UTF_8.name());
        String url = "https://api.weixin.qq.com/cgi-bin/media/voice/addvoicetorecofortext?access_token=" + accessToken
            + "&format=" + encodedFormat + "&voice_id=" + encodedVoiceId + "&lang=" + encodedLang;

        // 使用 multipart/form-data 上传文件
        return uploadMultipartFile(WeChatCommonResp.class, url, "media", file, "chinkUtils-ai-addvoicetorecofortext");
    }

    /**
     * 获取语音识别结果（默认中文）
     *
     * @param accessToken accessToken
     * @param voiceId 语音唯一标识
     * @return 语音识别结果响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatQueryRecoResultForTextResp queryRecoResultForText(String accessToken, String voiceId)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        return queryRecoResultForText(accessToken, voiceId, "zh_CN");
    }

    /**
     * 获取语音识别结果（自定义语言）
     *
     * @param accessToken accessToken
     * @param voiceId 语音唯一标识
     * @param lang 语言，zh_CN 或 en_US，默认中文
     * @return 语音识别结果响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatQueryRecoResultForTextResp queryRecoResultForText(String accessToken, String voiceId,
        String lang) throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String encodedVoiceId = URLEncoder.encode(voiceId, StandardCharsets.UTF_8.name());
        String encodedLang = URLEncoder.encode(lang, StandardCharsets.UTF_8.name());
        String url = "https://api.weixin.qq.com/cgi-bin/media/voice/queryrecoresultfortext?access_token=" + accessToken
            + "&voice_id=" + encodedVoiceId + "&lang=" + encodedLang;

        // 该接口无请求体，发送空JSON
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatQueryRecoResultForTextResp.class, url, "{}",
            "chinkUtils-ai-queryrecoresult");
    }

    /**
     * 通用 multipart/form-data 文件上传
     *
     * @param clazz 响应类型
     * @param url 请求URL
     * @param fieldName 表单字段名
     * @param file 上传的文件
     * @param logPrefix 日志前缀
     * @param <T> 响应类型
     * @return 响应对象
     * @throws IOException IO异常
     */
    private static <T> T uploadMultipartFile(Class<T> clazz, String url, String fieldName, File file, String logPrefix)
        throws IOException {
        HttpURLConnection conn = null;
        try {
            String boundary = "----ChinkWeChatFormBoundary";
            URL urlObj = new URL(url);
            conn = (HttpURLConnection)urlObj.openConnection();
            conn.setRequestMethod("POST");
            conn.setDoOutput(true);
            conn.setDoInput(true);
            conn.setUseCaches(false);
            conn.setConnectTimeout(30000);
            conn.setReadTimeout(30000);
            conn.setRequestProperty("Content-Type", "multipart/form-data; boundary=" + boundary);
            conn.setRequestProperty("Connection", "Keep-Alive");

            try (DataOutputStream outputStream = new DataOutputStream(conn.getOutputStream())) {
                // 写入文件字段
                writeFilePart(outputStream, fieldName, file, boundary);
                // 写入结束边界
                outputStream.writeBytes("--" + boundary + "--\r\n");
                outputStream.flush();
            }

            int responseCode = conn.getResponseCode();
            InputStream inputStream =
                (responseCode >= 200 && responseCode < 300) ? conn.getInputStream() : conn.getErrorStream();

            String responseBody;
            try (BufferedReader reader =
                new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {
                StringBuilder sb = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    sb.append(line);
                }
                responseBody = sb.toString();
            }

            log.debug("{} response: {}", logPrefix, responseBody);
            return JSON.parseObject(responseBody, clazz);

        } finally {
            if (conn != null) {
                conn.disconnect();
            }
        }
    }

    /**
     * 写入文件字段到 multipart 请求体
     */
    private static void writeFilePart(DataOutputStream outputStream, String fieldName, File file, String boundary)
        throws IOException {
        String fileName = file.getName();
        outputStream.writeBytes("--" + boundary + "\r\n");
        outputStream.writeBytes(
            "Content-Disposition: form-data; name=\"" + fieldName + "\"; filename=\"" + fileName + "\"\r\n");
        String contentType = getContentType(fileName);
        outputStream.writeBytes("Content-Type: " + contentType + "\r\n");
        outputStream.writeBytes("\r\n");

        try (FileInputStream fileInputStream = new FileInputStream(file)) {
            byte[] buffer = new byte[4096];
            int bytesRead;
            while ((bytesRead = fileInputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
            }
        }
        outputStream.writeBytes("\r\n");
    }

    /**
     * 根据文件名获取 Content-Type
     */
    private static String getContentType(String fileName) {
        String ext = fileName.substring(fileName.lastIndexOf(".") + 1).toLowerCase();
        switch (ext) {
            case "mp3":
                return "audio/mpeg";
            case "wav":
                return "audio/wav";
            case "amr":
                return "audio/amr";
            default:
                return "application/octet-stream";
        }
    }
}