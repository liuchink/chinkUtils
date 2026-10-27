package com.liuchink.chinkutils.net;

import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.StrUtil;
import com.liuchink.chinkutils.net.bean.HttpProxy;
import com.liuchink.chinkutils.net.bean.HttpResponse;
import com.liuchink.chinkutils.net.bean.TrustAllManager;
import com.liuchink.chinkutils.string.ChinkStringUtils;
import lombok.extern.slf4j.Slf4j;
import okhttp3.*;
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
import java.nio.charset.Charset;
import java.security.*;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

/**
 * http请求工具类
 *
 * @author liugang
 * @since 2020/10/27 16:08
 */
@Slf4j
public class ChinkOkHttpV2Utils {
    private static final OkHttpClient BASE_CLIENT =
        new OkHttpClient.Builder().connectionPool(new ConnectionPool(32, 5, TimeUnit.MINUTES)).build();
    private static final TrustAllManager TRUST_ALL_MANAGER = new TrustAllManager();
    private static final HostnameVerifier TRUST_ALL_HOSTNAME_VERIFIER = (hostname, session) -> true;
    private static volatile SSLSocketFactory trustAllSslFactory;
    private static final int CALL_TIMEOUT_OFFSET = 10000;
    private static final String USER_AGENT_UPLOAD = "chinkUtils File Upload";
    private final int connTimeout;
    private final int readTimeout;
    private final int writeTimeout;
    private final int callTimeout;
    private final HttpProxy httpProxy;
    private final boolean trustAll;
    private final OkHttpClient client;
    private final ConcurrentHashMap<String, OkHttpClient> sslClientCache = new ConcurrentHashMap<>();

    public ChinkOkHttpV2Utils() {
        this(10000, null);
    }

    public ChinkOkHttpV2Utils(HttpProxy httpProxy) {
        this(10000, httpProxy);
    }

    public ChinkOkHttpV2Utils(int connTimeout, boolean trustAll) {
        this(connTimeout, connTimeout, connTimeout, connTimeout + CALL_TIMEOUT_OFFSET, null, trustAll);
    }

    public ChinkOkHttpV2Utils(int connTimeout, HttpProxy httpProxy, boolean trustAll) {
        this(connTimeout, connTimeout, connTimeout, connTimeout + CALL_TIMEOUT_OFFSET, httpProxy, trustAll);
    }

    public ChinkOkHttpV2Utils(int connTimeout, HttpProxy httpProxy) {
        this(connTimeout, connTimeout, connTimeout, connTimeout + CALL_TIMEOUT_OFFSET, httpProxy, false);
    }

    public ChinkOkHttpV2Utils(int connTimeout, int readTimeout, HttpProxy httpProxy) {
        this(connTimeout, readTimeout, readTimeout, connTimeout + readTimeout + CALL_TIMEOUT_OFFSET, httpProxy, false);
    }

    public ChinkOkHttpV2Utils(int connTimeout, int readTimeout, int writeTimeout, HttpProxy httpProxy) {
        this(connTimeout, readTimeout, writeTimeout, connTimeout + readTimeout + writeTimeout + CALL_TIMEOUT_OFFSET,
            httpProxy, false);
    }

    public ChinkOkHttpV2Utils(int connTimeout, int readTimeout, int writeTimeout, int callTimeout,
        HttpProxy httpProxy) {
        this(connTimeout, readTimeout, writeTimeout, callTimeout, httpProxy, false);
    }

    public ChinkOkHttpV2Utils(int connTimeout, int readTimeout, int writeTimeout, int callTimeout, HttpProxy httpProxy,
        boolean trustAll) {
        this.connTimeout = connTimeout;
        this.readTimeout = readTimeout;
        this.writeTimeout = writeTimeout;
        this.callTimeout = callTimeout;
        this.httpProxy = httpProxy;
        this.trustAll = trustAll;
        this.client = buildClient();
    }

    // ================== HTTP 请求方法（保持原样，逻辑不变） ==================

    public HttpResponse doHttpGet(String url, boolean isByte) throws Exception {
        return parseResponse(sendGetRequest(url, null, null), isByte);
    }

    public HttpResponse doHttpGet(String url, Map<String, Object> params, boolean isByte) throws Exception {
        return parseResponse(sendGetRequest(url, params, null), isByte);
    }

    public HttpResponse doHttpGet(String url, Map<String, Object> params, Map<String, String> header, boolean isByte)
        throws Exception {
        return parseResponse(sendGetRequest(url, params, header), isByte);
    }

