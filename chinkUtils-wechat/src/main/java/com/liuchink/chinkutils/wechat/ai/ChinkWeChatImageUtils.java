package com.liuchink.chinkutils.wechat.ai;

import com.alibaba.fastjson2.JSON;
import com.liuchink.chinkutils.wechat.ai.bean.WeChatImgAiCropResp;
import com.liuchink.chinkutils.wechat.ai.bean.WeChatImgQrCodeResp;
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
public class ChinkWeChatImageUtils {
    private static final String BOUNDARY = "----ChinkWeChatFormBoundary";

    private ChinkWeChatImageUtils() {}

    /**
     * 图片智能裁剪（通过图片URL，自动裁剪最佳宽高比）
     *
     * @param accessToken accessToken
     * @param imgUrl 图片URL
     * @return 图片智能裁剪响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatImgAiCropResp imgAiCropByUrl(String accessToken, String imgUrl) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        return imgAiCropByUrl(accessToken, imgUrl, null);
    }

    /**
     * 图片智能裁剪（通过图片URL，指定宽高比）
     *
     * @param accessToken accessToken
     * @param imgUrl 图片URL
     * @param ratios 宽高比，多个以英文逗号分隔，最多5个
     * @return 图片智能裁剪响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatImgAiCropResp imgAiCropByUrl(String accessToken, String imgUrl, String ratios)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        StringBuilder url =
            new StringBuilder("https://api.weixin.qq.com/cv/img/aicrop?access_token=").append(accessToken);
        if (imgUrl != null && !imgUrl.isEmpty()) {
            url.append("&img_url=").append(URLEncoder.encode(imgUrl, StandardCharsets.UTF_8.name()));
        }
        // 使用 POST 请求，ratios 作为 form-data 参数
        return uploadFormData(WeChatImgAiCropResp.class, url.toString(), ratios, "chinkUtils-image-aicrop-byurl");
    }

    /**
     * 图片智能裁剪（通过上传图片文件，自动裁剪最佳宽高比）
     *
     * @param accessToken accessToken
     * @param filePath 图片文件路径（小于2M）
     * @return 图片智能裁剪响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatImgAiCropResp imgAiCropByFile(String accessToken, String filePath) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        return imgAiCropByFile(accessToken, new File(filePath), null);
    }

    /**
     * 图片智能裁剪（通过上传图片文件，自动裁剪最佳宽高比）
     *
     * @param accessToken accessToken
     * @param file 图片文件（小于2M）
     * @return 图片智能裁剪响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatImgAiCropResp imgAiCropByFile(String accessToken, File file) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        return imgAiCropByFile(accessToken, file, null);
    }

    /**
     * 图片智能裁剪（通过上传图片文件，指定宽高比）
     *
     * @param accessToken accessToken
     * @param filePath 图片文件路径（小于2M）
     * @param ratios 宽高比，多个以英文逗号分隔，最多5个
     * @return 图片智能裁剪响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatImgAiCropResp imgAiCropByFile(String accessToken, String filePath, String ratios)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        return imgAiCropByFile(accessToken, new File(filePath), ratios);
    }

    /**
     * 图片智能裁剪（通过上传图片文件，指定宽高比）
     *
     * @param accessToken accessToken
     * @param file 图片文件（小于2M）
     * @param ratios 宽高比，多个以英文逗号分隔，最多5个
     * @return 图片智能裁剪响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatImgAiCropResp imgAiCropByFile(String accessToken, File file, String ratios) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cv/img/aicrop?access_token=" + accessToken;
        return uploadMultipartFile(WeChatImgAiCropResp.class, url, "img", file, ratios,
            "chinkUtils-image-aicrop-byfile");
    }
    /**
     * 二维码/条码识别（通过图片URL）
     *
     * @param accessToken accessToken
     * @param imgUrl      图片URL
     * @return 二维码/条码识别响应
     * @throws IOException                  IO异常
     * @throws NoSuchAlgorithmException     算法异常
     * @throws KeyManagementException       密钥管理异常
     * @throws InstantiationException       实例化异常
     * @throws IllegalAccessException       非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatImgQrCodeResp imgQrCodeByUrl(String accessToken, String imgUrl)
            throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
            IllegalAccessException {
        String encodedImgUrl = URLEncoder.encode(imgUrl, StandardCharsets.UTF_8.name());
        String url = "https://api.weixin.qq.com/cv/img/qrcode?access_token=" + accessToken
                + "&img_url=" + encodedImgUrl;
        return ChinkWeChatSendRequestUtils.sendGetRequest(WeChatImgQrCodeResp.class, url,
                "chinkUtils-image-qrcode-byurl");
    }

    /**
     * 二维码/条码识别（通过上传图片文件）
     *
     * @param accessToken accessToken
     * @param filePath    图片文件路径（小于2M）
     * @return 二维码/条码识别响应
     * @throws IOException                  IO异常
     * @throws NoSuchAlgorithmException     算法异常
     * @throws KeyManagementException       密钥管理异常
     * @throws InstantiationException       实例化异常
     * @throws IllegalAccessException       非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatImgQrCodeResp imgQrCodeByFile(String accessToken, String filePath)
            throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
            IllegalAccessException {
        return imgQrCodeByFile(accessToken, new File(filePath));
    }

    /**
     * 二维码/条码识别（通过上传图片文件）
     *
     * @param accessToken accessToken
     * @param file        图片文件（小于2M）
     * @return 二维码/条码识别响应
     * @throws IOException                  IO异常
     * @throws NoSuchAlgorithmException     算法异常
     * @throws KeyManagementException       密钥管理异常
     * @throws InstantiationException       实例化异常
     * @throws IllegalAccessException       非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatImgQrCodeResp imgQrCodeByFile(String accessToken, File file)
            throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
            IllegalAccessException {
        String url = "https://api.weixin.qq.com/cv/img/qrcode?access_token=" + accessToken;
        return uploadMultipartFile(WeChatImgQrCodeResp.class, url, "img", file, null,
                "chinkUtils-image-qrcode-byfile");
    }
    /**
     * 通用 multipart/form-data 文件上传（带ratios参数）
     */
    private static <T> T uploadMultipartFile(Class<T> clazz, String url, String fieldName, File file, String ratios,
        String logPrefix) throws IOException {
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
                // 写入 ratios 字段（如果有）
                if (ratios != null && !ratios.isEmpty()) {
                    writeTextField(outputStream, "ratios", ratios);
                }
                // 写入文件字段
                writeFilePart(outputStream, fieldName, file);
                // 写入结束边界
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
     * 通用 form-data 上传（仅带ratios参数，无文件）
     */
    private static <T> T uploadFormData(Class<T> clazz, String url, String ratios, String logPrefix)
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
                if (ratios != null && !ratios.isEmpty()) {
                    writeTextField(outputStream, "ratios", ratios);
                }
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
     * 写入文本字段到 multipart 请求体
     */
    private static void writeTextField(DataOutputStream outputStream, String fieldName, String value)
        throws IOException {
        outputStream.writeBytes("--" + BOUNDARY + "\r\n");
        outputStream.writeBytes("Content-Disposition: form-data; name=\"" + fieldName + "\"\r\n");
        outputStream.writeBytes("\r\n");
        outputStream.writeBytes(value + "\r\n");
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