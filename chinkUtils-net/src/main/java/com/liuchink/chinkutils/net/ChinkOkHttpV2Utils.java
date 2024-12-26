package com.liuchink.chinkutils.net;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.UnknownHostException;
import java.nio.charset.StandardCharsets;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;

import org.apache.commons.lang3.StringUtils;
import org.apache.http.ssl.SSLContexts;

import com.liuchink.chinkutils.net.bean.HttpProxy;
import com.liuchink.chinkutils.net.bean.HttpResponse;
import com.liuchink.chinkutils.net.bean.TrustAllManager;

import lombok.extern.slf4j.Slf4j;
import okhttp3.ConnectionPool;
import okhttp3.FormBody;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;

/**
 * http请求工具类
 *
 * @author liugang
 * @since 2020/10/27 16:08 2020/10/27 16:08
 */
@Slf4j
public class ChinkOkHttpV2Utils {
    private int connTimeout = 10000;
    private int callTimeout = 120000;
    private int readTimeout = 60000;
    private int writeTimeout = 60000;
    private static OkHttpClient okHttpClient;
    private HttpProxy httpProxy;

    public ChinkOkHttpV2Utils() {}

    public ChinkOkHttpV2Utils(HttpProxy httpProxy) {
        if (httpProxy != null) {
            this.httpProxy = httpProxy;
        }
    }

    public ChinkOkHttpV2Utils(int connTimeout, HttpProxy httpProxy) {
        this.connTimeout = connTimeout;
        if (httpProxy != null) {
            this.httpProxy = httpProxy;
        }
    }

    public ChinkOkHttpV2Utils(int connTimeout, int callTimeout, HttpProxy httpProxy) {
        this.connTimeout = connTimeout;
        this.callTimeout = callTimeout;
        if (httpProxy != null) {
            this.httpProxy = httpProxy;
        }
    }

    public ChinkOkHttpV2Utils(int connTimeout, int callTimeout, int readTimeout, HttpProxy httpProxy) {
        this.connTimeout = connTimeout;
        this.callTimeout = callTimeout;
        this.readTimeout = readTimeout;
        if (httpProxy != null) {
            this.httpProxy = httpProxy;
        }
    }