    private Response sendGetRequest(String url, Map<String, Object> params, Map<String, String> header)
        throws Exception {
        final OkHttpClient client = getOkHttpClient();
        HttpUrl.Builder urlBuilder = Objects.requireNonNull(HttpUrl.parse(url)).newBuilder();
        if (params != null && !params.isEmpty()) {
            for (Map.Entry<String, Object> entry : params.entrySet()) {
                if (entry.getKey() != null && entry.getValue() != null) {
                    urlBuilder.addQueryParameter(entry.getKey(), String.valueOf(entry.getValue()));
                }
            }
        }
        Request.Builder requestBuilder = new Request.Builder();
        if (header != null) {
            for (Map.Entry<String, String> stringEntry : header.entrySet()) {
                requestBuilder.addHeader(stringEntry.getKey(), stringEntry.getValue());
            }
        }
        return client.newCall(requestBuilder.url(urlBuilder.build()).build()).execute();
    }

    public HttpResponse doHttpPost(String url, boolean isByte) throws Exception {
        return parseResponse(sendPostRequest(url, null, null, null), isByte);
    }

    public HttpResponse doHttpPost(String url, Map<String, Object> params, boolean isByte) throws Exception {
        return parseResponse(sendPostRequest(url, params, null, null), isByte);
    }

    public HttpResponse doHttpPost(String url, Map<String, Object> params, Map<String, String> header, boolean isByte,
        String charset) throws Exception {
        return parseResponse(sendPostRequest(url, params, header, charset), isByte);
    }

    public Response sendPostRequest(String url, Map<String, Object> postBody, Map<String, String> header,
        String charsetName) throws Exception {
        final OkHttpClient client = getOkHttpClient();
        FormBody.Builder builder =
            StrUtil.isBlank(charsetName) ? new FormBody.Builder() : new FormBody.Builder(Charset.forName(charsetName));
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
        return client.newCall(requestBuilder.url(url).post(builder.build()).build()).execute();
    }

    public HttpResponse doHttpPost(String url, String postBody, boolean isByte) throws Exception {
        return parseResponse(sendPostBodyRequest(url, postBody, null, ChinkHttpMediaType.APPLICATION_JSON), isByte);
    }

    public HttpResponse doHttpPost(String url, String postBody, Map<String, String> header, boolean isByte)
        throws Exception {
        return parseResponse(sendPostBodyRequest(url, postBody, header, ChinkHttpMediaType.APPLICATION_JSON), isByte);
    }

    public HttpResponse doHttpPost(String url, String postBody, Map<String, String> header, MediaType mediaType,
        boolean isByte) throws Exception {
        return parseResponse(sendPostBodyRequest(url, postBody, header, mediaType), isByte);
    }

    public HttpResponse doHttpPostWithSsl(String url, String postBody, String credentialPath, String password,
        boolean isByte) throws Exception {
        return parseResponse(sendPostRequestWithSsl(url, postBody, connTimeout, ChinkHttpMediaType.APPLICATION_JSON,
            null, credentialPath, password), isByte);
    }

    public Response sendPostBodyRequest(String url, String postBody, Map<String, String> header, MediaType mediaType)
        throws Exception {
        final OkHttpClient client = getOkHttpClient();
        Request.Builder requestBuild = new Request.Builder();
        if (header != null) {
            for (Map.Entry<String, String> stringEntry : header.entrySet()) {
                requestBuild.addHeader(stringEntry.getKey(), stringEntry.getValue());
            }
        }
        postBody = ChinkStringUtils.blankToDefault(postBody, "");
        // 注意：OkHttp 4.x 建议使用 RequestBody.create(String, MediaType) 替代旧方法
        Request request = requestBuild.url(url).post(RequestBody.create(postBody, mediaType)).build();
        return client.newCall(request).execute();
    }

    private Response sendPostRequestWithSsl(String url, String postBody, int timeOut, MediaType mediaType,
        Map<String, String> header, String credentialPath, String password) throws Exception {
        OkHttpClient client = getSslClient(timeOut, credentialPath, password);
        Request.Builder requestBuild = new Request.Builder();
        if (header != null) {
            for (Map.Entry<String, String> stringEntry : header.entrySet()) {
                requestBuild.addHeader(stringEntry.getKey(), stringEntry.getValue());
            }
        }
        postBody = ChinkStringUtils.blankToDefault(postBody, "");
        return client.newCall(requestBuild.url(url).post(RequestBody.create(postBody, mediaType)).build()).execute();
    }

    public HttpResponse doHttpDelete(String url, boolean isByte) throws Exception {
        return parseResponse(sendDeleteRequest(url, null, null), isByte);
    }

    public HttpResponse doHttpDelete(String url, Map<String, Object> params, boolean isByte) throws Exception {
        return parseResponse(sendDeleteRequest(url, params, null), isByte);
    }

