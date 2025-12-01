package com.liuchink.chinkutils.net;

import cn.hutool.core.convert.Convert;
import com.liuchink.chinkutils.net.bean.HttpProxy;
import com.liuchink.chinkutils.net.bean.HttpResponse;
import com.liuchink.chinkutils.net.bean.TrustAllManager;
import lombok.extern.slf4j.Slf4j;
import okhttp3.*;
import org.apache.commons.lang3.StringUtils;
import org.apache.http.HttpHeaders;
import org.apache.http.ssl.SSLContexts;

import javax.net.ssl.*;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.UnknownHostException;
import java.nio.charset.StandardCharsets;
import java.security.*;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/**
 * http请求工具类
 *
 * @author liugang
 * @since 2020/10/27 16:08 2020/10/27 16:08
 */
@Slf4j
public class ChinkOkHttpV2Utils {
    private int connTimeout = 10000;
    private int readTimeout = 120000;
    private int writeTimeout = 120000;
    private static final int CALL_TIMEOUT_OFFSET = 10000;
    private int callTimeout = connTimeout + readTimeout + writeTimeout + CALL_TIMEOUT_OFFSET;
    private static final int MAX_IDLE_CONNECTIONS = 32;
    private static final long KEEP_ALIVE_DURATION = 5 * 60L;
    private volatile OkHttpClient okHttpClient;
    private volatile OkHttpClient okHttpClientSsl;
    private HttpProxy httpProxy;
    private static final String USER_AGENT_UPLOAD = "chinkUtils File Upload";

    public ChinkOkHttpV2Utils() {}

    public ChinkOkHttpV2Utils(HttpProxy httpProxy) {
        if (httpProxy != null) {
            this.httpProxy = httpProxy;
        }
    }

    public ChinkOkHttpV2Utils(int connTimeout, HttpProxy httpProxy) {
        this.connTimeout = connTimeout;
        callTimeout = connTimeout + readTimeout + writeTimeout + CALL_TIMEOUT_OFFSET;
        if (httpProxy != null) {
            this.httpProxy = httpProxy;
        }
    }

    public ChinkOkHttpV2Utils(int connTimeout, int readTimeout, HttpProxy httpProxy) {
        this.connTimeout = connTimeout;
        this.readTimeout = readTimeout;
        callTimeout = connTimeout + readTimeout + writeTimeout + CALL_TIMEOUT_OFFSET;
        if (httpProxy != null) {
            this.httpProxy = httpProxy;
        }
    }

    public ChinkOkHttpV2Utils(int connTimeout, int readTimeout, int writeTimeout, HttpProxy httpProxy) {
        this.connTimeout = connTimeout;
        this.readTimeout = readTimeout;
        this.writeTimeout = writeTimeout;
        callTimeout = connTimeout + readTimeout + writeTimeout + CALL_TIMEOUT_OFFSET;
        if (httpProxy != null) {
            this.httpProxy = httpProxy;
        }
    }

    public ChinkOkHttpV2Utils(int connTimeout, int readTimeout, int writeTimeout, int callTimeout,
        HttpProxy httpProxy) {
        this.connTimeout = connTimeout;
        this.readTimeout = readTimeout;
        this.writeTimeout = writeTimeout;
        this.callTimeout = callTimeout;
        if (httpProxy != null) {
            this.httpProxy = httpProxy;
        }
    }

    // ----------------GET----------------
    /**
     *
     * doHttpGet
     *
     * @param url url
     *
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2022/11/21 16:50
     */
    public HttpResponse doHttpGet(String url, boolean isByte)
        throws NoSuchAlgorithmException, IOException, KeyManagementException {
        Response response = sendGetRequest(url, null, null);
        return parseResponse(response, isByte);
    }

    /**
     *
     * doHttpGet
     *
     * @param url url
     *
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2022/11/21 16:50
     */
    public HttpResponse doHttpGet(String url, Map<String, Object> params, boolean isByte)
        throws NoSuchAlgorithmException, IOException, KeyManagementException {
        Response response = sendGetRequest(url, params, null);
        return parseResponse(response, isByte);
    }

    /**
     *
     * doHttpGet
     *
     * @param url url
     *
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2022/11/21 16:50
     */
    public HttpResponse doHttpGet(String url, Map<String, Object> params, Map<String, String> header, boolean isByte)
        throws NoSuchAlgorithmException, IOException, KeyManagementException {
        Response response = sendGetRequest(url, params, header);
        return parseResponse(response, isByte);
    }