    public ChinkOkHttpV2Utils(int connTimeout, int callTimeout, int readTimeout, int writeTimeout,
        HttpProxy httpProxy) {
        this.connTimeout = connTimeout;
        this.callTimeout = callTimeout;
        this.readTimeout = readTimeout;
        this.writeTimeout = writeTimeout;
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
    public HttpResponse doHttpGet(String url) throws NoSuchAlgorithmException, IOException, KeyManagementException {
        Response response = sendGetRequest(url, null, null);
        return parseResponse(response);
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
    public HttpResponse doHttpGet(String url, Map<String, String> params)
        throws NoSuchAlgorithmException, IOException, KeyManagementException {
        Response response = sendGetRequest(url, params, null);
        return parseResponse(response);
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
    public HttpResponse doHttpGet(String url, Map<String, String> params, Map<String, String> header)
        throws NoSuchAlgorithmException, IOException, KeyManagementException {
        Response response = sendGetRequest(url, params, header);
        return parseResponse(response);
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
    private Response sendGetRequest(String url, Map<String, String> params, Map<String, String> header)
        throws NoSuchAlgorithmException, KeyManagementException, IOException {
        StringBuilder urlStr = new StringBuilder();
        final OkHttpClient client = getOkHttpClient();
        if (params != null) {
            urlStr.append(url).append("?");
            for (Map.Entry<String, String> entry : params.entrySet()) {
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
    public HttpResponse doHttpPost(String url) throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPostRequest(url, null, null);
        return parseResponse(response);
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
    public HttpResponse doHttpPost(String url, Map<String, String> params)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPostRequest(url, params, null);
        return parseResponse(response);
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
    public HttpResponse doHttpPost(String url, Map<String, String> params, Map<String, String> header)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPostRequest(url, params, header);
        return parseResponse(response);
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
    public Response sendPostRequest(String url, Map<String, String> postBody, Map<String, String> header)
        throws NoSuchAlgorithmException, KeyManagementException, IOException {
        final OkHttpClient client = getOkHttpClient();
        FormBody.Builder builder = new FormBody.Builder();
        if (postBody != null) {
            for (Map.Entry<String, String> entry : postBody.entrySet()) {
                if (entry.getValue() != null) {
                    builder.add(entry.getKey(), entry.getValue());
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
    public HttpResponse doHttpPost(String url, String postBody)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPostRequest(url, postBody, null, ChinkHttpMediaType.APPLICATION_JSON);
        return parseResponse(response);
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
    public HttpResponse doHttpPost(String url, String postBody, Map<String, String> header)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPostRequest(url, postBody, header, ChinkHttpMediaType.APPLICATION_JSON);
        return parseResponse(response);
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
    public HttpResponse doHttpPost(String url, String postBody, Map<String, String> header, MediaType mediaType)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPostRequest(url, postBody, header, mediaType);
        return parseResponse(response);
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
        Request request = requestBuild.url(url).post(RequestBody.create(mediaType, postBody)).build();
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
    public HttpResponse doHttpDelete(String url) throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendDeleteRequest(url, null, null);
        return parseResponse(response);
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
    public HttpResponse doHttpDelete(String url, Map<String, String> params)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendDeleteRequest(url, params, null);
        return parseResponse(response);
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
    public HttpResponse doHttpDelete(String url, Map<String, String> params, Map<String, String> header)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendDeleteRequest(url, params, header);
        return parseResponse(response);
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
    public Response sendDeleteRequest(String url, Map<String, String> postBody, Map<String, String> header)
        throws NoSuchAlgorithmException, KeyManagementException, IOException {
        final OkHttpClient client = getOkHttpClient();
        FormBody.Builder builder = new FormBody.Builder();
        if (postBody != null) {
            for (Map.Entry<String, String> entry : postBody.entrySet()) {
                if (entry.getValue() != null) {
                    builder.add(entry.getKey(), entry.getValue());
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
    public HttpResponse doHttpDelete(String url, String postBody)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendDeleteRequest(url, postBody, null, ChinkHttpMediaType.APPLICATION_JSON);
        return parseResponse(response);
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
    public HttpResponse doHttpDelete(String url, String postBody, Map<String, String> header)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendDeleteRequest(url, postBody, header, ChinkHttpMediaType.APPLICATION_JSON);
        return parseResponse(response);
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
    public HttpResponse doHttpDelete(String url, String postBody, Map<String, String> header, MediaType mediaType)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendDeleteRequest(url, postBody, header, mediaType);
        return parseResponse(response);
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
        Request request = requestBuild.url(url).delete(RequestBody.create(mediaType, postBody)).build();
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
    public HttpResponse doHttpPut(String url) throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPutRequest(url, null, null);
        return parseResponse(response);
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
    public HttpResponse doHttpPut(String url, Map<String, String> params)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPutRequest(url, params, null);
        return parseResponse(response);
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
    public HttpResponse doHttpPut(String url, Map<String, String> params, Map<String, String> header)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPutRequest(url, params, header);
        return parseResponse(response);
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
    public Response sendPutRequest(String url, Map<String, String> postBody, Map<String, String> header)
        throws NoSuchAlgorithmException, KeyManagementException, IOException {
        final OkHttpClient client = getOkHttpClient();
        FormBody.Builder builder = new FormBody.Builder();
        if (postBody != null) {
            for (Map.Entry<String, String> entry : postBody.entrySet()) {
                if (entry.getValue() != null) {
                    builder.add(entry.getKey(), entry.getValue());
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
    public HttpResponse doHttpPut(String url, String postBody)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPutRequest(url, postBody, null, ChinkHttpMediaType.APPLICATION_JSON);
        return parseResponse(response);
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
    public HttpResponse doHttpPut(String url, String postBody, Map<String, String> header)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPutRequest(url, postBody, header, ChinkHttpMediaType.APPLICATION_JSON);
        return parseResponse(response);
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
    public HttpResponse doHttpPut(String url, String postBody, Map<String, String> header, MediaType mediaType)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPutRequest(url, postBody, header, mediaType);
        return parseResponse(response);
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
        Request request = requestBuild.url(url).put(RequestBody.create(mediaType, postBody)).build();
        return client.newCall(request).execute();
    }

    /**
     * 以POST方式请求URL地址
     *
     * @param url url
     * @param postBody postBody
     * @param header header
     * @param mediaType mediaType
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public HttpResponse doHttpPostReturnBodyByte(String url, String postBody, MediaType mediaType,
        Map<String, String> header) throws IOException, NoSuchAlgorithmException, KeyManagementException {
        Response response = sendPostRequest(url, postBody, header, mediaType);
        return responseResultByByte(response);
    }

    /**
     * 以POST方式请求URL地址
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
    public HttpResponse doHttpPostReturnBodyByte(String url, String postBody)
        throws IOException, NoSuchAlgorithmException, KeyManagementException {
        Response response = sendPostRequest(url, postBody, null, ChinkHttpMediaType.APPLICATION_JSON);
        return responseResultByByte(response);
    }

    /**
     * 请求结果
     *
     * @param response response
     * @throws IOException IOException
     * @return byte[]
     * @author liugang
     * @since 2020/10/27 16:08 2019/7/10 9:44
     */
    private static HttpResponse responseResultByByte(Response response) throws IOException {
        HttpResponse httpResponse = new HttpResponse();
        if (response != null) {
            httpResponse.getStatus().setCode(response.code());
            httpResponse.getStatus().setMessage(response.message());
            httpResponse.getStatus().setHeaders(response.headers());
            ResponseBody responseBody = response.body();
            if (responseBody != null) {
                httpResponse.getResult().setBodyByte(responseBody.bytes());
            }
            if (response.body() != null) {
                response.body().close();
            }
            response.close();
        }
        return httpResponse;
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
    public HttpResponse parseResponse(Response response) throws IOException {
        HttpResponse httpResponse = new HttpResponse();
        if (response != null) {
            httpResponse.getStatus().setCode(response.code());
            httpResponse.getStatus().setMessage(response.message());
            httpResponse.getStatus().setHeaders(response.headers());
            ResponseBody responseBody = response.body();
            if (responseBody != null) {
                httpResponse.getResult().setBodyByte(responseBody.bytes());
                httpResponse.getResult()
                    .setBody(new String(httpResponse.getResult().getBodyByte(), StandardCharsets.UTF_8));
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
        if (httpProxy == null) {
            if (okHttpClient == null) {
                synchronized (ChinkOkHttpV2Utils.class) {
                    if (okHttpClient == null) {
                        TrustAllManager trustAllManager = new TrustAllManager();
                        okHttpClient = new OkHttpClient().newBuilder()
                            .connectionPool(new ConnectionPool(20, 5L, TimeUnit.MINUTES))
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
                        TrustAllManager trustAllManager = new TrustAllManager();
                        okHttpClient = new OkHttpClient().newBuilder()
                            .proxy(new Proxy(Proxy.Type.HTTP, new InetSocketAddress(inetAddress, httpProxy.getPort())))
                            .connectionPool(new ConnectionPool(20, 5L, TimeUnit.MINUTES))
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
        FileInputStream instream = new FileInputStream(new File(credentialPath));
        // 指定PKCS12的密码(商户ID)
        keyStore.load(instream, password.toCharArray());
        SSLContext sslcontext = SSLContexts.custom().loadKeyMaterial(keyStore, password.toCharArray()).build();
        // 指定TLS版本
        // SSLConnectionSocketFactory sslsf = new SSLConnectionSocketFactory(
        // sslcontext, new String[] { "TLSv1" }, null,
        // SSLConnectionSocketFactory.BROWSER_COMPATIBLE_HOSTNAME_VERIFIER);
        return sslcontext.getSocketFactory();
    }
}
