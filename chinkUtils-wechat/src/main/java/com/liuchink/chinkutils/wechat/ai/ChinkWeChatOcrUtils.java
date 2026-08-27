package com.liuchink.chinkutils.wechat.ai;

import com.alibaba.fastjson2.JSON;
import com.liuchink.chinkutils.wechat.ai.bean.*;
import com.liuchink.chinkutils.wechat.common.ChinkWeChatSendRequestUtils;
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
public class ChinkWeChatOcrUtils {
    private static final String BOUNDARY = "----ChinkWeChatFormBoundary";

    private ChinkWeChatOcrUtils() {}

    /**
     * 菜单识别（通过图片URL）
     *
     * @param accessToken accessToken
     * @param imgUrl 图片URL
     * @return 菜单识别响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatMenuOcrResp menuOcrByUrl(String accessToken, String imgUrl) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String encodedImgUrl = URLEncoder.encode(imgUrl, StandardCharsets.UTF_8.name());
        String url = "https://api.weixin.qq.com/cv/ocr/menu?access_token=" + accessToken + "&img_url=" + encodedImgUrl;
        // GET方式请求，无请求体
        return ChinkWeChatSendRequestUtils.sendGetRequest(WeChatMenuOcrResp.class, url, "chinkUtils-ocr-menu-byurl");
    }

    /**
     * 菜单识别（通过上传图片文件）
     *
     * @param accessToken accessToken
     * @param filePath 图片文件路径（小于2M）
     * @return 菜单识别响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatMenuOcrResp menuOcrByFile(String accessToken, String filePath) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        return menuOcrByFile(accessToken, new File(filePath));
    }

    /**
     * 菜单识别（通过上传图片文件）
     *
     * @param accessToken accessToken
     * @param file 图片文件（小于2M）
     * @return 菜单识别响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatMenuOcrResp menuOcrByFile(String accessToken, File file) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cv/ocr/menu?access_token=" + accessToken;
        return uploadMultipartFile(WeChatMenuOcrResp.class, url, "img", file, "chinkUtils-ocr-menu-byfile");
    }

    /**
     * 通用印刷体识别（通过图片URL）
     *
     * @param accessToken accessToken
     * @param imgUrl 图片URL
     * @return 通用印刷体识别响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommOcrResp commOcrByUrl(String accessToken, String imgUrl) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String encodedImgUrl = URLEncoder.encode(imgUrl, StandardCharsets.UTF_8.name());
        String url = "https://api.weixin.qq.com/cv/ocr/comm?access_token=" + accessToken + "&img_url=" + encodedImgUrl;
        return ChinkWeChatSendRequestUtils.sendGetRequest(WeChatCommOcrResp.class, url, "chinkUtils-ocr-comm-byurl");
    }

    /**
     * 通用印刷体识别（通过上传图片文件）
     *
     * @param accessToken accessToken
     * @param filePath 图片文件路径（小于2M）
     * @return 通用印刷体识别响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommOcrResp commOcrByFile(String accessToken, String filePath) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        return commOcrByFile(accessToken, new File(filePath));
    }

    /**
     * 通用印刷体识别（通过上传图片文件）
     *
     * @param accessToken accessToken
     * @param file 图片文件（小于2M）
     * @return 通用印刷体识别响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommOcrResp commOcrByFile(String accessToken, File file) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cv/ocr/comm?access_token=" + accessToken;
        return uploadMultipartFile(WeChatCommOcrResp.class, url, "img", file, "chinkUtils-ocr-comm-byfile");
    }

    /**
     * 行驶证识别（通过图片URL）
     *
     * @param accessToken accessToken
     * @param imgUrl 图片URL
     * @return 行驶证识别响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatDrivingOcrResp drivingOcrByUrl(String accessToken, String imgUrl) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String encodedImgUrl = URLEncoder.encode(imgUrl, StandardCharsets.UTF_8.name());
        String url =
            "https://api.weixin.qq.com/cv/ocr/driving?access_token=" + accessToken + "&img_url=" + encodedImgUrl;
        return ChinkWeChatSendRequestUtils.sendGetRequest(WeChatDrivingOcrResp.class, url,
            "chinkUtils-ocr-driving-byurl");
    }

    /**
     * 行驶证识别（通过上传图片文件）
     *
     * @param accessToken accessToken
     * @param filePath 图片文件路径（小于2M）
     * @return 行驶证识别响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatDrivingOcrResp drivingOcrByFile(String accessToken, String filePath) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        return drivingOcrByFile(accessToken, new File(filePath));
    }

    /**
     * 行驶证识别（通过上传图片文件）
     *
     * @param accessToken accessToken
     * @param file 图片文件（小于2M）
     * @return 行驶证识别响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatDrivingOcrResp drivingOcrByFile(String accessToken, File file) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cv/ocr/driving?access_token=" + accessToken;
        return uploadMultipartFile(WeChatDrivingOcrResp.class, url, "img", file, "chinkUtils-ocr-driving-byfile");
    }

    /**
     * 银行卡识别（通过图片URL）
     *
     * @param accessToken accessToken
     * @param imgUrl 图片URL
     * @return 银行卡识别响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatBankcardOcrResp bankcardOcrByUrl(String accessToken, String imgUrl) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String encodedImgUrl = URLEncoder.encode(imgUrl, StandardCharsets.UTF_8.name());
        String url =
            "https://api.weixin.qq.com/cv/ocr/bankcard?access_token=" + accessToken + "&img_url=" + encodedImgUrl;
        return ChinkWeChatSendRequestUtils.sendGetRequest(WeChatBankcardOcrResp.class, url,
            "chinkUtils-ocr-bankcard-byurl");
    }

    /**
     * 银行卡识别（通过上传图片文件）
     *
     * @param accessToken accessToken
     * @param filePath 图片文件路径（小于2M）
     * @return 银行卡识别响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatBankcardOcrResp bankcardOcrByFile(String accessToken, String filePath) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        return bankcardOcrByFile(accessToken, new File(filePath));
    }

    /**
     * 银行卡识别（通过上传图片文件）
     *
     * @param accessToken accessToken
     * @param file 图片文件（小于2M）
     * @return 银行卡识别响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 非法访问异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatBankcardOcrResp bankcardOcrByFile(String accessToken, File file) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cv/ocr/bankcard?access_token=" + accessToken;
        return uploadMultipartFile(WeChatBankcardOcrResp.class, url, "img", file, "chinkUtils-ocr-bankcard-byfile");
    }

    /**
     * 营业执照识别（通过图片URL）
     *
     * @param accessToken accessToken
     * @param imgUrl 图片URL
     * @return 营业执照识别响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatBizLicenseOcrResp bizLicenseOcrByUrl(String accessToken, String imgUrl) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String encodedImgUrl = URLEncoder.encode(imgUrl, StandardCharsets.UTF_8.name());
        String url =
            "https://api.weixin.qq.com/cv/ocr/bizlicense?access_token=" + accessToken + "&img_url=" + encodedImgUrl;
        return ChinkWeChatSendRequestUtils.sendGetRequest(WeChatBizLicenseOcrResp.class, url,
            "chinkUtils-ocr-bizlicense-byurl");
    }

    /**
     * 营业执照识别（通过上传图片文件）
     *
     * @param accessToken accessToken
     * @param filePath 图片文件路径（小于2M）
     * @return 营业执照识别响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatBizLicenseOcrResp bizLicenseOcrByFile(String accessToken, String filePath) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        return bizLicenseOcrByFile(accessToken, new File(filePath));
    }

    /**
     * 营业执照识别（通过上传图片文件）
     *
     * @param accessToken accessToken
     * @param file 图片文件（小于2M）
     * @return 营业执照识别响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatBizLicenseOcrResp bizLicenseOcrByFile(String accessToken, File file) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cv/ocr/bizlicense?access_token=" + accessToken;
        return uploadMultipartFile(WeChatBizLicenseOcrResp.class, url, "img", file, "chinkUtils-ocr-bizlicense-byfile");
    }

    /**
     * 驾驶证识别（通过图片URL）
     *
     * @param accessToken accessToken
     * @param imgUrl 图片URL
     * @return 驾驶证识别响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatDrivingLicenseOcrResp drivingLicenseOcrByUrl(String accessToken, String imgUrl)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String encodedImgUrl = URLEncoder.encode(imgUrl, StandardCharsets.UTF_8.name());
        String url =
            "https://api.weixin.qq.com/cv/ocr/drivinglicense?access_token=" + accessToken + "&img_url=" + encodedImgUrl;
        return ChinkWeChatSendRequestUtils.sendGetRequest(WeChatDrivingLicenseOcrResp.class, url,
            "chinkUtils-ocr-drivinglicense-byurl");
    }

    /**
     * 驾驶证识别（通过上传图片文件）
     *
     * @param accessToken accessToken
     * @param filePath 图片文件路径（小于2M）
     * @return 驾驶证识别响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatDrivingLicenseOcrResp drivingLicenseOcrByFile(String accessToken, String filePath)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        return drivingLicenseOcrByFile(accessToken, new File(filePath));
    }

    /**
     * 驾驶证识别（通过上传图片文件）
     *
     * @param accessToken accessToken
     * @param file 图片文件（小于2M）
     * @return 驾驶证识别响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatDrivingLicenseOcrResp drivingLicenseOcrByFile(String accessToken, File file) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cv/ocr/drivinglicense?access_token=" + accessToken;
        return uploadMultipartFile(WeChatDrivingLicenseOcrResp.class, url, "img", file,
            "chinkUtils-ocr-drivinglicense-byfile");
    }

    /**
     * 身份证识别（通过图片URL）
     *
     * @param accessToken accessToken
     * @param imgUrl 图片URL
     * @return 身份证识别响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatIdcardOcrResp idcardOcrByUrl(String accessToken, String imgUrl) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String encodedImgUrl = URLEncoder.encode(imgUrl, StandardCharsets.UTF_8.name());
        String url =
            "https://api.weixin.qq.com/cv/ocr/idcard?access_token=" + accessToken + "&img_url=" + encodedImgUrl;
        return ChinkWeChatSendRequestUtils.sendGetRequest(WeChatIdcardOcrResp.class, url,
            "chinkUtils-ocr-idcard-byurl");
    }

    /**
     * 身份证识别（通过上传图片文件）
     *
     * @param accessToken accessToken
     * @param filePath 图片文件路径（小于2M）
     * @return 身份证识别响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatIdcardOcrResp idcardOcrByFile(String accessToken, String filePath) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        return idcardOcrByFile(accessToken, new File(filePath));
    }

    /**
     * 身份证识别（通过上传图片文件）
     *
     * @param accessToken accessToken
     * @param file 图片文件（小于2M）
     * @return 身份证识别响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatIdcardOcrResp idcardOcrByFile(String accessToken, File file) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cv/ocr/idcard?access_token=" + accessToken;
        return uploadMultipartFile(WeChatIdcardOcrResp.class, url, "img", file, "chinkUtils-ocr-idcard-byfile");
    }

    /**
     * 通用 multipart/form-data 文件上传
     */
    private static <T> T uploadMultipartFile(Class<T> clazz, String url, String fieldName, File file, String logPrefix)
        throws IOException {
        HttpURLConnection conn = null;
        try {
            URL urlObj = new URL(url);
            conn = (HttpURLConnection)urlObj.openConnection();
            conn.setRequestMethod("POST");
            conn.setDoOutput(true);
            conn.setDoInput(true);
            conn.setUseCaches(false);
            conn.setConnectTimeout(30000);
            conn.setReadTimeout(30000);
            conn.setRequestProperty("Content-Type", "multipart/form-data; boundary=" + BOUNDARY);
            conn.setRequestProperty("Connection", "Keep-Alive");

            try (DataOutputStream outputStream = new DataOutputStream(conn.getOutputStream())) {
                writeFilePart(outputStream, fieldName, file);
                outputStream.writeBytes("--" + BOUNDARY + "--\r\n");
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
    private static void writeFilePart(DataOutputStream outputStream, String fieldName, File file) throws IOException {
        String fileName = file.getName();
        outputStream.writeBytes("--" + BOUNDARY + "\r\n");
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
            case "jpg":
            case "jpeg":
                return "image/jpeg";
            case "png":
                return "image/png";
            case "gif":
                return "image/gif";
            case "bmp":
                return "image/bmp";
            default:
                return "application/octet-stream";
        }
    }
}