    /**
     * 发送请求
     *
     * @param header header
     * @param params params
     * @param url url
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return okhttp3.Response
     * @author liugang
     * @since 2020/10/27 16:08
     */
    private Response sendGetRequest(String url, Map<String, Object> params, Map<String, String> header)
        throws NoSuchAlgorithmException, KeyManagementException, IOException {
        StringBuilder urlStr = new StringBuilder();
        final OkHttpClient client = getOkHttpClient();
        if (params != null) {
            urlStr.append(url).append("?");
            for (Map.Entry<String, Object> entry : params.entrySet()) {
                urlStr.append(entry.getKey()).append("=").append(entry.getValue()).append("&");
            }
            url = StringUtils.substring(urlStr.toString(), 0, urlStr.toString().length() - 1);
        }
        Request.Builder requestBuilder = new Request.Builder();
        if (header != null) {
            for (Map.Entry<String, String> stringEntry : header.entrySet()) {
                requestBuilder.addHeader(stringEntry.getKey(), stringEntry.getValue());
            }
        }
        Request request = requestBuilder.url(url).build();
        return client.newCall(request).execute();
    }

    // ----------------POST----------------
    /**
     * POST
     *
     * @param url url
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public HttpResponse doHttpPost(String url, boolean isByte)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPostRequest(url, null, null);
        return parseResponse(response, isByte);
    }

    /**
     * POST
     *
     * @param url url
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public HttpResponse doHttpPost(String url, Map<String, Object> params, boolean isByte)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPostRequest(url, params, null);
        return parseResponse(response, isByte);
    }

    /**
     * POST
     *
     * @param url url
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public HttpResponse doHttpPost(String url, Map<String, Object> params, Map<String, String> header, boolean isByte)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPostRequest(url, params, header);
        return parseResponse(response, isByte);
    }

    /**
     * 发送请求
     *
     * @param url url
     * @param postBody postBody
     * @param header header
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return okhttp3.Response
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public Response sendPostRequest(String url, Map<String, Object> postBody, Map<String, String> header)
        throws NoSuchAlgorithmException, KeyManagementException, IOException {
        final OkHttpClient client = getOkHttpClient();
        FormBody.Builder builder = new FormBody.Builder();
        if (postBody != null) {
            for (Map.Entry<String, Object> entry : postBody.entrySet()) {
                if (entry.getValue() != null) {
                    builder.add(entry.getKey(), Convert.toStr(entry.getValue()));
                }
            }
        }
        Request.Builder requestBuilder = new Request.Builder();
        if (header != null) {
            for (Map.Entry<String, String> stringEntry : header.entrySet()) {
                requestBuilder.addHeader(stringEntry.getKey(), stringEntry.getValue());
            }
        }
        Request request = requestBuilder.url(url).post(builder.build()).build();
        return client.newCall(request).execute();
    }

    /**
     * POST
     *
     * @param url url
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public HttpResponse doHttpPost(String url, String postBody, boolean isByte)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPostRequest(url, postBody, null, ChinkHttpMediaType.APPLICATION_JSON);
        return parseResponse(response, isByte);
    }

    /**
     * POST
     *
     * @param url url
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public HttpResponse doHttpPost(String url, String postBody, Map<String, String> header, boolean isByte)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPostRequest(url, postBody, header, ChinkHttpMediaType.APPLICATION_JSON);
        return parseResponse(response, isByte);
    }

    /**
     * POST
     *
     * @param url url
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public HttpResponse doHttpPost(String url, String postBody, Map<String, String> header, MediaType mediaType,
        boolean isByte) throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPostRequest(url, postBody, header, mediaType);
        return parseResponse(response, isByte);
    }

    /**
     * 以POST方式请求URL地址
     *
     * @param url url
     * @param postBody postBody
     * @param credentialPath credentialPath
     * @param password password
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @throws UnrecoverableKeyException UnrecoverableKeyException
     * @throws CertificateException CertificateException
     * @throws KeyStoreException KeyStoreException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public HttpResponse doHttpPostWithSsl(String url, String postBody, String credentialPath, String password,
        boolean isByte) throws IOException, UnrecoverableKeyException, CertificateException, NoSuchAlgorithmException,
        KeyStoreException, KeyManagementException {
        Response response = sendPostRequestWithSsl(url, postBody, connTimeout, ChinkHttpMediaType.APPLICATION_JSON,
            null, credentialPath, password);
        return parseResponse(response, isByte);
    }

    /**
     * 发送请求
     *
     * @param url url
     * @param header header
     * @param mediaType mediaType
     * @param postBody postBody
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return okhttp3.Response
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public Response sendPostRequest(String url, String postBody, Map<String, String> header, MediaType mediaType)
        throws NoSuchAlgorithmException, KeyManagementException, IOException {
        final OkHttpClient client = getOkHttpClient();
        Request.Builder requestBuild = new Request.Builder();
        if (header != null) {
            for (Map.Entry<String, String> stringEntry : header.entrySet()) {
                requestBuild.addHeader(stringEntry.getKey(), stringEntry.getValue());
            }
        }
        postBody = StringUtils.defaultString(postBody, null);
        Request request = requestBuild.url(url).post(RequestBody.create(postBody, mediaType)).build();
        return client.newCall(request).execute();
    }

    /**
     * 发送请求
     *
     * @param url url
     * @param header header
     * @param mediaType mediaType
     * @param postBody postBody
     * @param timeOut timeOut
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return okhttp3.Response
     * @author liugang
     * @since 2020/10/27 16:08
     */
    private Response sendPostRequestWithSsl(String url, String postBody, int timeOut, MediaType mediaType,
        Map<String, String> header, String credentialPath, String password) throws NoSuchAlgorithmException,
        KeyManagementException, IOException, UnrecoverableKeyException, CertificateException, KeyStoreException {
        OkHttpClient client = initOkHttpClientWithSsl(timeOut, credentialPath, password, null);
        Request.Builder requestBuild = new Request.Builder();
        if (header != null) {
            for (Map.Entry<String, String> stringEntry : header.entrySet()) {
                requestBuild.addHeader(stringEntry.getKey(), stringEntry.getValue());
            }
        }
        postBody = StringUtils.defaultString(postBody, "");
        Request request = requestBuild.url(url).post(RequestBody.create(postBody, mediaType)).build();
        return client.newCall(request).execute();
    }