    public HttpResponse doHttpDelete(String url, Map<String, Object> params, Map<String, String> header, boolean isByte)
        throws Exception {
        return parseResponse(sendDeleteRequest(url, params, header), isByte);
    }

    public Response sendDeleteRequest(String url, Map<String, Object> postBody, Map<String, String> header)
        throws Exception {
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
        return client.newCall(requestBuilder.url(url).delete(builder.build()).build()).execute();
    }

    public HttpResponse doHttpDelete(String url, String postBody, boolean isByte) throws Exception {
        return parseResponse(sendDeleteRequest(url, postBody, null, ChinkHttpMediaType.APPLICATION_JSON), isByte);
    }

    public HttpResponse doHttpDelete(String url, String postBody, Map<String, String> header, boolean isByte)
        throws Exception {
        return parseResponse(sendDeleteRequest(url, postBody, header, ChinkHttpMediaType.APPLICATION_JSON), isByte);
    }

    public HttpResponse doHttpDelete(String url, String postBody, Map<String, String> header, MediaType mediaType,
        boolean isByte) throws Exception {
        return parseResponse(sendDeleteRequest(url, postBody, header, mediaType), isByte);
    }

    public Response sendDeleteRequest(String url, String postBody, Map<String, String> header, MediaType mediaType)
        throws Exception {
        final OkHttpClient client = getOkHttpClient();
        Request.Builder requestBuild = new Request.Builder();
        if (header != null) {
            for (Map.Entry<String, String> stringEntry : header.entrySet()) {
                requestBuild.addHeader(stringEntry.getKey(), stringEntry.getValue());
            }
        }
        postBody = ChinkStringUtils.blankToDefault(postBody, "");
        return client.newCall(requestBuild.url(url).delete(RequestBody.create(postBody, mediaType)).build()).execute();
    }

    public HttpResponse doHttpPut(String url, boolean isByte) throws Exception {
        return parseResponse(sendPutRequest(url, null, null), isByte);
    }

    public HttpResponse doHttpPut(String url, Map<String, Object> params, boolean isByte) throws Exception {
        return parseResponse(sendPutRequest(url, params, null), isByte);
    }

    public HttpResponse doHttpPut(String url, Map<String, Object> params, Map<String, String> header, boolean isByte)
        throws Exception {
        return parseResponse(sendPutRequest(url, params, header), isByte);
    }

    public Response sendPutRequest(String url, Map<String, Object> postBody, Map<String, String> header)
        throws Exception {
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
        return client.newCall(requestBuilder.url(url).put(builder.build()).build()).execute();
    }

    public HttpResponse doHttpPut(String url, String postBody, boolean isByte) throws Exception {
        return parseResponse(sendPutRequest(url, postBody, null, ChinkHttpMediaType.APPLICATION_JSON), isByte);
    }

    public HttpResponse doHttpPut(String url, String postBody, Map<String, String> header, boolean isByte)
        throws Exception {
        return parseResponse(sendPutRequest(url, postBody, header, ChinkHttpMediaType.APPLICATION_JSON), isByte);
    }

    public HttpResponse doHttpPut(String url, String postBody, Map<String, String> header, MediaType mediaType,
        boolean isByte) throws Exception {
        return parseResponse(sendPutRequest(url, postBody, header, mediaType), isByte);
    }

    public Response sendPutRequest(String url, String postBody, Map<String, String> header, MediaType mediaType)
        throws Exception {
        final OkHttpClient client = getOkHttpClient();
        Request.Builder requestBuild = new Request.Builder();
        if (header != null) {
            for (Map.Entry<String, String> stringEntry : header.entrySet()) {
                requestBuild.addHeader(stringEntry.getKey(), stringEntry.getValue());
            }
        }
        postBody = ChinkStringUtils.blankToDefault(postBody, "");
        return client.newCall(requestBuild.url(url).put(RequestBody.create(postBody, mediaType)).build()).execute();
    }

    public HttpResponse uploadFile(String url, File file, String fileFieldName, Map<String, String> additionalParams,
        Map<String, String> header, boolean isByte) throws Exception {
        return uploadFile(url, file, fileFieldName, file.getName(), additionalParams, header, isByte);
    }

