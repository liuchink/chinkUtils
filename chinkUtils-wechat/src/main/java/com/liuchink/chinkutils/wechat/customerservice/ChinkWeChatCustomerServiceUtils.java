package com.liuchink.chinkutils.wechat.customerservice;

import com.alibaba.fastjson2.JSON;
import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.wechat.common.ChinkWeChatSendRequestUtils;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;
import com.liuchink.chinkutils.wechat.customerservice.bean.*;
import lombok.extern.slf4j.Slf4j;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

/**
 * 微信客服消息处理类
 *
 * @author liugang
 * @since 2017/6/5 14:32
 */
@Slf4j
public final class ChinkWeChatCustomerServiceUtils {
    private static final String BOUNDARY = "----ChinkWeChatFormBoundary";

    private ChinkWeChatCustomerServiceUtils() {

    }

    /**
     * 设置客服头像
     *
     * @param accessToken accessToken
     * @param kfAccount 完整客服账号，格式：账号前缀@公众号微信号
     * @param filePath 头像文件路径（支持图片格式，大小5M以内）
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp uploadKfHeadImg(String accessToken, String kfAccount, String filePath)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        return uploadKfHeadImg(accessToken, kfAccount, new File(filePath));
    }

    /**
     * 设置客服头像
     *
     * @param accessToken accessToken
     * @param kfAccount 完整客服账号，格式：账号前缀@公众号微信号
     * @param file 头像文件
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp uploadKfHeadImg(String accessToken, String kfAccount, File file) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        // 构造URL
        String encodedKfAccount = URLEncoder.encode(kfAccount, StandardCharsets.UTF_8.name());
        String urlStr = "https://api.weixin.qq.com/customservice/kfaccount/uploadheadimg?access_token=" + accessToken
            + "&kf_account=" + encodedKfAccount;

        HttpURLConnection conn = null;
        try {
            URL url = new URL(urlStr);
            conn = (HttpURLConnection)url.openConnection();
            conn.setRequestMethod("POST");
            conn.setDoOutput(true);
            conn.setDoInput(true);
            conn.setUseCaches(false);
            conn.setConnectTimeout(30000);
            conn.setReadTimeout(30000);

            // 设置 multipart/form-datacube 请求头
            conn.setRequestProperty("Content-Type", "multipart/form-datacube; boundary=" + BOUNDARY);
            conn.setRequestProperty("Connection", "Keep-Alive");

            // 构建请求体
            try (DataOutputStream outputStream = new DataOutputStream(conn.getOutputStream())) {
                // 写入文件字段
                writeFilePart(outputStream, "media", file);
                // 写入结束边界
                outputStream.writeBytes("--" + BOUNDARY + "--\r\n");
                outputStream.flush();
            }

            // 获取响应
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

            log.debug("chinkUtils-customservice-uploadheadimg response: {}", responseBody);
            return JSON.parseObject(responseBody, WeChatCommonResp.class);

        } finally {
            if (conn != null) {
                conn.disconnect();
            }
        }
    }

    /**
     * 删除客服账号
     *
     * @param accessToken accessToken
     * @param weChatDeleteKfAccountReq 请求参数
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp deleteKfAccount(String accessToken,
        WeChatDeleteKfAccountReq weChatDeleteKfAccountReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/customservice/kfaccount/del?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatDeleteKfAccountReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatCommonResp.class, url, postValue,
            "chinkUtils-customservice-delete");
    }

    /**
     * 邀请绑定客服账号
     *
     * @param accessToken accessToken
     * @param weChatInviteKfWorkerReq 请求参数
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp inviteKfWorker(String accessToken, WeChatInviteKfWorkerReq weChatInviteKfWorkerReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/customservice/kfaccount/inviteworker?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatInviteKfWorkerReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatCommonResp.class, url, postValue,
            "chinkUtils-customservice-invite");
    }

    /**
     * 获取所有客服账号（无 business_id）
     *
     * @param accessToken accessToken
     * @return 客服列表响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetKfListResp getKfList(String accessToken) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        return getKfList(accessToken, null);
    }

    /**
     * 获取所有客服账号（带 business_id）
     *
     * @param accessToken accessToken
     * @param weChatGetKfListReq 请求参数
     * @return 客服列表响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetKfListResp getKfList(String accessToken, WeChatGetKfListReq weChatGetKfListReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        StringBuilder url = new StringBuilder("https://api.weixin.qq.com/cgi-bin/customservice/getkflist?access_token=")
            .append(accessToken);
        if (weChatGetKfListReq != null && weChatGetKfListReq.getBusinessId() != null
            && !weChatGetKfListReq.getBusinessId().isEmpty()) {
            url.append("&business_id=")
                .append(URLEncoder.encode(weChatGetKfListReq.getBusinessId(), StandardCharsets.UTF_8.name()));
        }
        return ChinkWeChatSendRequestUtils.sendGetRequest(WeChatGetKfListResp.class, url.toString(),
            "chinkUtils-customservice-getkflist");
    }

    /**
     * 添加客服账号
     *
     * @param accessToken accessToken
     * @param weChatAddKfAccountReq 请求参数
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp addKfAccount(String accessToken, WeChatAddKfAccountReq weChatAddKfAccountReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/customservice/kfaccount/add?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatAddKfAccountReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatCommonResp.class, url, postValue,
            "chinkUtils-customservice-add");
    }

    /**
     * 获取在线客服列表（无 business_id）
     *
     * @param accessToken accessToken
     * @return 在线客服列表响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetOnlineKfListResp getOnlineKfList(String accessToken) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        return getOnlineKfList(accessToken, null);
    }

    /**
     * 获取在线客服列表（带 business_id）
     *
     * @param accessToken accessToken
     * @param weChatGetOnlineKfListReq 请求参数
     * @return 在线客服列表响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetOnlineKfListResp getOnlineKfList(String accessToken,
        WeChatGetOnlineKfListReq weChatGetOnlineKfListReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        StringBuilder url =
            new StringBuilder("https://api.weixin.qq.com/cgi-bin/customservice/getonlinekflist?access_token=")
                .append(accessToken);
        if (weChatGetOnlineKfListReq != null && weChatGetOnlineKfListReq.getBusinessId() != null
            && !weChatGetOnlineKfListReq.getBusinessId().isEmpty()) {
            url.append("&business_id=")
                .append(URLEncoder.encode(weChatGetOnlineKfListReq.getBusinessId(), StandardCharsets.UTF_8.name()));
        }
        return ChinkWeChatSendRequestUtils.sendGetRequest(WeChatGetOnlineKfListResp.class, url.toString(),
            "chinkUtils-customservice-getonlinekflist");
    }

    /**
     * 修改客服账号
     *
     * @param accessToken accessToken
     * @param weChatUpdateKfAccountReq 请求参数
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp updateKfAccount(String accessToken,
        WeChatUpdateKfAccountReq weChatUpdateKfAccountReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/customservice/kfaccount/update?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatUpdateKfAccountReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatCommonResp.class, url, postValue,
            "chinkUtils-customservice-update");
    }

    /**
     * 获取客服会话列表
     *
     * @param accessToken accessToken
     * @param weChatGetKfSessionListReq 请求参数
     * @return 会话列表响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetKfSessionListResp getKfSessionList(String accessToken,
        WeChatGetKfSessionListReq weChatGetKfSessionListReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String encodedKfAccount =
            URLEncoder.encode(weChatGetKfSessionListReq.getKfAccount(), StandardCharsets.UTF_8.name());
        String url = "https://api.weixin.qq.com/customservice/kfsession/getsessionlist?access_token=" + accessToken
            + "&kf_account=" + encodedKfAccount;
        return ChinkWeChatSendRequestUtils.sendGetRequest(WeChatGetKfSessionListResp.class, url,
            "chinkUtils-customservice-getsessionlist");
    }

    /**
     * 关闭会话
     *
     * @param accessToken accessToken
     * @param weChatCloseSessionReq 请求参数
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp closeSession(String accessToken, WeChatCloseSessionReq weChatCloseSessionReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/customservice/kfsession/close?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatCloseSessionReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatCommonResp.class, url, postValue,
            "chinkUtils-customservice-closesession");
    }

    /**
     * 创建会话
     *
     * @param accessToken accessToken
     * @param weChatCreateKfSessionReq 请求参数
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp createKfSession(String accessToken,
        WeChatCreateKfSessionReq weChatCreateKfSessionReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/customservice/kfsession/create?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatCreateKfSessionReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatCommonResp.class, url, postValue,
            "chinkUtils-customservice-createsession");
    }

    /**
     * 获取客户会话状态
     *
     * @param accessToken accessToken
     * @param weChatGetKfSessionReq 请求参数
     * @return 会话状态响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetKfSessionResp getKfSession(String accessToken, WeChatGetKfSessionReq weChatGetKfSessionReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String encodedOpenId = URLEncoder.encode(weChatGetKfSessionReq.getOpenId(), StandardCharsets.UTF_8.name());
        String url = "https://api.weixin.qq.com/customservice/kfsession/getsession?access_token=" + accessToken
            + "&openid=" + encodedOpenId;
        return ChinkWeChatSendRequestUtils.sendGetRequest(WeChatGetKfSessionResp.class, url,
            "chinkUtils-customservice-getsession");
    }

    /**
     * 获取未接入会话列表
     *
     * @param accessToken accessToken
     * @return 未接入会话列表响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetWaitCaseResp getWaitCase(String accessToken) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/customservice/kfsession/getwaitcase?access_token=" + accessToken;
        return ChinkWeChatSendRequestUtils.sendGetRequest(WeChatGetWaitCaseResp.class, url,
            "chinkUtils-customservice-getwaitcase");
    }

    /**
     * 获取聊天记录（无参调用，查询最近24小时记录，最多10000条）
     *
     * @param accessToken accessToken
     * @return 聊天记录响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetMsgListResp getMsgList(String accessToken) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/customservice/msgrecord/getmsglist?access_token=" + accessToken;
        // 该接口为POST，但无请求体，发送空JSON
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatGetMsgListResp.class, url, "{}",
            "chinkUtils-customservice-getmsglist");
    }

    /**
     * 设置客服输入状态
     *
     * @param accessToken accessToken
     * @param weChatSetTypingReq 请求参数
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp setTyping(String accessToken, WeChatSetTypingReq weChatSetTypingReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/message/custom/typing?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatSetTypingReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatCommonResp.class, url, postValue,
            "chinkUtils-customservice-typing");
    }

    /**
     * 发送客服消息
     *
     * @param accessToken accessToken
     * @param weChatSendCustomMsgReq 请求参数
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp sendCustomMsg(String accessToken, WeChatSendCustomMsgReq weChatSendCustomMsgReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/message/custom/send?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatSendCustomMsgReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatCommonResp.class, url, postValue,
            "chinkUtils-customservice-send");
    }

    /**
     * 写入文件字段到 multipart 请求体
     */
    private static void writeFilePart(DataOutputStream outputStream, String fieldName, File file) throws IOException {
        String fileName = file.getName();
        // 写入边界
        outputStream.writeBytes("--" + BOUNDARY + "\r\n");
        // 写入 Content-Disposition
        outputStream.writeBytes(
            "Content-Disposition: form-datacube; name=\"" + fieldName + "\"; filename=\"" + fileName + "\"\r\n");
        // 写入 Content-Type（根据文件扩展名简单判断）
        String contentType = getContentType(fileName);
        outputStream.writeBytes("Content-Type: " + contentType + "\r\n");
        outputStream.writeBytes("\r\n");

        // 写入文件内容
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