    // ----------------------------------------------------------------------------------------
    /**
     * POST
     *
     * @param url url
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public HttpResponse doHttpDelete(String url, boolean isByte)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendDeleteRequest(url, null, null);
        return parseResponse(response, isByte);
    }

    /**
     * POST
     *
     * @param url url
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public HttpResponse doHttpDelete(String url, Map<String, Object> params, boolean isByte)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendDeleteRequest(url, params, null);
        return parseResponse(response, isByte);
    }

    /**
     * POST
     *
     * @param url url
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public HttpResponse doHttpDelete(String url, Map<String, Object> params, Map<String, String> header, boolean isByte)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendDeleteRequest(url, params, header);
        return parseResponse(response, isByte);
    }

    /**
     * 发送请求
     *
     * @param url url
     * @param postBody postBody
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return okhttp3.Response
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public Response sendDeleteRequest(String url, Map<String, Object> postBody, Map<String, String> header)
        throws NoSuchAlgorithmException, KeyManagementException, IOException {
        final OkHttpClient client = getOkHttpClient();
        FormBody.Builder builder = new FormBody.Builder();
        if (postBody != null) {
            for (Map.Entry<String, Object> entry : postBody.entrySet()) {
                if (entry.getValue() != null) {
                    builder.add(entry.getKey(), Convert.toStr(entry.getValue()));
                }
            }
        }
        Request.Builder requestBuilder = new Request.Builder();
        if (header != null) {
            for (Map.Entry<String, String> stringEntry : header.entrySet()) {
                requestBuilder.addHeader(stringEntry.getKey(), stringEntry.getValue());
            }
        }
        Request request = requestBuilder.url(url).delete(builder.build()).build();
        return client.newCall(request).execute();
    }

    /**
     * POST
     *
     * @param url url
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public HttpResponse doHttpDelete(String url, String postBody, boolean isByte)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendDeleteRequest(url, postBody, null, ChinkHttpMediaType.APPLICATION_JSON);
        return parseResponse(response, isByte);
    }

    /**
     * POST
     *
     * @param url url
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public HttpResponse doHttpDelete(String url, String postBody, Map<String, String> header, boolean isByte)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendDeleteRequest(url, postBody, header, ChinkHttpMediaType.APPLICATION_JSON);
        return parseResponse(response, isByte);
    }

    /**
     * POST
     *
     * @param url url
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public HttpResponse doHttpDelete(String url, String postBody, Map<String, String> header, MediaType mediaType,
        boolean isByte) throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendDeleteRequest(url, postBody, header, mediaType);
        return parseResponse(response, isByte);
    }

    /**
     * 发送请求
     *
     * @param url url
     * @param header header
     * @param mediaType mediaType
     * @param postBody postBody
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return okhttp3.Response
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public Response sendDeleteRequest(String url, String postBody, Map<String, String> header, MediaType mediaType)
        throws NoSuchAlgorithmException, KeyManagementException, IOException {
        final OkHttpClient client = getOkHttpClient();
        Request.Builder requestBuild = new Request.Builder();
        if (header != null) {
            for (Map.Entry<String, String> stringEntry : header.entrySet()) {
                requestBuild.addHeader(stringEntry.getKey(), stringEntry.getValue());
            }
        }
        postBody = StringUtils.defaultString(postBody, "");
        Request request = requestBuild.url(url).delete(RequestBody.create(postBody, mediaType)).build();
        return client.newCall(request).execute();
    }

    // ----------------------------------------------------------------------------------------
    /**
     * POST
     *
     * @param url url
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public HttpResponse doHttpPut(String url, boolean isByte)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPutRequest(url, null, null);
        return parseResponse(response, isByte);
    }

    /**
     * POST
     *
     * @param url url
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public HttpResponse doHttpPut(String url, Map<String, Object> params, boolean isByte)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPutRequest(url, params, null);
        return parseResponse(response, isByte);
    }

    /**
     * POST
     *
     * @param url url
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public HttpResponse doHttpPut(String url, Map<String, Object> params, Map<String, String> header, boolean isByte)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPutRequest(url, params, header);
        return parseResponse(response, isByte);
    }

    /**
     * 发送请求
     *
     * @param url url
     * @param postBody postBody
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return okhttp3.Response
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public Response sendPutRequest(String url, Map<String, Object> postBody, Map<String, String> header)
        throws NoSuchAlgorithmException, KeyManagementException, IOException {
        final OkHttpClient client = getOkHttpClient();
        FormBody.Builder builder = new FormBody.Builder();
        if (postBody != null) {
            for (Map.Entry<String, Object> entry : postBody.entrySet()) {
                if (entry.getValue() != null) {
                    builder.add(entry.getKey(), Convert.toStr(entry.getValue()));
                }
            }
        }
        Request.Builder requestBuilder = new Request.Builder();
        if (header != null) {
            for (Map.Entry<String, String> stringEntry : header.entrySet()) {
                requestBuilder.addHeader(stringEntry.getKey(), stringEntry.getValue());
            }
        }
        Request request = requestBuilder.url(url).put(builder.build()).build();
        return client.newCall(request).execute();
    }

    /**
     * POST
     *
     * @param url url
     * @param postBody postBody
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public HttpResponse doHttpPut(String url, String postBody, boolean isByte)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPutRequest(url, postBody, null, ChinkHttpMediaType.APPLICATION_JSON);
        return parseResponse(response, isByte);
    }

    /**
     * POST
     *
     * @param url url
     * @param postBody postBody
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public HttpResponse doHttpPut(String url, String postBody, Map<String, String> header, boolean isByte)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPutRequest(url, postBody, header, ChinkHttpMediaType.APPLICATION_JSON);
        return parseResponse(response, isByte);
    }

    /**
     * POST
     *
     * @param url url
     * @param postBody postBody
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public HttpResponse doHttpPut(String url, String postBody, Map<String, String> header, MediaType mediaType,
        boolean isByte) throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPutRequest(url, postBody, header, mediaType);
        return parseResponse(response, isByte);
    }

    /**
     * 发送请求
     *
     * @param url url
     * @param header header
     * @param mediaType mediaType
     * @param postBody postBody
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return okhttp3.Response
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public Response sendPutRequest(String url, String postBody, Map<String, String> header, MediaType mediaType)
        throws NoSuchAlgorithmException, KeyManagementException, IOException {
        OkHttpClient client = getOkHttpClient();
        Request.Builder requestBuild = new Request.Builder();
        if (header != null) {
            for (Map.Entry<String, String> stringEntry : header.entrySet()) {
                requestBuild.addHeader(stringEntry.getKey(), stringEntry.getValue());
            }
        }
        postBody = StringUtils.defaultString(postBody, "");
        Request request = requestBuild.url(url).put(RequestBody.create(postBody, mediaType)).build();
        return client.newCall(request).execute();
    }

    // ----------------------------------------------------------------------------------------
    /**
     *
     * 文件上传
     *
     * @param url url
     * @param file file
     * @param additionalParams additionalParams
     * @param header header
     * @param fileFieldName fileFieldName
     * @return okhttp3.Response
     * @author liugang
     * @since 2025/11/11 9:17
     */
    public HttpResponse uploadFile(String url, File file, String fileFieldName,
        java.util.Map<String, String> additionalParams, Map<String, String> header, boolean isByte)
        throws IOException, NoSuchAlgorithmException, KeyManagementException {
        return uploadFile(url, file, fileFieldName, file.getName(), additionalParams, header, isByte);
    }