    public HttpResponse uploadFile(String url, File file, String fileFieldName, String fileName,
        Map<String, String> additionalParams, Map<String, String> header, boolean isByte) throws Exception {
        OkHttpClient client = getOkHttpClient();
        MultipartBody.Builder builder = new MultipartBody.Builder().setType(MultipartBody.FORM).addFormDataPart(
            fileFieldName, fileName, RequestBody.create(file, ChinkHttpMediaType.APPLICATION_OCTET_STREAM));
        if (additionalParams != null) {
            for (Map.Entry<String, String> entry : additionalParams.entrySet()) {
                builder.addFormDataPart(entry.getKey(), entry.getValue());
            }
        }
        Request.Builder requestBuild = new Request.Builder();
        if (header != null) {
            for (Map.Entry<String, String> stringEntry : header.entrySet()) {
                requestBuild.addHeader(stringEntry.getKey(), stringEntry.getValue());
            }
        }
        Request request =
            requestBuild.url(url).post(builder.build()).addHeader(HttpHeaders.USER_AGENT, USER_AGENT_UPLOAD).build();
        return parseResponse(client.newCall(request).execute(), isByte);
    }

    public HttpResponse uploadFile(String url, File[] file, String fileFieldName, String fileName,
        Map<String, String> additionalParams, Map<String, String> header, boolean isByte) throws Exception {
        OkHttpClient client = getOkHttpClient();
        MultipartBody.Builder builder = new MultipartBody.Builder().setType(MultipartBody.FORM);
        for (File fileTemp : file) {
            builder.addFormDataPart(fileFieldName, fileTemp.getName(),
                RequestBody.create(fileTemp, ChinkHttpMediaType.APPLICATION_OCTET_STREAM));
        }
        if (additionalParams != null) {
            for (Map.Entry<String, String> entry : additionalParams.entrySet()) {
                builder.addFormDataPart(entry.getKey(), entry.getValue());
            }
        }
        Request.Builder requestBuild = new Request.Builder();
        if (header != null) {
            for (Map.Entry<String, String> stringEntry : header.entrySet()) {
                requestBuild.addHeader(stringEntry.getKey(), stringEntry.getValue());
            }
        }
        Request request =
            requestBuild.url(url).post(builder.build()).addHeader(HttpHeaders.USER_AGENT, USER_AGENT_UPLOAD).build();
        return parseResponse(client.newCall(request).execute(), isByte);
    }

    public HttpResponse uploadFileByte(String url, byte[] fileData, String fileFieldName, String fileName,
        Map<String, String> additionalParams, Map<String, String> header, boolean isByte) throws Exception {
        OkHttpClient client = getOkHttpClient();
        MultipartBody.Builder builder = new MultipartBody.Builder().setType(MultipartBody.FORM).addFormDataPart(
            fileFieldName, fileName, RequestBody.create(fileData, ChinkHttpMediaType.APPLICATION_OCTET_STREAM));
        if (additionalParams != null) {
            for (Map.Entry<String, String> entry : additionalParams.entrySet()) {
                builder.addFormDataPart(entry.getKey(), entry.getValue());
            }
        }
        Request.Builder requestBuild = new Request.Builder();
        if (header != null) {
            for (Map.Entry<String, String> stringEntry : header.entrySet()) {
                requestBuild.addHeader(stringEntry.getKey(), stringEntry.getValue());
            }
        }
        Request request =
            requestBuild.url(url).post(builder.build()).addHeader(HttpHeaders.USER_AGENT, USER_AGENT_UPLOAD).build();
        return parseResponse(client.newCall(request).execute(), isByte);
    }

    public HttpResponse parseResponse(Response response, boolean isByte) throws IOException {
        if (response == null) {
            return new HttpResponse();
        }
        try (Response r = response) {
            HttpResponse httpResponse = new HttpResponse();
            httpResponse.getStatus().setCode(r.code());
            httpResponse.getStatus().setMessage(r.message());
            httpResponse.getStatus().setHeaders(r.headers());
            ResponseBody body = r.body();
            if (body != null) {
                if (isByte) {
                    httpResponse.getResult().setBodyByte(body.bytes());
                } else {
                    httpResponse.getResult().setBody(body.string());
                }
            }
            return httpResponse;
        }
    }

    @SuppressWarnings("RedundantThrows")
    public OkHttpClient getOkHttpClient()
        throws NoSuchAlgorithmException, KeyManagementException, UnknownHostException {
        return client;
    }

    @SuppressWarnings("RedundantThrows")
    public OkHttpClient getNewOkHttpClient()
        throws NoSuchAlgorithmException, KeyManagementException, UnknownHostException {
        return getOkHttpClient();
    }

    public void clearSslCache() {
        sslClientCache.clear();
    }

