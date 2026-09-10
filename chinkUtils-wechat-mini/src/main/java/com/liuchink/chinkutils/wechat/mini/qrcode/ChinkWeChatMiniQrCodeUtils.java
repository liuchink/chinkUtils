package com.liuchink.chinkutils.wechat.mini.qrcode;

import com.alibaba.fastjson2.JSONObject;
import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.net.ChinkOkHttpV2Utils;
import com.liuchink.chinkutils.wechat.common.ChinkWeChatSendRequestUtils;
import com.liuchink.chinkutils.wechat.mini.qrcode.bean.*;
import lombok.extern.slf4j.Slf4j;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

/**
 * 小程序二维码
 *
 * @author liugang
 * @since 2019/7/30 11:50
 */
@Slf4j
public class ChinkWeChatMiniQrCodeUtils {
    private static final ChinkOkHttpV2Utils CHINK_OKHTTP_V2_UTILS = new ChinkOkHttpV2Utils();

    private ChinkWeChatMiniQrCodeUtils() {

    }

    /**
     * 获取小程序码（默认配置）
     *
     * @param accessToken accessToken
     * @param path 扫码进入的小程序页面路径
     * @return 获取小程序码响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetWxaCodeResp getWxaCode(String accessToken, String path) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        WeChatGetWxaCodeReq req = new WeChatGetWxaCodeReq();
        req.setPath(path);
        return getWxaCode(accessToken, req);
    }

    /**
     * 获取小程序码（自定义配置）
     *
     * @param accessToken accessToken
     * @param weChatGetWxaCodeReq 请求参数
     * @return 获取小程序码响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetWxaCodeResp getWxaCode(String accessToken, WeChatGetWxaCodeReq weChatGetWxaCodeReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/wxa/getwxacode?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatGetWxaCodeReq);

        URL urlObj = new URL(url);
        HttpURLConnection conn = (HttpURLConnection)urlObj.openConnection();
        try {
            conn.setRequestMethod("POST");
            conn.setDoOutput(true);
            conn.setDoInput(true);
            conn.setUseCaches(false);
            conn.setConnectTimeout(30000);
            conn.setReadTimeout(30000);
            conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
            conn.setRequestProperty("Accept", "application/json");

            // 写入请求体（try-with-resources 自动关闭流，异常照旧外抛）
            try (OutputStream outputStream = conn.getOutputStream()) {
                outputStream.write(postValue.getBytes(StandardCharsets.UTF_8));
                outputStream.flush();
            }

            int responseCode = conn.getResponseCode();
            InputStream inputStream =
                (responseCode >= 200 && responseCode < 300) ? conn.getInputStream() : conn.getErrorStream();

            // 判断返回内容是否为图片（通过Content-Type判断）
            String contentType = conn.getContentType();
            WeChatGetWxaCodeResp resp = new WeChatGetWxaCodeResp();

            if (contentType != null && contentType.startsWith("image/")) {
                // 成功：返回图片二进制内容
                try (InputStream is = inputStream; ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
                    byte[] buffer = new byte[4096];
                    int bytesRead;
                    while ((bytesRead = is.read(buffer)) != -1) {
                        baos.write(buffer, 0, bytesRead);
                    }
                    resp.setBuffer(baos.toByteArray());
                    resp.setErrcode(0);
                }
            } else {
                // 失败：返回JSON错误信息
                String responseBody;
                try (InputStream is = inputStream;
                    BufferedReader reader = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
                    StringBuilder sb = new StringBuilder();
                    String line;
                    while ((line = reader.readLine()) != null) {
                        sb.append(line);
                    }
                    responseBody = sb.toString();
                }
                // 解析JSON错误信息
                JSONObject jsonObject = JSONObject.parseObject(responseBody);
                resp.setErrcode(jsonObject.getInteger("errcode"));
                resp.setErrmsg(jsonObject.getString("errmsg"));
            }

            log.debug("chinkUtils-miniprogram-getwxacode response code: {}", responseCode);
            return resp;
        } finally {
            conn.disconnect();
        }
    }

    /**
     * 获取小程序码并保存到本地文件
     *
     * @param accessToken accessToken
     * @param path 扫码进入的小程序页面路径
     * @param filePath 保存的文件路径
     * @return true-成功，false-失败
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static boolean getWxaCodeAndSave(String accessToken, String path, String filePath) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        WeChatGetWxaCodeResp resp = getWxaCode(accessToken, path);
        if (resp.isSuccess() && resp.getBuffer() != null) {
            try (FileOutputStream fos = new FileOutputStream(filePath)) {
                fos.write(resp.getBuffer());
            }
            return true;
        }
        return false;
    }

    /**
     * 获取不限制数量的小程序码（默认配置）
     *
     * @param accessToken accessToken
     * @param scene 场景值，最大32个可见字符
     * @return 获取小程序码响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetUnlimitedQRCodeResp getUnlimitedQRCode(String accessToken, String scene) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        WeChatGetUnlimitedQRCodeReq req = new WeChatGetUnlimitedQRCodeReq();
        req.setScene(scene);
        return getUnlimitedQRCode(accessToken, req);
    }

    /**
     * 获取不限制数量的小程序码（自定义配置）
     *
     * @param accessToken accessToken
     * @param weChatGetUnlimitedQRCodeReq 请求参数
     * @return 获取小程序码响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetUnlimitedQRCodeResp getUnlimitedQRCode(String accessToken,
        WeChatGetUnlimitedQRCodeReq weChatGetUnlimitedQRCodeReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/wxa/getwxacodeunlimit?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatGetUnlimitedQRCodeReq);

        URL urlObj = new URL(url);
        HttpURLConnection conn = (HttpURLConnection)urlObj.openConnection();
        try {
            conn.setRequestMethod("POST");
            conn.setDoOutput(true);
            conn.setDoInput(true);
            conn.setUseCaches(false);
            conn.setConnectTimeout(30000);
            conn.setReadTimeout(30000);
            conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
            conn.setRequestProperty("Accept", "application/json");

            // 写入请求体
            try (OutputStream outputStream = conn.getOutputStream()) {
                outputStream.write(postValue.getBytes(StandardCharsets.UTF_8));
                outputStream.flush();
            }

            int responseCode = conn.getResponseCode();
            InputStream inputStream =
                (responseCode >= 200 && responseCode < 300) ? conn.getInputStream() : conn.getErrorStream();

            // 判断返回内容是否为图片（通过Content-Type判断）
            String contentType = conn.getContentType();
            WeChatGetUnlimitedQRCodeResp resp = new WeChatGetUnlimitedQRCodeResp();

            if (contentType != null && contentType.startsWith("image/")) {
                // 成功：返回图片二进制内容
                try (InputStream is = inputStream; ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
                    byte[] buffer = new byte[4096];
                    int bytesRead;
                    while ((bytesRead = is.read(buffer)) != -1) {
                        baos.write(buffer, 0, bytesRead);
                    }
                    resp.setBuffer(baos.toByteArray());
                    resp.setErrcode(0);
                }
            } else {
                // 失败：返回JSON错误信息
                String responseBody;
                try (InputStream is = inputStream;
                    BufferedReader reader = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
                    StringBuilder sb = new StringBuilder();
                    String line;
                    while ((line = reader.readLine()) != null) {
                        sb.append(line);
                    }
                    responseBody = sb.toString();
                }
                JSONObject jsonObject = JSONObject.parseObject(responseBody);
                resp.setErrcode(jsonObject.getInteger("errcode"));
                resp.setErrmsg(jsonObject.getString("errmsg"));
            }

            log.debug("chinkUtils-miniprogram-getunlimitedqrcode response code: {}", responseCode);
            return resp;
        } finally {
            conn.disconnect();
        }
    }

    /**
     * 获取不限制数量的小程序码并保存到本地文件
     *
     * @param accessToken accessToken
     * @param scene 场景值，最大32个可见字符
     * @param filePath 保存的文件路径
     * @return true-成功，false-失败
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static boolean getUnlimitedQRCodeAndSave(String accessToken, String scene, String filePath)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        WeChatGetUnlimitedQRCodeResp resp = getUnlimitedQRCode(accessToken, scene);
        if (resp.isSuccess() && resp.getBuffer() != null) {
            try (FileOutputStream fos = new FileOutputStream(filePath)) {
                fos.write(resp.getBuffer());
            }
            return true;
        }
        return false;
    }

    /**
     * 获取小程序二维码（默认宽度）
     *
     * @param accessToken accessToken
     * @param path 扫码进入的小程序页面路径，最大长度128个字符
     * @return 获取小程序二维码响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCreateQRCodeResp createQRCode(String accessToken, String path) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        WeChatCreateQRCodeReq req = new WeChatCreateQRCodeReq();
        req.setPath(path);
        return createQRCode(accessToken, req);
    }

    /**
     * 获取小程序二维码（自定义配置）
     *
     * @param accessToken accessToken
     * @param weChatCreateQRCodeReq 请求参数
     * @return 获取小程序二维码响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCreateQRCodeResp createQRCode(String accessToken, WeChatCreateQRCodeReq weChatCreateQRCodeReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/wxaapp/createwxaqrcode?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatCreateQRCodeReq);

        URL urlObj = new URL(url);
        HttpURLConnection conn = (HttpURLConnection)urlObj.openConnection();
        try {
            conn.setRequestMethod("POST");
            conn.setDoOutput(true);
            conn.setDoInput(true);
            conn.setUseCaches(false);
            conn.setConnectTimeout(30000);
            conn.setReadTimeout(30000);
            conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
            conn.setRequestProperty("Accept", "application/json");

            // 写入请求体
            try (OutputStream outputStream = conn.getOutputStream()) {
                outputStream.write(postValue.getBytes(StandardCharsets.UTF_8));
                outputStream.flush();
            }

            int responseCode = conn.getResponseCode();
            InputStream inputStream =
                (responseCode >= 200 && responseCode < 300) ? conn.getInputStream() : conn.getErrorStream();

            // 判断返回内容是否为图片（通过Content-Type判断）
            String contentType = conn.getContentType();
            WeChatCreateQRCodeResp resp = new WeChatCreateQRCodeResp();

            if (contentType != null && contentType.startsWith("image/")) {
                // 成功：返回图片二进制内容
                try (InputStream is = inputStream; ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
                    byte[] buffer = new byte[4096];
                    int bytesRead;
                    while ((bytesRead = is.read(buffer)) != -1) {
                        baos.write(buffer, 0, bytesRead);
                    }
                    resp.setBuffer(baos.toByteArray());
                    resp.setErrcode(0);
                }
            } else {
                // 失败：返回JSON错误信息
                String responseBody;
                try (InputStream is = inputStream;
                    BufferedReader reader = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
                    StringBuilder sb = new StringBuilder();
                    String line;
                    while ((line = reader.readLine()) != null) {
                        sb.append(line);
                    }
                    responseBody = sb.toString();
                }
                JSONObject jsonObject = JSONObject.parseObject(responseBody);
                resp.setErrcode(jsonObject.getInteger("errcode"));
                resp.setErrmsg(jsonObject.getString("errmsg"));
            }

            log.debug("chinkUtils-miniprogram-createqrcode response code: {}", responseCode);
            return resp;
        } finally {
            conn.disconnect();
        }
    }

    /**
     * 获取小程序二维码并保存到本地文件
     *
     * @param accessToken accessToken
     * @param path 扫码进入的小程序页面路径，最大长度128个字符
     * @param filePath 保存的文件路径
     * @return true-成功，false-失败
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static boolean createQRCodeAndSave(String accessToken, String path, String filePath) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        WeChatCreateQRCodeResp resp = createQRCode(accessToken, path);
        if (resp.isSuccess() && resp.getBuffer() != null) {
            try (FileOutputStream fos = new FileOutputStream(filePath)) {
                fos.write(resp.getBuffer());
            }
            return true;
        }
        return false;
    }

    /**
     * 查询 scheme 码信息（默认查询 scheme 信息）
     *
     * @param accessToken accessToken
     * @param scheme 小程序 scheme 码
     * @return 查询 scheme 响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatQuerySchemeResp queryScheme(String accessToken, String scheme) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        WeChatQuerySchemeReq req = new WeChatQuerySchemeReq();
        req.setScheme(scheme);
        req.setQueryType(0);
        return queryScheme(accessToken, req);
    }

    /**
     * 查询 scheme 剩余访问次数
     *
     * @param accessToken accessToken
     * @return 查询 scheme 响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatQuerySchemeResp querySchemeQuota(String accessToken) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        WeChatQuerySchemeReq req = new WeChatQuerySchemeReq();
        req.setQueryType(1);
        return queryScheme(accessToken, req);
    }

    /**
     * 查询 scheme 码（自定义配置）
     *
     * @param accessToken accessToken
     * @param weChatQuerySchemeReq 请求参数
     * @return 查询 scheme 响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatQuerySchemeResp queryScheme(String accessToken, WeChatQuerySchemeReq weChatQuerySchemeReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/wxa/queryscheme?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatQuerySchemeReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatQuerySchemeResp.class, url, postValue,
            "chinkUtils-miniprogram-queryscheme");
    }

    /**
     * 获取加密 scheme 码（默认配置，永久有效）
     *
     * @param accessToken accessToken
     * @param path 小程序页面路径（不可携带query）
     * @return 生成 scheme 响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGenerateSchemeResp generateScheme(String accessToken, String path) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        WeChatJumpWxa jumpWxa = new WeChatJumpWxa();
        jumpWxa.setPath(path);
        WeChatGenerateSchemeReq req = new WeChatGenerateSchemeReq();
        req.setJumpWxa(jumpWxa);
        return generateScheme(accessToken, req);
    }

    /**
     * 获取加密 scheme 码（带 query 和 env_version）
     *
     * @param accessToken accessToken
     * @param path 小程序页面路径（不可携带query）
     * @param query 页面query，最大1024字符
     * @param envVersion 环境版本：release/trial/develop
     * @return 生成 scheme 响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGenerateSchemeResp generateScheme(String accessToken, String path, String query,
        String envVersion) throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        WeChatJumpWxa jumpWxa = new WeChatJumpWxa();
        jumpWxa.setPath(path);
        jumpWxa.setQuery(query);
        jumpWxa.setEnvVersion(envVersion);
        WeChatGenerateSchemeReq req = new WeChatGenerateSchemeReq();
        req.setJumpWxa(jumpWxa);
        return generateScheme(accessToken, req);
    }

    /**
     * 获取加密 scheme 码（自定义配置）
     *
     * @param accessToken accessToken
     * @param weChatGenerateSchemeReq 请求参数
     * @return 生成 scheme 响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGenerateSchemeResp generateScheme(String accessToken,
        WeChatGenerateSchemeReq weChatGenerateSchemeReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/wxa/generatescheme?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatGenerateSchemeReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatGenerateSchemeResp.class, url, postValue,
            "chinkUtils-miniprogram-generatescheme");
    }

    /**
     * 获取 NFC 的小程序 scheme 码（仅传 model_id，不传 sn）
     *
     * @param accessToken accessToken
     * @param modelId scheme对应的设备model_id
     * @return 生成 NFC scheme 响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGenerateNFCSchemeResp generateNFCScheme(String accessToken, String modelId) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        WeChatGenerateNFCSchemeReq req = new WeChatGenerateNFCSchemeReq();
        req.setModelId(modelId);
        return generateNFCScheme(accessToken, req);
    }

    /**
     * 获取 NFC 的小程序 scheme 码（传 model_id 和 sn，一机一码场景）
     *
     * @param accessToken accessToken
     * @param modelId scheme对应的设备model_id
     * @param sn scheme对应的设备sn
     * @return 生成 NFC scheme 响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGenerateNFCSchemeResp generateNFCScheme(String accessToken, String modelId, String sn)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        WeChatGenerateNFCSchemeReq req = new WeChatGenerateNFCSchemeReq();
        req.setModelId(modelId);
        req.setSn(sn);
        return generateNFCScheme(accessToken, req);
    }

    /**
     * 获取 NFC 的小程序 scheme 码（带跳转页面配置）
     *
     * @param accessToken accessToken
     * @param modelId scheme对应的设备model_id
     * @param sn scheme对应的设备sn，仅一机一码时填写
     * @param path 小程序页面路径（不可携带query）
     * @param query 页面query，最大1024字符
     * @param envVersion 环境版本：release/trial/develop
     * @return 生成 NFC scheme 响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGenerateNFCSchemeResp generateNFCScheme(String accessToken, String modelId, String sn,
        String path, String query, String envVersion) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        WeChatJumpWxa jumpWxa = new WeChatJumpWxa();
        jumpWxa.setPath(path);
        jumpWxa.setQuery(query);
        jumpWxa.setEnvVersion(envVersion);

        WeChatGenerateNFCSchemeReq req = new WeChatGenerateNFCSchemeReq();
        req.setModelId(modelId);
        req.setSn(sn);
        req.setJumpWxa(jumpWxa);
        return generateNFCScheme(accessToken, req);
    }

    /**
     * 获取 NFC 的小程序 scheme 码（自定义配置）
     *
     * @param accessToken accessToken
     * @param weChatGenerateNFCSchemeReq 请求参数
     * @return 生成 NFC scheme 响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGenerateNFCSchemeResp generateNFCScheme(String accessToken,
        WeChatGenerateNFCSchemeReq weChatGenerateNFCSchemeReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/wxa/generatenfcscheme?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatGenerateNFCSchemeReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatGenerateNFCSchemeResp.class, url, postValue,
            "chinkUtils-miniprogram-generatenfcscheme");
    }

    /**
     * 获取加密 URL Link（默认配置，永久有效）
     *
     * @param accessToken accessToken
     * @param path 小程序页面路径（不可携带query）
     * @return 生成 URL Link 响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGenerateUrlLinkResp generateUrlLink(String accessToken, String path) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        WeChatGenerateUrlLinkReq req = new WeChatGenerateUrlLinkReq();
        req.setPath(path);
        return generateUrlLink(accessToken, req);
    }

    /**
     * 获取加密 URL Link（带 query 和 env_version）
     *
     * @param accessToken accessToken
     * @param path 小程序页面路径（不可携带query）
     * @param query 页面query，最大1024字符
     * @param envVersion 环境版本：release/trial/develop
     * @return 生成 URL Link 响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGenerateUrlLinkResp generateUrlLink(String accessToken, String path, String query,
        String envVersion) throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        WeChatGenerateUrlLinkReq req = new WeChatGenerateUrlLinkReq();
        req.setPath(path);
        req.setQuery(query);
        req.setEnvVersion(envVersion);
        return generateUrlLink(accessToken, req);
    }

    /**
     * 获取加密 URL Link（带云开发配置）
     *
     * @param accessToken accessToken
     * @param path 小程序页面路径（不可携带query）
     * @param cloudBase 云开发静态网站配置
     * @return 生成 URL Link 响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGenerateUrlLinkResp generateUrlLink(String accessToken, String path, WeChatCloudBase cloudBase)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        WeChatGenerateUrlLinkReq req = new WeChatGenerateUrlLinkReq();
        req.setPath(path);
        req.setCloudBase(cloudBase);
        return generateUrlLink(accessToken, req);
    }

    /**
     * 获取加密 URL Link（自定义配置）
     *
     * @param accessToken accessToken
     * @param weChatGenerateUrlLinkReq 请求参数
     * @return 生成 URL Link 响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGenerateUrlLinkResp generateUrlLink(String accessToken,
        WeChatGenerateUrlLinkReq weChatGenerateUrlLinkReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/wxa/generate_urllink?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatGenerateUrlLinkReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatGenerateUrlLinkResp.class, url, postValue,
            "chinkUtils-miniprogram-generateurllink");
    }

    /**
     * 查询 URL Link 信息
     *
     * @param accessToken accessToken
     * @param urlLink 小程序加密 url_link
     * @return 查询 URL Link 响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatQueryUrlLinkResp queryUrlLink(String accessToken, String urlLink) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        WeChatQueryUrlLinkReq req = new WeChatQueryUrlLinkReq();
        req.setUrlLink(urlLink);
        req.setQueryType(0);
        return queryUrlLink(accessToken, req);
    }

    /**
     * 查询 URL Link 剩余访问次数
     *
     * @param accessToken accessToken
     * @return 查询 URL Link 响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatQueryUrlLinkResp queryUrlLinkQuota(String accessToken) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        WeChatQueryUrlLinkReq req = new WeChatQueryUrlLinkReq();
        req.setQueryType(1);
        return queryUrlLink(accessToken, req);
    }

    /**
     * 查询 URL Link（自定义配置）
     *
     * @param accessToken accessToken
     * @param weChatQueryUrlLinkReq 请求参数
     * @return 查询 URL Link 响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatQueryUrlLinkResp queryUrlLink(String accessToken, WeChatQueryUrlLinkReq weChatQueryUrlLinkReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/wxa/query_urllink?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatQueryUrlLinkReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatQueryUrlLinkResp.class, url, postValue,
            "chinkUtils-miniprogram-queryurllink");
    }

    /**
     * 获取 Short Link（短期有效，默认）
     *
     * @param accessToken accessToken
     * @param pageUrl 小程序页面路径，可携带query
     * @return 生成 Short Link 响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGenerateShortLinkResp generateShortLink(String accessToken, String pageUrl) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        WeChatGenerateShortLinkReq req = new WeChatGenerateShortLinkReq();
        req.setPageUrl(pageUrl);
        return generateShortLink(accessToken, req);
    }

    /**
     * 获取 Short Link（自定义有效期和标题）
     *
     * @param accessToken accessToken
     * @param pageUrl 小程序页面路径，可携带query
     * @param pageTitle 短链标题，不能包含违法信息
     * @param isPermanent true-永久有效，false-短期有效（30天）
     * @return 生成 Short Link 响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGenerateShortLinkResp generateShortLink(String accessToken, String pageUrl, String pageTitle,
        Boolean isPermanent) throws IOException, NoSuchAlgorithmException, KeyManagementException,
        InstantiationException, IllegalAccessException {
        WeChatGenerateShortLinkReq req = new WeChatGenerateShortLinkReq();
        req.setPageUrl(pageUrl);
        req.setPageTitle(pageTitle);
        req.setIsPermanent(isPermanent);
        return generateShortLink(accessToken, req);
    }

    /**
     * 获取 Short Link（自定义配置）
     *
     * @param accessToken accessToken
     * @param weChatGenerateShortLinkReq 请求参数
     * @return 生成 Short Link 响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGenerateShortLinkResp generateShortLink(String accessToken,
        WeChatGenerateShortLinkReq weChatGenerateShortLinkReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/wxa/genwxashortlink?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatGenerateShortLinkReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatGenerateShortLinkResp.class, url, postValue,
            "chinkUtils-miniprogram-generateshortlink");
    }
}