    /**
     *
     * 文件上传
     *
     * @param url url
     * @param file file
     * @param additionalParams additionalParams
     * @param header header
     * @param fileFieldName fileFieldName
     * @return okhttp3.Response
     * @author liugang
     * @since 2025/11/11 9:17
     */
    public HttpResponse uploadFile(String url, File file, String fileFieldName, String fileName,
        java.util.Map<String, String> additionalParams, Map<String, String> header, boolean isByte)
        throws IOException, NoSuchAlgorithmException, KeyManagementException {
        OkHttpClient client = getOkHttpClient();
        // 构建Multipart请求体
        MultipartBody.Builder builder = new MultipartBody.Builder().setType(MultipartBody.FORM).addFormDataPart(
            fileFieldName, fileName, RequestBody.create(file, ChinkHttpMediaType.APPLICATION_OCTET_STREAM));
        // 添加额外的表单参数
        if (additionalParams != null) {
            for (java.util.Map.Entry<String, String> entry : additionalParams.entrySet()) {
                builder.addFormDataPart(entry.getKey(), entry.getValue());
            }
        }
        RequestBody requestBody = builder.build();
        Request.Builder requestBuild = new Request.Builder();
        if (header != null) {
            for (Map.Entry<String, String> stringEntry : header.entrySet()) {
                requestBuild.addHeader(stringEntry.getKey(), stringEntry.getValue());
            }
        }
        // 构建请求
        Request request =
            requestBuild.url(url).post(requestBody).addHeader(HttpHeaders.USER_AGENT, USER_AGENT_UPLOAD).build();
        // 执行请求
        return parseResponse(client.newCall(request).execute(), isByte);
    }

