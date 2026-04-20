package com.liuchink.chinkutils.net;

import com.liuchink.chinkutils.net.bean.HttpProxy;
import com.liuchink.chinkutils.net.bean.HttpResponse;
import com.liuchink.chinkutils.net.bean.TrustAllManager;
import com.liuchink.chinkutils.string.ChinkStringUtils;
import lombok.extern.slf4j.Slf4j;
import okhttp3.*;
import org.apache.commons.lang3.StringUtils;
import org.apache.http.ssl.SSLContexts;

import javax.net.ssl.*;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.UnknownHostException;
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
@Deprecated
@Slf4j
public class ChinkOkHttpUtils {
    private static final int CONN_TIMEOUT = 10000;
    private static final int CALL_TIMEOUT = 10000;
    private static final int READ_TIMEOUT = 60000;
    private static final int WRITE_TIMEOUT = 60000;

    private ChinkOkHttpUtils() {

    }

    /**
     *
     * doHttpGet
     *
     * @param url url
     * @param header header
     * @param params params
     * @param timeOut timeOut
     *
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2022/11/21 16:50
     */
    public static HttpResponse doHttpGet(String url, Map<String, String> params, int timeOut,
        Map<String, String> header) throws NoSuchAlgorithmException, IOException, KeyManagementException {
        Response response = sendGetRequest(url, params, timeOut, header);
        return responseResult(response);
    }

    /**
     *
     * doHttpGet
     *
     * @param url url
     * @param params params
     * @param timeOut timeOut
     *
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2022/11/21 16:50
     */
    public static HttpResponse doHttpGet(String url, Map<String, String> params, int timeOut)
        throws NoSuchAlgorithmException, IOException, KeyManagementException {
        Response response = sendGetRequest(url, params, timeOut, null);
        return responseResult(response);
    }