    private OkHttpClient buildClient() {
        OkHttpClient.Builder builder = BASE_CLIENT.newBuilder().connectTimeout(connTimeout, TimeUnit.MILLISECONDS)
            .readTimeout(readTimeout, TimeUnit.MILLISECONDS).writeTimeout(writeTimeout, TimeUnit.MILLISECONDS)
            .callTimeout(callTimeout, TimeUnit.MILLISECONDS).retryOnConnectionFailure(true);

        if (trustAll) {
            builder.sslSocketFactory(initTrustAllFactory(), TRUST_ALL_MANAGER)
                .hostnameVerifier(TRUST_ALL_HOSTNAME_VERIFIER);
        }

        if (httpProxy != null) {
            InetSocketAddress address;
            try {
                InetAddress inetAddress = InetAddress.getByName(httpProxy.getHostName());
                address = new InetSocketAddress(inetAddress, httpProxy.getPort());
            } catch (UnknownHostException e) {
                throw new IllegalStateException("Cannot resolve proxy host: " + httpProxy.getHostName(), e);
            }
            builder.proxy(new Proxy(Proxy.Type.HTTP, address));
            if (httpProxy.getUserName() != null && !httpProxy.getUserName().isEmpty()) {
                builder.proxyAuthenticator((route, response) -> {
                    String credential = Credentials.basic(httpProxy.getUserName(), httpProxy.getPassword());
                    return response.request().newBuilder().header("Proxy-Authorization", credential).build();
                });
            }
        }
        return builder.build();
    }

    private static SSLSocketFactory initTrustAllFactory() {
        if (trustAllSslFactory == null) {
            synchronized (ChinkOkHttpV2Utils.class) {
                if (trustAllSslFactory == null) {
                    try {
                        SSLContext sc = SSLContext.getInstance("TLS");
                        sc.init(null, new TrustManager[] {TRUST_ALL_MANAGER}, new SecureRandom());
                        trustAllSslFactory = sc.getSocketFactory();
                    } catch (Exception e) {
                        throw new IllegalStateException("Failed to init TrustAll SSL context: " + e.getMessage(), e);
                    }
                }
            }
        }
        return trustAllSslFactory;
    }

    private OkHttpClient getSslClient(int timeout, String credentialPath, String password) throws Exception {
        String cacheKey = credentialPath + "|" + Integer.toHexString(Objects.hashCode(password));
        return sslClientCache.computeIfAbsent(cacheKey, k -> {
            try {
                return initOkHttpClientWithSsl(timeout, credentialPath, password);
            } catch (Exception e) {
                throw new IllegalStateException("Failed to init SSL client for " + credentialPath, e);
            }
        });
    }

    private OkHttpClient initOkHttpClientWithSsl(int connTimeout, String credentialPath, String password)
        throws Exception {
        OkHttpClient.Builder builder = BASE_CLIENT.newBuilder().connectTimeout(connTimeout, TimeUnit.MILLISECONDS) // 原代码写成了
            // SECONDS
            .readTimeout(readTimeout, TimeUnit.MILLISECONDS).callTimeout(callTimeout, TimeUnit.MILLISECONDS)
            .writeTimeout(writeTimeout, TimeUnit.MILLISECONDS)
            .sslSocketFactory(Objects.requireNonNull(getSocketFactory(credentialPath, password)), getX509TrustManager())
            .retryOnConnectionFailure(true).hostnameVerifier((hostname, session) -> true);

        if (httpProxy != null) {
            InetAddress inetAddress = InetAddress.getByName(httpProxy.getHostName());
            builder.proxy(new Proxy(Proxy.Type.HTTP, new InetSocketAddress(inetAddress, httpProxy.getPort())));
            if (httpProxy.getUserName() != null && !httpProxy.getUserName().isEmpty()) {
                builder.proxyAuthenticator((route, response) -> {
                    String credential = Credentials.basic(httpProxy.getUserName(), httpProxy.getPassword());
                    return response.request().newBuilder().header("Proxy-Authorization", credential).build();
                });
            }
        }
        return builder.build();
    }

    private SSLSocketFactory getSocketFactory(String credentialPath, String password) throws Exception {
        KeyStore keyStore = KeyStore.getInstance("PKCS12");
        try (FileInputStream instream = new FileInputStream(credentialPath)) {
            keyStore.load(instream, password.toCharArray());
        }
        SSLContext sslcontext = SSLContexts.custom().loadKeyMaterial(keyStore, password.toCharArray()).build();
        return sslcontext.getSocketFactory();
    }

    public static X509TrustManager getX509TrustManager() throws NoSuchAlgorithmException, KeyStoreException {
        TrustManagerFactory trustManagerFactory =
            TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init((KeyStore)null);
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        if (trustManagers.length != 1 || !(trustManagers[0] instanceof X509TrustManager)) {
            throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
        }
        return (X509TrustManager)trustManagers[0];
    }
}