    /**
     *
     * 文件上传
     *
     * @param url url
     * @param file file
     * @param additionalParams additionalParams
     * @param header header
     * @param fileFieldName fileFieldName
     * @return okhttp3.Response
     * @author liugang
     * @since 2025/11/11 9:17
     */
    public HttpResponse uploadFile(String url, File[] file, String fileFieldName, String fileName,
        java.util.Map<String, String> additionalParams, Map<String, String> header, boolean isByte)
        throws IOException, NoSuchAlgorithmException, KeyManagementException {
        OkHttpClient client = getOkHttpClient();
        // 构建Multipart请求体
        MultipartBody.Builder builder = new MultipartBody.Builder().setType(MultipartBody.FORM);
        for (File fileTemp : file) {
            builder.addFormDataPart(fileFieldName, fileName,
                RequestBody.create(fileTemp, ChinkHttpMediaType.APPLICATION_OCTET_STREAM));
        }
        // 添加额外的表单参数
        if (additionalParams != null) {
            for (java.util.Map.Entry<String, String> entry : additionalParams.entrySet()) {
                builder.addFormDataPart(entry.getKey(), entry.getValue());
            }
        }
        RequestBody requestBody = builder.build();
        Request.Builder requestBuild = new Request.Builder();
        if (header != null) {
            for (Map.Entry<String, String> stringEntry : header.entrySet()) {
                requestBuild.addHeader(stringEntry.getKey(), stringEntry.getValue());
            }
        }
        // 构建请求
        Request request =
            requestBuild.url(url).post(requestBody).addHeader(HttpHeaders.USER_AGENT, USER_AGENT_UPLOAD).build();
        // 执行请求
        return parseResponse(client.newCall(request).execute(), isByte);
    }