    /**
     *
     * doHttpGet
     *
     * @param url url
     * @param params params
     *
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2022/11/21 16:50
     */
    public static HttpResponse doHttpGet(String url, Map<String, String> params)
        throws NoSuchAlgorithmException, IOException, KeyManagementException {
        Response response = sendGetRequest(url, params, CONN_TIMEOUT, null);
        return responseResult(response);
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
    public static HttpResponse doHttpGet(String url)
        throws NoSuchAlgorithmException, IOException, KeyManagementException {
        Response response = sendGetRequest(url, null, CONN_TIMEOUT, null);
        return responseResult(response);
    }

    /**
     *
     * doHttpGet
     *
     * @param url url
     * @param header header
     * @param timeOut timeOut
     *
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2022/11/21 16:50
     */
    public static HttpResponse doHttpGet(String url, int timeOut, Map<String, String> header)
        throws NoSuchAlgorithmException, IOException, KeyManagementException {
        Response response = sendGetRequest(url, null, timeOut, header);
        return responseResult(response);
    }

    /**
     *
     * doHttpGet
     *
     * @param url url
     * @param header header
     * @param params params
     *
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2022/11/21 16:50
     */
    public static HttpResponse doHttpGet(String url, Map<String, String> params, Map<String, String> header)
        throws NoSuchAlgorithmException, IOException, KeyManagementException {
        Response response = sendGetRequest(url, params, CONN_TIMEOUT, header);
        return responseResult(response);
    }

    /**
     * 发送请求
     *
     * @param header header
     * @param params params
     * @param timeOut timeOut
     * @param url url
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return okhttp3.Response
     * @author liugang
     * @since 2020/10/27 16:08
     */
    private static Response sendGetRequest(String url, Map<String, String> params, int timeOut,
        Map<String, String> header) throws NoSuchAlgorithmException, KeyManagementException, IOException {
        OkHttpClient client = initOkHttpClient(timeOut);
        StringBuilder urlStr = new StringBuilder();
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

    /**
     *
     * doHttpGet
     *
     * @param url url
     * @param header header
     * @param params params
     * @param timeOut timeOut
     *
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2022/11/21 16:50
     */
    public static HttpResponse doHttpGetProxy(String url, Map<String, String> params, int timeOut,
        Map<String, String> header, HttpProxy httpProxy)
        throws NoSuchAlgorithmException, IOException, KeyManagementException {
        Response response = sendGetRequestProxy(url, params, timeOut, header, httpProxy);
        return responseResult(response);
    }

    /**
     *
     * doHttpGet
     *
     * @param url url
     * @param params params
     * @param timeOut timeOut
     *
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2022/11/21 16:50
     */
    public static HttpResponse doHttpGetProxy(String url, Map<String, String> params, int timeOut, HttpProxy httpProxy)
        throws NoSuchAlgorithmException, IOException, KeyManagementException {
        Response response = sendGetRequestProxy(url, params, timeOut, null, httpProxy);
        return responseResult(response);
    }

    /**
     *
     * doHttpGet
     *
     * @param url url
     * @param params params
     *
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2022/11/21 16:50
     */
    public static HttpResponse doHttpGetProxy(String url, Map<String, String> params, HttpProxy httpProxy)
        throws NoSuchAlgorithmException, IOException, KeyManagementException {
        Response response = sendGetRequestProxy(url, params, CONN_TIMEOUT, null, httpProxy);
        return responseResult(response);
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
    public static HttpResponse doHttpGetProxy(String url, HttpProxy httpProxy)
        throws NoSuchAlgorithmException, IOException, KeyManagementException {
        Response response = sendGetRequestProxy(url, null, CONN_TIMEOUT, null, httpProxy);
        return responseResult(response);
    }

    /**
     *
     * doHttpGet
     *
     * @param url url
     * @param header header
     * @param timeOut timeOut
     *
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2022/11/21 16:50
     */
    public static HttpResponse doHttpGetProxy(String url, int timeOut, Map<String, String> header, HttpProxy httpProxy)
        throws NoSuchAlgorithmException, IOException, KeyManagementException {
        Response response = sendGetRequestProxy(url, null, timeOut, header, httpProxy);
        return responseResult(response);
    }

    /**
     *
     * doHttpGet
     *
     * @param url url
     * @param header header
     * @param params params
     *
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2022/11/21 16:50
     */
    public static HttpResponse doHttpGetProxy(String url, Map<String, String> params, Map<String, String> header,
        HttpProxy httpProxy) throws NoSuchAlgorithmException, IOException, KeyManagementException {
        Response response = sendGetRequestProxy(url, params, CONN_TIMEOUT, header, httpProxy);
        return responseResult(response);
    }

    /**
     * 发送请求
     *
     * @param header header
     * @param params params
     * @param timeOut timeOut
     * @param url url
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return okhttp3.Response
     * @author liugang
     * @since 2020/10/27 16:08
     */
    private static Response sendGetRequestProxy(String url, Map<String, String> params, int timeOut,
        Map<String, String> header, HttpProxy httpProxy)
        throws NoSuchAlgorithmException, KeyManagementException, IOException {
        OkHttpClient client = initOkHttpClientWithHttpProxy(timeOut, httpProxy);
        StringBuilder urlStr = new StringBuilder();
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

    /**
     * POST
     *
     * @param url url
     * @param postBody postBody
     * @param header header
     * @param timeOut timeOut
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpPost(String url, Map<String, String> postBody, int timeOut,
        Map<String, String> header) throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPostRequest(url, postBody, timeOut, header);
        return responseResult(response);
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
    public static HttpResponse doHttpPost(String url, Map<String, String> postBody)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPostRequest(url, postBody, CONN_TIMEOUT, null);
        return responseResult(response);
    }

    /**
     * POST
     *
     * @param url url
     * @param postBody postBody
     * @param timeOut timeOut
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpPost(String url, Map<String, String> postBody, int timeOut)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPostRequest(url, postBody, timeOut, null);
        return responseResult(response);
    }

    /**
     * POST
     *
     * @param url url
     * @param header header
     * @param timeOut timeOut
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpPost(String url, int timeOut, Map<String, String> header)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPostRequest(url, null, timeOut, header);
        return responseResult(response);
    }

    /**
     * POST
     *
     * @param url url
     * @param postBody postBody
     * @param header header
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpPost(String url, Map<String, String> postBody, Map<String, String> header)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPostRequest(url, postBody, CONN_TIMEOUT, header);
        return responseResult(response);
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
    public static HttpResponse doHttpPost(String url)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPostRequest(url, null, CONN_TIMEOUT, null);
        return responseResult(response);
    }

    /**
     * 发送请求
     *
     * @param url url
     * @param postBody postBody
     * @param timeOut timeOut
     * @param header header
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return okhttp3.Response
     * @author liugang
     * @since 2020/10/27 16:08
     */
    private static Response sendPostRequest(String url, Map<String, String> postBody, int timeOut,
        Map<String, String> header) throws NoSuchAlgorithmException, KeyManagementException, IOException {
        OkHttpClient client = initOkHttpClient(timeOut);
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
     * @param postBody postBody
     * @param header header
     * @param timeOut timeOut
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpPostProxy(String url, Map<String, String> postBody, int timeOut,
        Map<String, String> header, HttpProxy httpProxy)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPostRequestProxy(url, postBody, timeOut, header, httpProxy);
        return responseResult(response);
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
    public static HttpResponse doHttpPostProxy(String url, Map<String, String> postBody, HttpProxy httpProxy)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPostRequestProxy(url, postBody, CONN_TIMEOUT, null, httpProxy);
        return responseResult(response);
    }

    /**
     * POST
     *
     * @param url url
     * @param postBody postBody
     * @param timeOut timeOut
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpPostProxy(String url, Map<String, String> postBody, int timeOut,
        HttpProxy httpProxy) throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPostRequestProxy(url, postBody, timeOut, null, httpProxy);
        return responseResult(response);
    }

    /**
     * POST
     *
     * @param url url
     * @param header header
     * @param timeOut timeOut
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpPostProxy(String url, int timeOut, Map<String, String> header, HttpProxy httpProxy)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPostRequestProxy(url, null, timeOut, header, httpProxy);
        return responseResult(response);
    }

    /**
     * POST
     *
     * @param url url
     * @param postBody postBody
     * @param header header
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpPostProxy(String url, Map<String, String> postBody, Map<String, String> header,
        HttpProxy httpProxy) throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPostRequestProxy(url, postBody, CONN_TIMEOUT, header, httpProxy);
        return responseResult(response);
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
    public static HttpResponse doHttpPostProxy(String url, HttpProxy httpProxy)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPostRequestProxy(url, null, CONN_TIMEOUT, null, httpProxy);
        return responseResult(response);
    }

    /**
     * 发送请求
     *
     * @param url url
     * @param postBody postBody
     * @param timeOut timeOut
     * @param header header
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return okhttp3.Response
     * @author liugang
     * @since 2020/10/27 16:08
     */
    private static Response sendPostRequestProxy(String url, Map<String, String> postBody, int timeOut,
        Map<String, String> header, HttpProxy httpProxy)
        throws NoSuchAlgorithmException, KeyManagementException, IOException {
        OkHttpClient client = initOkHttpClientWithHttpProxy(timeOut, httpProxy);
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
     * @param postBody postBody
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpPost(String url, String postBody, MediaType mediaType)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPostRequest(url, postBody, CONN_TIMEOUT, mediaType, null);
        return responseResult(response);
    }

    /**
     * POST
     *
     * @param url url
     * @param postBody postBody
     * @param timeOut timeOut
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpPost(String url, String postBody, int timeOut, MediaType mediaType)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPostRequest(url, postBody, timeOut, mediaType, null);
        return responseResult(response);
    }

    /**
     * POST
     *
     * @param url url
     * @param postBody postBody
     * @param header header
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpPost(String url, String postBody, MediaType mediaType, Map<String, String> header)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPostRequest(url, postBody, CONN_TIMEOUT, mediaType, header);
        return responseResult(response);
    }

    /**
     * POST
     *
     * @param url url
     * @param postBody postBody
     * @param header header
     * @param timeOut timeOut
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpPost(String url, String postBody, int timeOut, MediaType mediaType,
        Map<String, String> header) throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPostRequest(url, postBody, timeOut, mediaType, header);
        return responseResult(response);
    }

    /**
     * POST
     *
     * @param url url
     * @param postBody postBody
     * @param header header
     * @param timeOut timeOut
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpPost(String url, String postBody, int timeOut, Map<String, String> header)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPostRequest(url, postBody, timeOut, ChinkHttpMediaType.APPLICATION_JSON, header);
        return responseResult(response);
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
    public static HttpResponse doHttpPost(String url, String postBody)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPostRequest(url, postBody, CONN_TIMEOUT, ChinkHttpMediaType.APPLICATION_JSON, null);
        return responseResult(response);
    }

    /**
     * POST
     *
     * @param url url
     * @param postBody postBody
     * @param timeOut timeOut
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpPost(String url, String postBody, int timeOut)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPostRequest(url, postBody, timeOut, ChinkHttpMediaType.APPLICATION_JSON, null);
        return responseResult(response);
    }

    /**
     * POST
     *
     * @param url url
     * @param postBody postBody
     * @param header header
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpPost(String url, String postBody, Map<String, String> header)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPostRequest(url, postBody, CONN_TIMEOUT, ChinkHttpMediaType.APPLICATION_JSON, header);
        return responseResult(response);
    }

    /**
     * 以POST方式请求URL地址
     *
     * @param url url
     * @param timeOut timeOut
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
    public static HttpResponse doHttpPostReturnBodyByte(String url, String postBody, int timeOut, MediaType mediaType,
        Map<String, String> header) throws IOException, NoSuchAlgorithmException, KeyManagementException {
        Response response = sendPostRequest(url, postBody, timeOut, mediaType, header);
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
    public static HttpResponse doHttpPostReturnBodyByte(String url, String postBody)
        throws IOException, NoSuchAlgorithmException, KeyManagementException {
        Response response = sendPostRequest(url, postBody, CONN_TIMEOUT, ChinkHttpMediaType.APPLICATION_JSON, null);
        return responseResultByByte(response);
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
    public static HttpResponse doHttpPostWithSsl(String url, String postBody, String credentialPath, String password)
        throws IOException, UnrecoverableKeyException, CertificateException, NoSuchAlgorithmException,
        KeyStoreException, KeyManagementException {
        Response response = sendPostRequestWithSsl(url, postBody, CONN_TIMEOUT, ChinkHttpMediaType.APPLICATION_JSON,
            null, credentialPath, password);
        return responseResult(response);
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
    private static Response sendPostRequest(String url, String postBody, int timeOut, MediaType mediaType,
        Map<String, String> header) throws NoSuchAlgorithmException, KeyManagementException, IOException {
        OkHttpClient client = initOkHttpClient(timeOut);
        Request.Builder requestBuild = new Request.Builder();
        if (header != null) {
            for (Map.Entry<String, String> stringEntry : header.entrySet()) {
                requestBuild.addHeader(stringEntry.getKey(), stringEntry.getValue());
            }
        }
        postBody = ChinkStringUtils.blankToDefault(postBody, "");
        Request request = requestBuild.url(url).post(RequestBody.create(mediaType, postBody)).build();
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
    private static Response sendPostRequestWithSsl(String url, String postBody, int timeOut, MediaType mediaType,
        Map<String, String> header, String credentialPath, String password) throws NoSuchAlgorithmException,
        KeyManagementException, IOException, UnrecoverableKeyException, CertificateException, KeyStoreException {
        OkHttpClient client = initOkHttpClientWithSsl(timeOut, credentialPath, password, null);
        Request.Builder requestBuild = new Request.Builder();
        if (header != null) {
            for (Map.Entry<String, String> stringEntry : header.entrySet()) {
                requestBuild.addHeader(stringEntry.getKey(), stringEntry.getValue());
            }
        }
        postBody = ChinkStringUtils.blankToDefault(postBody, "");
        Request request = requestBuild.url(url).post(RequestBody.create(mediaType, postBody)).build();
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
    public static HttpResponse doHttpPostProxy(String url, String postBody, MediaType mediaType, HttpProxy httpProxy)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPostRequestProxy(url, postBody, CONN_TIMEOUT, mediaType, null, httpProxy);
        return responseResult(response);
    }

    /**
     * POST
     *
     * @param url url
     * @param postBody postBody
     * @param timeOut timeOut
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpPostProxy(String url, String postBody, int timeOut, MediaType mediaType,
        HttpProxy httpProxy) throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPostRequestProxy(url, postBody, timeOut, mediaType, null, httpProxy);
        return responseResult(response);
    }

    /**
     * POST
     *
     * @param url url
     * @param postBody postBody
     * @param header header
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpPostProxy(String url, String postBody, MediaType mediaType,
        Map<String, String> header, HttpProxy httpProxy)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPostRequestProxy(url, postBody, CONN_TIMEOUT, mediaType, header, httpProxy);
        return responseResult(response);
    }

    /**
     * POST
     *
     * @param url url
     * @param postBody postBody
     * @param header header
     * @param timeOut timeOut
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpPostProxy(String url, String postBody, int timeOut, MediaType mediaType,
        Map<String, String> header, HttpProxy httpProxy)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPostRequestProxy(url, postBody, timeOut, mediaType, header, httpProxy);
        return responseResult(response);
    }

    /**
     * POST
     *
     * @param url url
     * @param postBody postBody
     * @param header header
     * @param timeOut timeOut
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpPostProxy(String url, String postBody, int timeOut, Map<String, String> header,
        HttpProxy httpProxy) throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response =
            sendPostRequestProxy(url, postBody, timeOut, ChinkHttpMediaType.APPLICATION_JSON, header, httpProxy);
        return responseResult(response);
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
    public static HttpResponse doHttpPostProxy(String url, String postBody, HttpProxy httpProxy)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response =
            sendPostRequestProxy(url, postBody, CONN_TIMEOUT, ChinkHttpMediaType.APPLICATION_JSON, null, httpProxy);
        return responseResult(response);
    }

    /**
     * POST
     *
     * @param url url
     * @param postBody postBody
     * @param timeOut timeOut
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpPostProxy(String url, String postBody, int timeOut, HttpProxy httpProxy)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response =
            sendPostRequestProxy(url, postBody, timeOut, ChinkHttpMediaType.APPLICATION_JSON, null, httpProxy);
        return responseResult(response);
    }

    /**
     * POST
     *
     * @param url url
     * @param postBody postBody
     * @param header header
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpPostProxy(String url, String postBody, Map<String, String> header,
        HttpProxy httpProxy) throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response =
            sendPostRequestProxy(url, postBody, CONN_TIMEOUT, ChinkHttpMediaType.APPLICATION_JSON, header, httpProxy);
        return responseResult(response);
    }

    /**
     * 以POST方式请求URL地址
     *
     * @param url url
     * @param timeOut timeOut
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
    public static HttpResponse doHttpPostReturnBodyByteProxy(String url, String postBody, int timeOut,
        MediaType mediaType, Map<String, String> header, HttpProxy httpProxy)
        throws IOException, NoSuchAlgorithmException, KeyManagementException {
        Response response = sendPostRequestProxy(url, postBody, timeOut, mediaType, header, httpProxy);
        return responseResultByByte(response);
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
    public static HttpResponse doHttpPostWithSslProxy(String url, String postBody, String credentialPath,
        String password, HttpProxy httpProxy) throws IOException, UnrecoverableKeyException, CertificateException,
        NoSuchAlgorithmException, KeyStoreException, KeyManagementException {
        Response response = sendPostRequestWithSslProxy(url, postBody, CONN_TIMEOUT,
            ChinkHttpMediaType.APPLICATION_JSON, null, credentialPath, password, httpProxy);
        return responseResult(response);
    }

    /**
     * 发送请求
     *
     * @param url url
     * @param header header
     * @param mediaType mediaType
     * @param postBody postBody
     * @param timeOut timeOut
     * @return okhttp3.Response
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @author liugang
     * @since 2020/10/27 16:08
     */
    private static Response sendPostRequestProxy(String url, String postBody, int timeOut, MediaType mediaType,
        Map<String, String> header, HttpProxy httpProxy)
        throws NoSuchAlgorithmException, KeyManagementException, IOException {
        OkHttpClient client = initOkHttpClientWithHttpProxy(timeOut, httpProxy);
        Request.Builder requestBuild = new Request.Builder();
        if (header != null) {
            for (Map.Entry<String, String> stringEntry : header.entrySet()) {
                requestBuild.addHeader(stringEntry.getKey(), stringEntry.getValue());
            }
        }
        postBody = ChinkStringUtils.blankToDefault(postBody, "");
        Request request = requestBuild.url(url).post(RequestBody.create(mediaType, postBody)).build();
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
    private static Response sendPostRequestWithSslProxy(String url, String postBody, int timeOut, MediaType mediaType,
        Map<String, String> header, String credentialPath, String password, HttpProxy httpProxy)
        throws NoSuchAlgorithmException, KeyManagementException, IOException, UnrecoverableKeyException,
        CertificateException, KeyStoreException {
        OkHttpClient client = initOkHttpClientWithSsl(timeOut, credentialPath, password, httpProxy);
        Request.Builder requestBuild = new Request.Builder();
        if (header != null) {
            for (Map.Entry<String, String> stringEntry : header.entrySet()) {
                requestBuild.addHeader(stringEntry.getKey(), stringEntry.getValue());
            }
        }
        postBody = ChinkStringUtils.blankToDefault(postBody, "");
        Request request = requestBuild.url(url).post(RequestBody.create(mediaType, postBody)).build();
        return client.newCall(request).execute();
    }

    /**
     * POST
     *
     * @param url url
     * @param postBody postBody
     * @param header header
     * @param timeOut timeOut
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpDelete(String url, Map<String, String> postBody, int timeOut,
        Map<String, String> header) throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendDeleteRequest(url, postBody, timeOut, header);
        return responseResult(response);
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
    public static HttpResponse doHttpDelete(String url, Map<String, String> postBody)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendDeleteRequest(url, postBody, CONN_TIMEOUT, null);
        return responseResult(response);
    }

    /**
     * POST
     *
     * @param url url
     * @param postBody postBody
     * @param timeOut timeOut
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpDelete(String url, Map<String, String> postBody, int timeOut)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendDeleteRequest(url, postBody, timeOut, null);
        return responseResult(response);
    }

    /**
     * POST
     *
     * @param url url
     * @param header header
     * @param timeOut timeOut
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpDelete(String url, int timeOut, Map<String, String> header)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendDeleteRequest(url, null, timeOut, header);
        return responseResult(response);
    }

    /**
     * POST
     *
     * @param url url
     * @param postBody postBody
     * @param header header
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpDelete(String url, Map<String, String> postBody, Map<String, String> header)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendDeleteRequest(url, postBody, CONN_TIMEOUT, header);
        return responseResult(response);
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
    public static HttpResponse doHttpDelete(String url)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendDeleteRequest(url, null, CONN_TIMEOUT, null);
        return responseResult(response);
    }

    /**
     * 发送请求
     *
     * @param url url
     * @param postBody postBody
     * @param timeOut timeOut
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return okhttp3.Response
     * @author liugang
     * @since 2020/10/27 16:08
     */
    private static Response sendDeleteRequest(String url, Map<String, String> postBody, int timeOut,
        Map<String, String> header) throws NoSuchAlgorithmException, KeyManagementException, IOException {
        OkHttpClient client = initOkHttpClient(timeOut);
        FormBody.Builder builder = new FormBody.Builder();
        if (postBody != null) {
            for (Map.Entry<String, String> entry : postBody.entrySet()) {
                if (entry.getValue() != null) {
                    builder.add(entry.getKey(), entry.getValue());
                }
            }
        }
        Request.Builder requestBuild = new Request.Builder();
        if (header != null) {
            for (Map.Entry<String, String> stringEntry : header.entrySet()) {
                requestBuild.addHeader(stringEntry.getKey(), stringEntry.getValue());
            }
        }
        Request request = requestBuild.url(url).delete(builder.build()).build();
        return client.newCall(request).execute();
    }

    /**
     * POST
     *
     * @param url url
     * @param postBody postBody
     * @param header header
     * @param timeOut timeOut
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpDeleteProxy(String url, Map<String, String> postBody, int timeOut,
        Map<String, String> header, HttpProxy httpProxy)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendDeleteRequestProxy(url, postBody, timeOut, header, httpProxy);
        return responseResult(response);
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
    public static HttpResponse doHttpDeleteProxy(String url, Map<String, String> postBody, HttpProxy httpProxy)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendDeleteRequestProxy(url, postBody, CONN_TIMEOUT, null, httpProxy);
        return responseResult(response);
    }

    /**
     * POST
     *
     * @param url url
     * @param postBody postBody
     * @param timeOut timeOut
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpDeleteProxy(String url, Map<String, String> postBody, int timeOut,
        HttpProxy httpProxy) throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendDeleteRequestProxy(url, postBody, timeOut, null, httpProxy);
        return responseResult(response);
    }

    /**
     * POST
     *
     * @param url url
     * @param header header
     * @param timeOut timeOut
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpDeleteProxy(String url, int timeOut, Map<String, String> header,
        HttpProxy httpProxy) throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendDeleteRequestProxy(url, null, timeOut, header, httpProxy);
        return responseResult(response);
    }

    /**
     * POST
     *
     * @param url url
     * @param postBody postBody
     * @param header header
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpDeleteProxy(String url, Map<String, String> postBody, Map<String, String> header,
        HttpProxy httpProxy) throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendDeleteRequestProxy(url, postBody, CONN_TIMEOUT, header, httpProxy);
        return responseResult(response);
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
    public static HttpResponse doHttpDeleteProxy(String url, HttpProxy httpProxy)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendDeleteRequestProxy(url, null, CONN_TIMEOUT, null, httpProxy);
        return responseResult(response);
    }

    /**
     * 发送请求
     *
     * @param url url
     * @param postBody postBody
     * @param timeOut timeOut
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return okhttp3.Response
     * @author liugang
     * @since 2020/10/27 16:08
     */
    private static Response sendDeleteRequestProxy(String url, Map<String, String> postBody, int timeOut,
        Map<String, String> header, HttpProxy httpProxy)
        throws NoSuchAlgorithmException, KeyManagementException, IOException {
        OkHttpClient client = initOkHttpClientWithHttpProxy(timeOut, httpProxy);
        FormBody.Builder builder = new FormBody.Builder();
        if (postBody != null) {
            for (Map.Entry<String, String> entry : postBody.entrySet()) {
                if (entry.getValue() != null) {
                    builder.add(entry.getKey(), entry.getValue());
                }
            }
        }
        Request.Builder requestBuild = new Request.Builder();
        if (header != null) {
            for (Map.Entry<String, String> stringEntry : header.entrySet()) {
                requestBuild.addHeader(stringEntry.getKey(), stringEntry.getValue());
            }
        }
        Request request = requestBuild.url(url).delete(builder.build()).build();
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
    public static HttpResponse doHttpDelete(String url, String postBody, MediaType mediaType)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendDeleteRequest(url, postBody, CONN_TIMEOUT, mediaType, null);
        return responseResult(response);
    }

    /**
     * POST
     *
     * @param url url
     * @param postBody postBody
     * @param timeOut timeOut
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpDelete(String url, String postBody, int timeOut, MediaType mediaType)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendDeleteRequest(url, postBody, timeOut, mediaType, null);
        return responseResult(response);
    }

    /**
     * POST
     *
     * @param url url
     * @param postBody postBody
     * @param header header
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpDelete(String url, String postBody, MediaType mediaType,
        Map<String, String> header) throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendDeleteRequest(url, postBody, CONN_TIMEOUT, mediaType, header);
        return responseResult(response);
    }

    /**
     * POST
     *
     * @param url url
     * @param postBody postBody
     * @param header header
     * @param timeOut timeOut
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpDelete(String url, String postBody, int timeOut, MediaType mediaType,
        Map<String, String> header) throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendDeleteRequest(url, postBody, timeOut, mediaType, header);
        return responseResult(response);
    }

    /**
     * POST
     *
     * @param url url
     * @param postBody postBody
     * @param header header
     * @param timeOut timeOut
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpDelete(String url, String postBody, int timeOut, Map<String, String> header)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendDeleteRequest(url, postBody, timeOut, ChinkHttpMediaType.APPLICATION_JSON, header);
        return responseResult(response);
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
    public static HttpResponse doHttpDelete(String url, String postBody)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendDeleteRequest(url, postBody, CONN_TIMEOUT, ChinkHttpMediaType.APPLICATION_JSON, null);
        return responseResult(response);
    }

    /**
     * POST
     *
     * @param url url
     * @param postBody postBody
     * @param timeOut timeOut
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpDelete(String url, String postBody, int timeOut)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendDeleteRequest(url, postBody, timeOut, ChinkHttpMediaType.APPLICATION_JSON, null);
        return responseResult(response);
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
    private static Response sendDeleteRequest(String url, String postBody, int timeOut, MediaType mediaType,
        Map<String, String> header) throws NoSuchAlgorithmException, KeyManagementException, IOException {
        OkHttpClient client = initOkHttpClient(timeOut);
        Request.Builder requestBuild = new Request.Builder();
        if (header != null) {
            for (Map.Entry<String, String> stringEntry : header.entrySet()) {
                requestBuild.addHeader(stringEntry.getKey(), stringEntry.getValue());
            }
        }
        postBody = ChinkStringUtils.blankToDefault(postBody, "");
        Request request = requestBuild.url(url).delete(RequestBody.create(mediaType, postBody)).build();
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
    public static HttpResponse doHttpDeleteProxy(String url, String postBody, MediaType mediaType, HttpProxy httpProxy)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendDeleteRequestProxy(url, postBody, CONN_TIMEOUT, mediaType, null, httpProxy);
        return responseResult(response);
    }

    /**
     * POST
     *
     * @param url url
     * @param postBody postBody
     * @param timeOut timeOut
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpDeleteProxy(String url, String postBody, int timeOut, MediaType mediaType,
        HttpProxy httpProxy) throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendDeleteRequestProxy(url, postBody, timeOut, mediaType, null, httpProxy);
        return responseResult(response);
    }

    /**
     * POST
     *
     * @param url url
     * @param postBody postBody
     * @param header header
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpDeleteProxy(String url, String postBody, MediaType mediaType,
        Map<String, String> header, HttpProxy httpProxy)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendDeleteRequestProxy(url, postBody, CONN_TIMEOUT, mediaType, header, httpProxy);
        return responseResult(response);
    }

    /**
     * POST
     *
     * @param url url
     * @param postBody postBody
     * @param header header
     * @param timeOut timeOut
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpDeleteProxy(String url, String postBody, int timeOut, MediaType mediaType,
        Map<String, String> header, HttpProxy httpProxy)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendDeleteRequestProxy(url, postBody, timeOut, mediaType, header, httpProxy);
        return responseResult(response);
    }

    /**
     * POST
     *
     * @param url url
     * @param postBody postBody
     * @param header header
     * @param timeOut timeOut
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpDeleteProxy(String url, String postBody, int timeOut, Map<String, String> header,
        HttpProxy httpProxy) throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response =
            sendDeleteRequestProxy(url, postBody, timeOut, ChinkHttpMediaType.APPLICATION_JSON, header, httpProxy);
        return responseResult(response);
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
    public static HttpResponse doHttpDeleteProxy(String url, String postBody, HttpProxy httpProxy)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response =
            sendDeleteRequestProxy(url, postBody, CONN_TIMEOUT, ChinkHttpMediaType.APPLICATION_JSON, null, httpProxy);
        return responseResult(response);
    }

    /**
     * POST
     *
     * @param url url
     * @param postBody postBody
     * @param timeOut timeOut
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpDeleteProxy(String url, String postBody, int timeOut, HttpProxy httpProxy)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response =
            sendDeleteRequestProxy(url, postBody, timeOut, ChinkHttpMediaType.APPLICATION_JSON, null, httpProxy);
        return responseResult(response);
    }

    /**
     * POST
     *
     * @param url url
     * @param postBody postBody
     * @param header header
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpDeleteProxy(String url, String postBody, Map<String, String> header,
        HttpProxy httpProxy) throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response =
            sendDeleteRequestProxy(url, postBody, CONN_TIMEOUT, ChinkHttpMediaType.APPLICATION_JSON, header, httpProxy);
        return responseResult(response);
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
    private static Response sendDeleteRequestProxy(String url, String postBody, int timeOut, MediaType mediaType,
        Map<String, String> header, HttpProxy httpProxy)
        throws NoSuchAlgorithmException, KeyManagementException, IOException {
        OkHttpClient client = initOkHttpClientWithHttpProxy(timeOut, httpProxy);
        Request.Builder requestBuild = new Request.Builder();
        if (header != null) {
            for (Map.Entry<String, String> stringEntry : header.entrySet()) {
                requestBuild.addHeader(stringEntry.getKey(), stringEntry.getValue());
            }
        }
        postBody = ChinkStringUtils.blankToDefault(postBody, "");
        Request request = requestBuild.url(url).delete(RequestBody.create(mediaType, postBody)).build();
        return client.newCall(request).execute();
    }

    /**
     * POST
     *
     * @param url url
     * @param postBody postBody
     * @param header header
     * @param timeOut timeOut
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpPut(String url, Map<String, String> postBody, int timeOut,
        Map<String, String> header) throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPutRequest(url, postBody, timeOut, header);
        return responseResult(response);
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
    public static HttpResponse doHttpPut(String url, Map<String, String> postBody)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPutRequest(url, postBody, CONN_TIMEOUT, null);
        return responseResult(response);
    }

    /**
     * POST
     *
     * @param url url
     * @param postBody postBody
     * @param timeOut timeOut
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpPut(String url, Map<String, String> postBody, int timeOut)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPutRequest(url, postBody, timeOut, null);
        return responseResult(response);
    }

    /**
     * POST
     *
     * @param url url
     * @param header header
     * @param timeOut timeOut
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpPut(String url, int timeOut, Map<String, String> header)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPutRequest(url, null, timeOut, header);
        return responseResult(response);
    }

    /**
     * POST
     *
     * @param url url
     * @param postBody postBody
     * @param header header
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpPut(String url, Map<String, String> postBody, Map<String, String> header)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPutRequest(url, postBody, CONN_TIMEOUT, header);
        return responseResult(response);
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
    public static HttpResponse doHttpPut(String url)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPutRequest(url, null, CONN_TIMEOUT, null);
        return responseResult(response);
    }

    /**
     * 发送请求
     *
     * @param url url
     * @param postBody postBody
     * @param timeOut timeOut
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return okhttp3.Response
     * @author liugang
     * @since 2020/10/27 16:08
     */
    private static Response sendPutRequest(String url, Map<String, String> postBody, int timeOut,
        Map<String, String> header) throws NoSuchAlgorithmException, KeyManagementException, IOException {
        OkHttpClient client = initOkHttpClient(timeOut);
        FormBody.Builder builder = new FormBody.Builder();
        if (postBody != null) {
            for (Map.Entry<String, String> entry : postBody.entrySet()) {
                if (entry.getValue() != null) {
                    builder.add(entry.getKey(), entry.getValue());
                }
            }
        }
        Request.Builder requestBuild = new Request.Builder();
        if (header != null) {
            for (Map.Entry<String, String> stringEntry : header.entrySet()) {
                requestBuild.addHeader(stringEntry.getKey(), stringEntry.getValue());
            }
        }
        Request request = requestBuild.url(url).put(builder.build()).build();
        return client.newCall(request).execute();
    }

    /**
     * POST
     *
     * @param url url
     * @param postBody postBody
     * @param header header
     * @param timeOut timeOut
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpPutProxy(String url, Map<String, String> postBody, int timeOut,
        Map<String, String> header, HttpProxy httpProxy)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPutRequestProxy(url, postBody, timeOut, header, httpProxy);
        return responseResult(response);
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
    public static HttpResponse doHttpPutProxy(String url, Map<String, String> postBody, HttpProxy httpProxy)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPutRequestProxy(url, postBody, CONN_TIMEOUT, null, httpProxy);
        return responseResult(response);
    }

    /**
     * POST
     *
     * @param url url
     * @param postBody postBody
     * @param timeOut timeOut
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpPutProxy(String url, Map<String, String> postBody, int timeOut,
        HttpProxy httpProxy) throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPutRequestProxy(url, postBody, timeOut, null, httpProxy);
        return responseResult(response);
    }

    /**
     * POST
     *
     * @param url url
     * @param header header
     * @param timeOut timeOut
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpPutProxy(String url, int timeOut, Map<String, String> header, HttpProxy httpProxy)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPutRequestProxy(url, null, timeOut, header, httpProxy);
        return responseResult(response);
    }

    /**
     * POST
     *
     * @param url url
     * @param postBody postBody
     * @param header header
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpPutProxy(String url, Map<String, String> postBody, Map<String, String> header,
        HttpProxy httpProxy) throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPutRequestProxy(url, postBody, CONN_TIMEOUT, header, httpProxy);
        return responseResult(response);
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
    public static HttpResponse doHttpPutProxy(String url, HttpProxy httpProxy)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPutRequestProxy(url, null, CONN_TIMEOUT, null, httpProxy);
        return responseResult(response);
    }

    /**
     * 发送请求
     *
     * @param url url
     * @param postBody postBody
     * @param timeOut timeOut
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return okhttp3.Response
     * @author liugang
     * @since 2020/10/27 16:08
     */
    private static Response sendPutRequestProxy(String url, Map<String, String> postBody, int timeOut,
        Map<String, String> header, HttpProxy httpProxy)
        throws NoSuchAlgorithmException, KeyManagementException, IOException {
        OkHttpClient client = initOkHttpClientWithHttpProxy(timeOut, httpProxy);
        FormBody.Builder builder = new FormBody.Builder();
        if (postBody != null) {
            for (Map.Entry<String, String> entry : postBody.entrySet()) {
                if (entry.getValue() != null) {
                    builder.add(entry.getKey(), entry.getValue());
                }
            }
        }
        Request.Builder requestBuild = new Request.Builder();
        if (header != null) {
            for (Map.Entry<String, String> stringEntry : header.entrySet()) {
                requestBuild.addHeader(stringEntry.getKey(), stringEntry.getValue());
            }
        }
        Request request = requestBuild.url(url).put(builder.build()).build();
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
    public static HttpResponse doHttpPut(String url, String postBody, MediaType mediaType)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPutRequest(url, postBody, CONN_TIMEOUT, mediaType, null);
        return responseResult(response);
    }

    /**
     * POST
     *
     * @param url url
     * @param postBody postBody
     * @param timeOut timeOut
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpPut(String url, String postBody, int timeOut, MediaType mediaType)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPutRequest(url, postBody, timeOut, mediaType, null);
        return responseResult(response);
    }

    /**
     * POST
     *
     * @param url url
     * @param postBody postBody
     * @param header header
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpPut(String url, String postBody, MediaType mediaType, Map<String, String> header)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPutRequest(url, postBody, CONN_TIMEOUT, mediaType, header);
        return responseResult(response);
    }

    /**
     * POST
     *
     * @param url url
     * @param postBody postBody
     * @param header header
     * @param timeOut timeOut
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpPut(String url, String postBody, int timeOut, MediaType mediaType,
        Map<String, String> header) throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPutRequest(url, postBody, timeOut, mediaType, header);
        return responseResult(response);
    }

    /**
     * POST
     *
     * @param url url
     * @param postBody postBody
     * @param header header
     * @param timeOut timeOut
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpPut(String url, String postBody, int timeOut, Map<String, String> header)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPutRequest(url, postBody, timeOut, ChinkHttpMediaType.APPLICATION_JSON, header);
        return responseResult(response);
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
    public static HttpResponse doHttpPut(String url, String postBody)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPutRequest(url, postBody, CONN_TIMEOUT, ChinkHttpMediaType.APPLICATION_JSON, null);
        return responseResult(response);
    }

    /**
     * POST
     *
     * @param url url
     * @param postBody postBody
     * @param timeOut timeOut
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpPut(String url, String postBody, int timeOut)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPutRequest(url, postBody, timeOut, ChinkHttpMediaType.APPLICATION_JSON, null);
        return responseResult(response);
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
    private static Response sendPutRequest(String url, String postBody, int timeOut, MediaType mediaType,
        Map<String, String> header) throws NoSuchAlgorithmException, KeyManagementException, IOException {
        OkHttpClient client = initOkHttpClient(timeOut);
        Request.Builder requestBuild = new Request.Builder();
        if (header != null) {
            for (Map.Entry<String, String> stringEntry : header.entrySet()) {
                requestBuild.addHeader(stringEntry.getKey(), stringEntry.getValue());
            }
        }
        postBody = ChinkStringUtils.blankToDefault(postBody, "");
        Request request = requestBuild.url(url).put(RequestBody.create(mediaType, postBody)).build();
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
    public static HttpResponse doHttpPutProxy(String url, String postBody, MediaType mediaType, HttpProxy httpProxy)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPutRequestProxy(url, postBody, CONN_TIMEOUT, mediaType, null, httpProxy);
        return responseResult(response);
    }

    /**
     * POST
     *
     * @param url url
     * @param postBody postBody
     * @param timeOut timeOut
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpPutProxy(String url, String postBody, int timeOut, MediaType mediaType,
        HttpProxy httpProxy) throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPutRequestProxy(url, postBody, timeOut, mediaType, null, httpProxy);
        return responseResult(response);
    }

    /**
     * POST
     *
     * @param url url
     * @param postBody postBody
     * @param header header
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpPutProxy(String url, String postBody, MediaType mediaType,
        Map<String, String> header, HttpProxy httpProxy)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPutRequestProxy(url, postBody, CONN_TIMEOUT, mediaType, header, httpProxy);
        return responseResult(response);
    }

    /**
     * POST
     *
     * @param url url
     * @param postBody postBody
     * @param header header
     * @param timeOut timeOut
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpPutProxy(String url, String postBody, int timeOut, MediaType mediaType,
        Map<String, String> header, HttpProxy httpProxy)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response = sendPutRequestProxy(url, postBody, timeOut, mediaType, header, httpProxy);
        return responseResult(response);
    }

    /**
     * POST
     *
     * @param url url
     * @param postBody postBody
     * @param header header
     * @param timeOut timeOut
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpPutProxy(String url, String postBody, int timeOut, Map<String, String> header,
        HttpProxy httpProxy) throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response =
            sendPutRequestProxy(url, postBody, timeOut, ChinkHttpMediaType.APPLICATION_JSON, header, httpProxy);
        return responseResult(response);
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
    public static HttpResponse doHttpPutProxy(String url, String postBody, HttpProxy httpProxy)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response =
            sendPutRequestProxy(url, postBody, CONN_TIMEOUT, ChinkHttpMediaType.APPLICATION_JSON, null, httpProxy);
        return responseResult(response);
    }

    /**
     * POST
     *
     * @param url url
     * @param postBody postBody
     * @param timeOut timeOut
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpPutProxy(String url, String postBody, int timeOut, HttpProxy httpProxy)
        throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response =
            sendPutRequestProxy(url, postBody, timeOut, ChinkHttpMediaType.APPLICATION_JSON, null, httpProxy);
        return responseResult(response);
    }

    /**
     * POST
     *
     * @param url url
     * @param postBody postBody
     * @param header header
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static HttpResponse doHttpPutProxy(String url, String postBody, Map<String, String> header,
        HttpProxy httpProxy) throws IOException, KeyManagementException, NoSuchAlgorithmException {
        Response response =
            sendPutRequestProxy(url, postBody, CONN_TIMEOUT, ChinkHttpMediaType.APPLICATION_JSON, header, httpProxy);
        return responseResult(response);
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
    private static Response sendPutRequestProxy(String url, String postBody, int timeOut, MediaType mediaType,
        Map<String, String> header, HttpProxy httpProxy)
        throws NoSuchAlgorithmException, KeyManagementException, IOException {
        OkHttpClient client = initOkHttpClientWithHttpProxy(timeOut, httpProxy);
        Request.Builder requestBuild = new Request.Builder();
        if (header != null) {
            for (Map.Entry<String, String> stringEntry : header.entrySet()) {
                requestBuild.addHeader(stringEntry.getKey(), stringEntry.getValue());
            }
        }
        postBody = ChinkStringUtils.blankToDefault(postBody, "");
        Request request = requestBuild.url(url).put(RequestBody.create(mediaType, postBody)).build();
        return client.newCall(request).execute();
    }

    /**
     * 请求结果
     *
     * @param response response
     * @throws IOException IOException
     * @return com.liuchink.chinkutils.net.bean.HttpResponse
     * @author liugang
     * @since 2020/10/27 16:08
     */
    private static HttpResponse responseResult(Response response) throws IOException {
        HttpResponse httpResponse = new HttpResponse();
        if (response != null) {
            httpResponse.getStatus().setCode(response.code());
            httpResponse.getStatus().setMessage(response.message());
            httpResponse.getStatus().setHeaders(response.headers());
            ResponseBody responseBody = response.body();
            if (responseBody != null) {
                httpResponse.getResult().setBody(responseBody.string());
            } else {
                httpResponse.getResult().setBody("");
            }
            if (response.body() != null) {
                response.body().close();
            }
            response.close();
        }
        return httpResponse;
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

    /**
     * 初始化一个OkHttpClient对象
     *
     * @param connTimeout 超时时间
     * @return okhttp3.OkHttpClient
     * @author liugang
     * @since 2020/10/27 16:08
     */
    private static OkHttpClient initOkHttpClient(int connTimeout)
        throws NoSuchAlgorithmException, KeyManagementException {
        TrustAllManager trustAllManager = new TrustAllManager();
        return new OkHttpClient().newBuilder().connectTimeout(connTimeout, TimeUnit.MILLISECONDS)
            .callTimeout(CALL_TIMEOUT, TimeUnit.MILLISECONDS).readTimeout(READ_TIMEOUT, TimeUnit.MILLISECONDS)
            .writeTimeout(WRITE_TIMEOUT, TimeUnit.MILLISECONDS)
            .sslSocketFactory(createTrustAllSslFactory(trustAllManager), trustAllManager)
            .hostnameVerifier(createTrustAllHostnameVerifier()).retryOnConnectionFailure(true).build();
    }

    /**
     * 初始化一个OkHttpClient对象
     *
     * @param connTimeout 超时时间
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @return okhttp3.OkHttpClient
     * @author liugang
     * @since 2020/10/27 16:08
     */
    private static OkHttpClient initOkHttpClientWithHttpProxy(int connTimeout, HttpProxy httpProxy)
        throws KeyManagementException, NoSuchAlgorithmException, UnknownHostException {
        TrustAllManager trustAllManager = new TrustAllManager();
        InetAddress inetAddress = InetAddress.getByName(httpProxy.getHostName());
        return new OkHttpClient().newBuilder()
            .proxy(new Proxy(Proxy.Type.HTTP, new InetSocketAddress(inetAddress, httpProxy.getPort())))
            .connectTimeout(connTimeout, TimeUnit.MILLISECONDS).callTimeout(CALL_TIMEOUT, TimeUnit.MILLISECONDS)
            .readTimeout(READ_TIMEOUT, TimeUnit.MILLISECONDS).writeTimeout(WRITE_TIMEOUT, TimeUnit.MILLISECONDS)
            .sslSocketFactory(createTrustAllSslFactory(trustAllManager), trustAllManager)
            .hostnameVerifier(createTrustAllHostnameVerifier()).retryOnConnectionFailure(true).build();
    }

    private static SSLSocketFactory createTrustAllSslFactory(TrustAllManager trustAllManager)
        throws NoSuchAlgorithmException, KeyManagementException {
        SSLSocketFactory ssfFactory;
        SSLContext sc = SSLContext.getInstance("TLS");
        sc.init(null, new TrustManager[] {trustAllManager}, new SecureRandom());
        ssfFactory = sc.getSocketFactory();
        return ssfFactory;
    }

    private static HostnameVerifier createTrustAllHostnameVerifier() {
        return (hostname, session) -> true;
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
     * @deprecated
     */
    private static OkHttpClient initOkHttpClientWithSsl(int connTimeout, String credentialPath, String password,
        HttpProxy httpProxy) throws CertificateException, UnrecoverableKeyException, NoSuchAlgorithmException,
        KeyStoreException, KeyManagementException, IOException {
        if (httpProxy != null) {
            InetAddress inetAddress = InetAddress.getByName(httpProxy.getHostName());
            return new OkHttpClient().newBuilder()
                .proxy(new Proxy(Proxy.Type.HTTP, new InetSocketAddress(inetAddress, httpProxy.getPort())))
                .connectTimeout(connTimeout, TimeUnit.MILLISECONDS).callTimeout(CALL_TIMEOUT, TimeUnit.MILLISECONDS)
                .readTimeout(READ_TIMEOUT, TimeUnit.MILLISECONDS).writeTimeout(WRITE_TIMEOUT, TimeUnit.MILLISECONDS)
                .sslSocketFactory(Objects.requireNonNull(getSocketFactory(credentialPath, password)))
                .retryOnConnectionFailure(true)
                // 此处将hostnameVerifier
                // 验证关闭掉,会使SSL的安全性降低,如果想要使用这个验证,请不要使用私签证书,注释掉下面这段代码,运行体验一下
                .hostnameVerifier((hostname, session) -> true).connectTimeout(connTimeout, TimeUnit.MILLISECONDS)
                .writeTimeout(WRITE_TIMEOUT, TimeUnit.MILLISECONDS).readTimeout(READ_TIMEOUT, TimeUnit.MILLISECONDS)
                .build();
        } else {
            return new OkHttpClient().newBuilder().connectTimeout(connTimeout, TimeUnit.MILLISECONDS)
                .readTimeout(READ_TIMEOUT, TimeUnit.MILLISECONDS).callTimeout(CALL_TIMEOUT, TimeUnit.MILLISECONDS)
                .writeTimeout(WRITE_TIMEOUT, TimeUnit.MILLISECONDS)
                .sslSocketFactory(Objects.requireNonNull(getSocketFactory(credentialPath, password)),
                    getX509TrustManager())
                .retryOnConnectionFailure(true)
                // 此处将hostnameVerifier
                // 验证关闭掉,会使SSL的安全性降低,如果想要使用这个验证,请不要使用私签证书,注释掉下面这段代码,运行体验一下
                .hostnameVerifier((hostname, session) -> true).connectTimeout(connTimeout, TimeUnit.SECONDS)
                .writeTimeout(WRITE_TIMEOUT, TimeUnit.SECONDS).readTimeout(READ_TIMEOUT, TimeUnit.SECONDS).build();
        }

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
    private static SSLSocketFactory getSocketFactory(String credentialPath, String password)
        throws UnrecoverableKeyException, NoSuchAlgorithmException, KeyStoreException, KeyManagementException,
        IOException, CertificateException {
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

    public static X509TrustManager getX509TrustManager() throws NoSuchAlgorithmException, KeyStoreException {
        X509TrustManager trustManager = null;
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