    /**
     *
     * 文件上传
     *
     * @param url url
     * @param fileData fileData
     * @param additionalParams additionalParams
     * @param fileName fileName
     * @param header header
     * @param fileFieldName fileFieldName
     * @return okhttp3.Response
     * @author liugang
     * @since 2025/11/11 9:17
     */
    public HttpResponse uploadFileByte(String url, byte[] fileData, String fileFieldName, String fileName,
        java.util.Map<String, String> additionalParams, Map<String, String> header, boolean isByte)
        throws IOException, NoSuchAlgorithmException, KeyManagementException {
        OkHttpClient client = getOkHttpClient();
        // 构建Multipart请求体
        MultipartBody.Builder builder = new MultipartBody.Builder().setType(MultipartBody.FORM).addFormDataPart(
            fileFieldName, fileName, RequestBody.create(fileData, ChinkHttpMediaType.APPLICATION_OCTET_STREAM));
        // 添加额外的表单参数
        if (additionalParams != null) {
            for (java.util.Map.Entry<String, String> entry : additionalParams.entrySet()) {
                builder.addFormDataPart(entry.getKey(), entry.getValue());
            }
        }
        RequestBody requestBody = builder.build();
        Request.Builder requestBuild = new Request.Builder();
        if (header != null) {
            for (Map.Entry<String, String> stringEntry : header.entrySet()) {
                requestBuild.addHeader(stringEntry.getKey(), stringEntry.getValue());
            }
        }
        // 构建请求
        Request request =
            requestBuild.url(url).post(requestBody).addHeader(HttpHeaders.USER_AGENT, USER_AGENT_UPLOAD).build();
        // 执行请求
        return parseResponse(client.newCall(request).execute(), isByte);
    }

    // ----------------------------------------------------------------------------------------
    /**
     * 请求结果
     *
     * @param response response
     * @throws IOException IOException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public HttpResponse parseResponse(Response response, boolean isByte) throws IOException {
        HttpResponse httpResponse = new HttpResponse();
        if (response != null) {
            httpResponse.getStatus().setCode(response.code());
            httpResponse.getStatus().setMessage(response.message());
            httpResponse.getStatus().setHeaders(response.headers());
            ResponseBody responseBody = response.body();
            if (responseBody != null) {
                if (isByte) {
                    httpResponse.getResult().setBodyByte(responseBody.bytes());
                } else {
                    httpResponse.getResult().setBody(new String(responseBody.bytes(), StandardCharsets.UTF_8));
                }
            }
            if (response.body() != null) {
                response.body().close();
            }
            response.close();
        }
        return httpResponse;
    }

    /**
     * 初始化一个OkHttpClient对象
     *
     * @return okhttp3.OkHttpClient
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public OkHttpClient getOkHttpClient()
        throws NoSuchAlgorithmException, KeyManagementException, UnknownHostException {
        TrustAllManager trustAllManager = new TrustAllManager();
        if (httpProxy == null) {
            if (okHttpClient == null) {
                synchronized (ChinkOkHttpV2Utils.class) {
                    if (okHttpClient == null) {
                        okHttpClient = new OkHttpClient().newBuilder()
                            .connectionPool(
                                new ConnectionPool(MAX_IDLE_CONNECTIONS, KEEP_ALIVE_DURATION, TimeUnit.SECONDS))
                            .connectTimeout(connTimeout, TimeUnit.MILLISECONDS)
                            .callTimeout(callTimeout, TimeUnit.MILLISECONDS)
                            .readTimeout(readTimeout, TimeUnit.MILLISECONDS)
                            .writeTimeout(writeTimeout, TimeUnit.MILLISECONDS)
                            .sslSocketFactory(createTrustAllSslFactory(trustAllManager), trustAllManager)
                            .hostnameVerifier(createTrustAllHostnameVerifier()).retryOnConnectionFailure(true).build();
                    }
                }
            }
        } else {
            InetAddress inetAddress = InetAddress.getByName(httpProxy.getHostName());
            if (okHttpClient == null) {
                synchronized (ChinkOkHttpV2Utils.class) {
                    if (okHttpClient == null) {
                        okHttpClient = new OkHttpClient().newBuilder()
                            .proxy(new Proxy(Proxy.Type.HTTP, new InetSocketAddress(inetAddress, httpProxy.getPort())))
                            .connectionPool(
                                new ConnectionPool(MAX_IDLE_CONNECTIONS, KEEP_ALIVE_DURATION, TimeUnit.SECONDS))
                            .connectTimeout(connTimeout, TimeUnit.MILLISECONDS)
                            .callTimeout(callTimeout, TimeUnit.MILLISECONDS)
                            .readTimeout(readTimeout, TimeUnit.MILLISECONDS)
                            .writeTimeout(writeTimeout, TimeUnit.MILLISECONDS)
                            .sslSocketFactory(createTrustAllSslFactory(trustAllManager), trustAllManager)
                            .hostnameVerifier(createTrustAllHostnameVerifier()).retryOnConnectionFailure(true).build();
                    }
                }
            }
        }
        return okHttpClient;
    }

    /**
     * 初始化一个OkHttpClient对象
     *
     * @return okhttp3.OkHttpClient
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public OkHttpClient getNewOkHttpClient()
        throws NoSuchAlgorithmException, KeyManagementException, UnknownHostException {
        TrustAllManager trustAllManager = new TrustAllManager();
        OkHttpClient newOkHttpClient;
        if (httpProxy == null) {
            newOkHttpClient = new OkHttpClient().newBuilder()
                .connectionPool(new ConnectionPool(MAX_IDLE_CONNECTIONS, KEEP_ALIVE_DURATION, TimeUnit.SECONDS))
                .connectTimeout(connTimeout, TimeUnit.MILLISECONDS).callTimeout(callTimeout, TimeUnit.MILLISECONDS)
                .readTimeout(readTimeout, TimeUnit.MILLISECONDS).writeTimeout(writeTimeout, TimeUnit.MILLISECONDS)
                .sslSocketFactory(createTrustAllSslFactory(trustAllManager), trustAllManager)
                .hostnameVerifier(createTrustAllHostnameVerifier()).retryOnConnectionFailure(true).build();
        } else {
            InetAddress inetAddress = InetAddress.getByName(httpProxy.getHostName());
            newOkHttpClient = new OkHttpClient().newBuilder()
                .proxy(new Proxy(Proxy.Type.HTTP, new InetSocketAddress(inetAddress, httpProxy.getPort())))
                .connectionPool(new ConnectionPool(MAX_IDLE_CONNECTIONS, KEEP_ALIVE_DURATION, TimeUnit.SECONDS))
                .connectTimeout(connTimeout, TimeUnit.MILLISECONDS).callTimeout(callTimeout, TimeUnit.MILLISECONDS)
                .readTimeout(readTimeout, TimeUnit.MILLISECONDS).writeTimeout(writeTimeout, TimeUnit.MILLISECONDS)
                .sslSocketFactory(createTrustAllSslFactory(trustAllManager), trustAllManager)
                .hostnameVerifier(createTrustAllHostnameVerifier()).retryOnConnectionFailure(true).build();
        }
        return newOkHttpClient;
    }

    private SSLSocketFactory createTrustAllSslFactory(TrustAllManager trustAllManager)
        throws NoSuchAlgorithmException, KeyManagementException {
        SSLSocketFactory ssfFactory;
        SSLContext sc = SSLContext.getInstance("TLS");
        sc.init(null, new TrustManager[] {trustAllManager}, new SecureRandom());
        ssfFactory = sc.getSocketFactory();
        return ssfFactory;
    }

    private HostnameVerifier createTrustAllHostnameVerifier() {
        return (hostname, session) -> true;
    }

    /**
     * 证书专用
     *
     * @param credentialPath credentialPath
     * @param password password
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @throws CertificateException CertificateException
     * @throws UnrecoverableKeyException UnrecoverableKeyException
     * @throws KeyStoreException KeyStoreException
     * @throws KeyManagementException KeyManagementException
     * @return javax.net.ssl.SSLSocketFactory
     * @author liugang
     * @since 2020/10/27 16:08 2019/4/17 9:39
     */
    private SSLSocketFactory getSocketFactory(String credentialPath, String password) throws UnrecoverableKeyException,
        NoSuchAlgorithmException, KeyStoreException, KeyManagementException, IOException, CertificateException {
        // 指定读取证书格式为PKCS12
        KeyStore keyStore = KeyStore.getInstance("PKCS12");
        // 读取本机存放的PKCS12证书文件
        FileInputStream instream = new FileInputStream(credentialPath);
        // 指定PKCS12的密码(商户ID)
        keyStore.load(instream, password.toCharArray());
        SSLContext sslcontext = SSLContexts.custom().loadKeyMaterial(keyStore, password.toCharArray()).build();
        // 指定TLS版本
        // SSLConnectionSocketFactory sslsf = new SSLConnectionSocketFactory(
        // sslcontext, new String[] { "TLSv1" }, null,
        // SSLConnectionSocketFactory.BROWSER_COMPATIBLE_HOSTNAME_VERIFIER);
        return sslcontext.getSocketFactory();
    }

    /**
     * 证书专用
     *
     * @param connTimeout connTimeout
     * @param credentialPath credentialPath
     * @param password password
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @throws CertificateException CertificateException
     * @throws UnrecoverableKeyException UnrecoverableKeyException
     * @throws KeyStoreException KeyStoreException
     * @throws KeyManagementException KeyManagementException
     * @return okhttp3.OkHttpClient
     * @author liugang
     * @since 2020/10/27 16:08 2019/4/27 14:02
     */
    private OkHttpClient initOkHttpClientWithSsl(int connTimeout, String credentialPath, String password,
        HttpProxy httpProxy) throws CertificateException, UnrecoverableKeyException, NoSuchAlgorithmException,
        KeyStoreException, KeyManagementException, IOException {
        if (httpProxy == null) {
            if (okHttpClientSsl == null) {
                synchronized (ChinkOkHttpV2Utils.class) {
                    if (okHttpClientSsl == null) {
                        okHttpClientSsl = new OkHttpClient().newBuilder()
                            .connectionPool(
                                new ConnectionPool(MAX_IDLE_CONNECTIONS, KEEP_ALIVE_DURATION, TimeUnit.SECONDS))
                            .connectTimeout(connTimeout, TimeUnit.MILLISECONDS)
                            .readTimeout(readTimeout, TimeUnit.MILLISECONDS)
                            .callTimeout(callTimeout, TimeUnit.MILLISECONDS)
                            .writeTimeout(writeTimeout, TimeUnit.MILLISECONDS)
                            .sslSocketFactory(Objects.requireNonNull(getSocketFactory(credentialPath, password)),
                                getX509TrustManager())
                            .retryOnConnectionFailure(true)
                            // 此处将hostnameVerifier
                            // 验证关闭掉,会使SSL的安全性降低,如果想要使用这个验证,请不要使用私签证书,注释掉下面这段代码,运行体验一下
                            .hostnameVerifier((hostname, session) -> true).connectTimeout(connTimeout, TimeUnit.SECONDS)
                            .writeTimeout(writeTimeout, TimeUnit.SECONDS).readTimeout(readTimeout, TimeUnit.SECONDS)
                            .build();
                    }
                }
            }
        } else {
            if (okHttpClientSsl == null) {
                synchronized (ChinkOkHttpV2Utils.class) {
                    if (okHttpClientSsl == null) {
                        InetAddress inetAddress = InetAddress.getByName(httpProxy.getHostName());
                        okHttpClientSsl = new OkHttpClient().newBuilder()
                            .proxy(new Proxy(Proxy.Type.HTTP, new InetSocketAddress(inetAddress, httpProxy.getPort())))
                            .connectionPool(
                                new ConnectionPool(MAX_IDLE_CONNECTIONS, KEEP_ALIVE_DURATION, TimeUnit.SECONDS))
                            .connectTimeout(connTimeout, TimeUnit.MILLISECONDS)
                            .callTimeout(callTimeout, TimeUnit.MILLISECONDS)
                            .readTimeout(readTimeout, TimeUnit.MILLISECONDS)
                            .writeTimeout(writeTimeout, TimeUnit.MILLISECONDS)
                            .sslSocketFactory(Objects.requireNonNull(getSocketFactory(credentialPath, password)),
                                getX509TrustManager())
                            .retryOnConnectionFailure(true)
                            // 此处将hostnameVerifier
                            // 验证关闭掉,会使SSL的安全性降低,如果想要使用这个验证,请不要使用私签证书,注释掉下面这段代码,运行体验一下
                            .hostnameVerifier((hostname, session) -> true)
                            .connectTimeout(connTimeout, TimeUnit.MILLISECONDS)
                            .writeTimeout(writeTimeout, TimeUnit.MILLISECONDS)
                            .readTimeout(readTimeout, TimeUnit.MILLISECONDS).build();
                    }
                }
            }
        }
        return okHttpClientSsl;
    }

    public static X509TrustManager getX509TrustManager() throws NoSuchAlgorithmException, KeyStoreException {
        X509TrustManager trustManager;
        TrustManagerFactory trustManagerFactory =
            TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init((KeyStore)null);
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        if (trustManagers.length != 1 || !(trustManagers[0] instanceof X509TrustManager)) {
            throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
        }
        trustManager = (X509TrustManager)trustManagers[0];
        return trustManager;
    }
}
