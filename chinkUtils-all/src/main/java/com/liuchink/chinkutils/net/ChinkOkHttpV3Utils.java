package com.liuchink.chinkutils.net;

import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.StrUtil;
import com.liuchink.chinkutils.net.bean.*;
import lombok.extern.slf4j.Slf4j;
import okhttp3.*;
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
import java.nio.charset.StandardCharsets;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

@Slf4j
public class ChinkOkHttpV3Utils {

    private static final OkHttpClient BASE_CLIENT =
        new OkHttpClient.Builder().connectionPool(new ConnectionPool(32, 5, TimeUnit.MINUTES)).build();
    private static final TrustAllManager TRUST_ALL_MANAGER = new TrustAllManager();
    private static final HostnameVerifier TRUST_ALL_HOSTNAME_VERIFIER = (hostname, session) -> true;
    private static volatile SSLSocketFactory trustAllSslFactory;
    private static final String USER_AGENT_UPLOAD = "chinkUtils File Upload";
    private static final RequestBody EMPTY_BODY = RequestBody.create(null, new byte[0]);

    private final int connTimeout;
    private final int readTimeout;
    private final int writeTimeout;
    private final int callTimeout;
    private final HttpProxy httpProxy;
    private final OkHttpClient client;
    private final ConcurrentHashMap<String, OkHttpClient> sslClientCache = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<Timeout, OkHttpClient> timeoutClientCache = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<Timeout, OkHttpClient> trustAllTimeoutClientCache = new ConcurrentHashMap<>();
    private volatile OkHttpClient trustAllBaseClient;

    public ChinkOkHttpV3Utils() {
        this(10000, null);
    }

    public ChinkOkHttpV3Utils(HttpProxy httpProxy) {
        this(10000, httpProxy);
    }

    public ChinkOkHttpV3Utils(int connTimeout, HttpProxy httpProxy) {
        this(connTimeout, connTimeout, connTimeout, connTimeout + Timeout.CALL_TIMEOUT_OFFSET, httpProxy);
    }

    public ChinkOkHttpV3Utils(int connTimeout, int readTimeout, HttpProxy httpProxy) {
        this(connTimeout, readTimeout, readTimeout, connTimeout + readTimeout + Timeout.CALL_TIMEOUT_OFFSET, httpProxy);
    }

    public ChinkOkHttpV3Utils(int connTimeout, int readTimeout, int writeTimeout, HttpProxy httpProxy) {
        this(connTimeout, readTimeout, writeTimeout,
            connTimeout + readTimeout + writeTimeout + Timeout.CALL_TIMEOUT_OFFSET, httpProxy);
    }

    public ChinkOkHttpV3Utils(int connTimeout, int readTimeout, int writeTimeout, int callTimeout,
        HttpProxy httpProxy) {
        this.connTimeout = connTimeout;
        this.readTimeout = readTimeout;
        this.writeTimeout = writeTimeout;
        this.callTimeout = callTimeout;
        this.httpProxy = httpProxy;
        this.client = buildClient();
    }

    public HttpResponse get(String url) throws Exception {
        return get(url, null, Options.defaults());
    }

    public HttpResponse get(String url, Map<String, Object> query) throws Exception {
        return get(url, query, Options.defaults());
    }

    public HttpResponse get(String url, Options options) throws Exception {
        return get(url, null, options);
    }

    public HttpResponse get(String url, Map<String, Object> query, Options options) throws Exception {
        Options opts = orDefault(options);
        HttpUrl.Builder ub = Objects.requireNonNull(HttpUrl.parse(url)).newBuilder();
        if (query != null) {
            query.forEach((k, v) -> {
                if (k != null && v != null) {
                    ub.addQueryParameter(k, String.valueOf(v));
                }
            });
        }
        return execute(new Request.Builder().url(ub.build()).get(), opts);
    }

    public HttpResponse postForm(String url, Map<String, Object> form) throws Exception {
        return postForm(url, form, Options.defaults());
    }

    public HttpResponse postForm(String url, Options options) throws Exception {
        return postForm(url, null, options);
    }

    public HttpResponse postForm(String url, Map<String, Object> form, Options options) throws Exception {
        Options opts = orDefault(options);
        return execute(new Request.Builder().url(url).post(formBody(form, opts)), opts);
    }

    public HttpResponse postJson(String url, String json) throws Exception {
        return postJson(url, json, Options.defaults());
    }

    public HttpResponse postJson(String url, Options options) throws Exception {
        return postJson(url, null, options);
    }

    public HttpResponse postJson(String url, String json, Options options) throws Exception {
        Options opts = orDefault(options);
        return execute(new Request.Builder().url(url).post(rawBody(json, opts)), opts);
    }

    public HttpResponse post(String url, Options options) throws Exception {
        return post(url, null, options);
    }

    public HttpResponse post(String url, RequestBody body, Options options) throws Exception {
        Options opts = orDefault(options);
        return execute(new Request.Builder().url(url).post(body == null ? EMPTY_BODY : body), opts);
    }

    public HttpResponse putForm(String url, Map<String, Object> form) throws Exception {
        return putForm(url, form, Options.defaults());
    }

    public HttpResponse putForm(String url, Options options) throws Exception {
        return putForm(url, null, options);
    }

    public HttpResponse putForm(String url, Map<String, Object> form, Options options) throws Exception {
        Options opts = orDefault(options);
        return execute(new Request.Builder().url(url).put(formBody(form, opts)), opts);
    }

    public HttpResponse putJson(String url, String json) throws Exception {
        return putJson(url, json, Options.defaults());
    }

    public HttpResponse putJson(String url, Options options) throws Exception {
        return putJson(url, null, options);
    }

    public HttpResponse putJson(String url, String json, Options options) throws Exception {
        Options opts = orDefault(options);
        return execute(new Request.Builder().url(url).put(rawBody(json, opts)), opts);
    }

    public HttpResponse put(String url, Options options) throws Exception {
        return put(url, null, options);
    }

    public HttpResponse put(String url, RequestBody body, Options options) throws Exception {
        Options opts = orDefault(options);
        return execute(new Request.Builder().url(url).put(body == null ? EMPTY_BODY : body), opts);
    }

    public HttpResponse delete(String url) throws Exception {
        return delete(url, Options.defaults());
    }

    public HttpResponse delete(String url, Options options) throws Exception {
        Options opts = orDefault(options);
        return execute(new Request.Builder().url(url).delete(), opts);
    }

    public HttpResponse deleteForm(String url, Map<String, Object> form) throws Exception {
        return deleteForm(url, form, Options.defaults());
    }

    public HttpResponse deleteForm(String url, Options options) throws Exception {
        return deleteForm(url, null, options);
    }

    public HttpResponse deleteForm(String url, Map<String, Object> form, Options options) throws Exception {
        Options opts = orDefault(options);
        return execute(new Request.Builder().url(url).delete(formBody(form, opts)), opts);
    }

    public HttpResponse deleteJson(String url, String json) throws Exception {
        return deleteJson(url, json, Options.defaults());
    }

    public HttpResponse deleteJson(String url, Options options) throws Exception {
        return deleteJson(url, null, options);
    }

    public HttpResponse deleteJson(String url, String json, Options options) throws Exception {
        Options opts = orDefault(options);
        return execute(new Request.Builder().url(url).delete(rawBody(json, opts)), opts);
    }

    public HttpResponse delete(String url, RequestBody body, Options options) throws Exception {
        Options opts = orDefault(options);
        Request.Builder rb = new Request.Builder().url(url);
        return execute(body == null ? rb.delete() : rb.delete(body), opts);
    }

    public HttpResponse postWithSsl(String url, String json, String credentialPath, String password) throws Exception {
        return postWithSsl(url, json, credentialPath, password, Options.defaults());
    }

    public HttpResponse postWithSsl(String url, String json, String credentialPath, String password, Options options)
        throws Exception {
        Options opts = orDefault(options);
        OkHttpClient sslClient = withTimeout(getSslClient(credentialPath, password), opts.timeout);
        return executeWith(sslClient, new Request.Builder().url(url).post(rawBody(json, opts)), opts);
    }

    public HttpResponse upload(String url, File file, String field) throws Exception {
        return upload(url, file, field, file.getName(), Options.defaults());
    }

    public HttpResponse upload(String url, File file, String field, Options options) throws Exception {
        return upload(url, file, field, file.getName(), options);
    }

    public HttpResponse upload(String url, File file, String field, String fileName, Options options) throws Exception {
        Options opts = orDefault(options);
        MultipartBody body = multipart(opts)
            .addFormDataPart(field, fileName, RequestBody.create(ChinkHttpMediaType.APPLICATION_OCTET_STREAM, file))
            .build();
        return execute(new Request.Builder().url(url).post(body), opts);
    }

    public HttpResponse upload(String url, File[] files, String field) throws Exception {
        return upload(url, files, field, Options.defaults());
    }

    public HttpResponse upload(String url, File[] files, String field, Options options) throws Exception {
        Options opts = orDefault(options);
        MultipartBody.Builder b = multipart(opts);
        for (File f : files) {
            b.addFormDataPart(field, f.getName(), RequestBody.create(ChinkHttpMediaType.APPLICATION_OCTET_STREAM, f));
        }
        return execute(new Request.Builder().url(url).post(b.build()), opts);
    }

    public HttpResponse upload(String url, byte[] data, String field, String fileName) throws Exception {
        return upload(url, data, field, fileName, Options.defaults());
    }

    public HttpResponse upload(String url, byte[] data, String field, String fileName, Options options)
        throws Exception {
        Options opts = orDefault(options);
        MultipartBody body = multipart(opts)
            .addFormDataPart(field, fileName, RequestBody.create(ChinkHttpMediaType.APPLICATION_OCTET_STREAM, data))
            .build();
        return execute(new Request.Builder().url(url).post(body), opts);
    }

    public HttpResponse execute(Request.Builder rb, Options options) throws Exception {
        Options opts = orDefault(options);
        OkHttpClient base = opts.trustAll ? getTrustAllBaseClient() : client;
        return executeWith(withTimeout(base, opts.timeout), rb, opts);
    }

    public HttpResponse parseResponse(Response response, ResponseType responseType) throws IOException {
        if (response == null) {
            return new HttpResponse();
        }
        try (Response r = response) {
            HttpResponse result = new HttpResponse();
            result.getStatus().setCode(r.code());
            result.getStatus().setMessage(r.message());
            result.getStatus().setHeaders(r.headers());
            result.getStatus().setRequest(r.request());

            ResponseBody originalBody = r.body();
            byte[] bytes = originalBody == null ? new byte[0] : originalBody.bytes();
            MediaType contentType = originalBody == null ? null : originalBody.contentType();

            if (responseType == ResponseType.BYTES) {
                result.getResult().setBodyByte(bytes);
            } else {
                result.getResult().setBody(new String(bytes, StandardCharsets.UTF_8));
            }

            Response standIn = r.newBuilder().body(ResponseBody.create(contentType, bytes)).build();
            result.getStatus().setResponse(standIn);

            return result;
        }
    }

    public OkHttpClient getOkHttpClient() {
        return client;
    }

    public void clearSslCache() {
        sslClientCache.clear();
    }

    private HttpResponse executeWith(OkHttpClient targetClient, Request.Builder rb, Options opts) throws Exception {
        opts.headers.forEach(rb::addHeader);
        Request request = rb.build();
        if (opts.userAgent && request.header("User-Agent") == null) {
            request = request.newBuilder().header("User-Agent", USER_AGENT_UPLOAD).build();
        }
        return parseResponse(targetClient.newCall(request).execute(), opts.responseType);
    }

    private OkHttpClient withTimeout(OkHttpClient base, Timeout timeout) {
        if (timeout == null) {
            return base;
        }
        if (base == client) {
            return timeoutClientCache.computeIfAbsent(timeout,
                t -> client.newBuilder().connectTimeout(t.connectMs(), TimeUnit.MILLISECONDS)
                    .readTimeout(t.readMs(), TimeUnit.MILLISECONDS).writeTimeout(t.writeMs(), TimeUnit.MILLISECONDS)
                    .callTimeout(t.callMs(), TimeUnit.MILLISECONDS).build());
        }
        if (base == trustAllBaseClient) {
            return trustAllTimeoutClientCache.computeIfAbsent(timeout,
                t -> trustAllBaseClient.newBuilder().connectTimeout(t.connectMs(), TimeUnit.MILLISECONDS)
                    .readTimeout(t.readMs(), TimeUnit.MILLISECONDS).writeTimeout(t.writeMs(), TimeUnit.MILLISECONDS)
                    .callTimeout(t.callMs(), TimeUnit.MILLISECONDS).build());
        }
        return base.newBuilder().connectTimeout(timeout.connectMs(), TimeUnit.MILLISECONDS)
            .readTimeout(timeout.readMs(), TimeUnit.MILLISECONDS).writeTimeout(timeout.writeMs(), TimeUnit.MILLISECONDS)
            .callTimeout(timeout.callMs(), TimeUnit.MILLISECONDS).build();
    }

    private static RequestBody formBody(Map<String, Object> form, Options opts) {
        FormBody.Builder b = StrUtil.isBlank(opts.charset) ? new FormBody.Builder()
            : new FormBody.Builder(Charset.forName(opts.charset));
        if (form != null) {
            form.forEach((k, v) -> {
                if (v != null) {
                    b.add(k, Convert.toStr(v));
                }
            });
        }
        return b.build();
    }

    private static RequestBody rawBody(String content, Options opts) {
        MediaType mt = opts.mediaType != null ? opts.mediaType : ChinkHttpMediaType.APPLICATION_JSON;
        return RequestBody.create(mt, StrUtil.nullToEmpty(content));
    }

    private static MultipartBody.Builder multipart(Options opts) {
        MultipartBody.Builder b = new MultipartBody.Builder().setType(MultipartBody.FORM);
        opts.uploadParam.forEach(b::addFormDataPart);
        return b;
    }

    private static Options orDefault(Options options) {
        return options == null ? Options.defaults() : options;
    }

    private OkHttpClient buildClient() {
        OkHttpClient.Builder builder = BASE_CLIENT.newBuilder().connectTimeout(connTimeout, TimeUnit.MILLISECONDS)
            .readTimeout(readTimeout, TimeUnit.MILLISECONDS).writeTimeout(writeTimeout, TimeUnit.MILLISECONDS)
            .callTimeout(callTimeout, TimeUnit.MILLISECONDS).retryOnConnectionFailure(true);
        applyProxy(builder);
        return builder.build();
    }

    private OkHttpClient buildTrustAllClient() {
        OkHttpClient.Builder builder = BASE_CLIENT.newBuilder().connectTimeout(connTimeout, TimeUnit.MILLISECONDS)
            .readTimeout(readTimeout, TimeUnit.MILLISECONDS).writeTimeout(writeTimeout, TimeUnit.MILLISECONDS)
            .callTimeout(callTimeout, TimeUnit.MILLISECONDS).retryOnConnectionFailure(true)
            .sslSocketFactory(initTrustAllFactory(), TRUST_ALL_MANAGER).hostnameVerifier(TRUST_ALL_HOSTNAME_VERIFIER);
        applyProxy(builder);
        return builder.build();
    }

    private OkHttpClient getTrustAllBaseClient() {
        if (trustAllBaseClient == null) {
            synchronized (this) {
                if (trustAllBaseClient == null) {
                    trustAllBaseClient = buildTrustAllClient();
                }
            }
        }
        return trustAllBaseClient;
    }

    private void applyProxy(OkHttpClient.Builder builder) {
        if (httpProxy == null) {
            return;
        }
        InetSocketAddress address;
        try {
            address = new InetSocketAddress(InetAddress.getByName(httpProxy.getHostName()), httpProxy.getPort());
        } catch (UnknownHostException e) {
            throw new IllegalStateException("Cannot resolve proxy host: " + httpProxy.getHostName(), e);
        }
        builder.proxy(new Proxy(Proxy.Type.HTTP, address));
        if (httpProxy.getUserName() != null && !httpProxy.getUserName().isEmpty()) {
            builder.proxyAuthenticator((route, response) -> response.request().newBuilder()
                .header("Proxy-Authorization", Credentials.basic(httpProxy.getUserName(), httpProxy.getPassword()))
                .build());
        }
    }

    private static SSLSocketFactory initTrustAllFactory() {
        if (trustAllSslFactory == null) {
            synchronized (ChinkOkHttpV3Utils.class) {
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

    private OkHttpClient getSslClient(String credentialPath, String password) throws Exception {
        String key = credentialPath + "|" + Integer.toHexString(Objects.hashCode(password));
        return sslClientCache.computeIfAbsent(key, k -> {
            try {
                return buildSslClient(credentialPath, password);
            } catch (Exception e) {
                throw new IllegalStateException("Failed to init SSL client for " + credentialPath, e);
            }
        });
    }

    private OkHttpClient buildSslClient(String credentialPath, String password) throws Exception {
        OkHttpClient.Builder builder = BASE_CLIENT.newBuilder().connectTimeout(connTimeout, TimeUnit.MILLISECONDS)
            .readTimeout(readTimeout, TimeUnit.MILLISECONDS).writeTimeout(writeTimeout, TimeUnit.MILLISECONDS)
            .callTimeout(callTimeout, TimeUnit.MILLISECONDS)
            .sslSocketFactory(Objects.requireNonNull(socketFactory(credentialPath, password)), x509TrustManager())
            .retryOnConnectionFailure(true).hostnameVerifier((hostname, session) -> true);
        applyProxy(builder);
        return builder.build();
    }

    private static SSLSocketFactory socketFactory(String credentialPath, String password) throws Exception {
        KeyStore keyStore = KeyStore.getInstance("PKCS12");
        try (FileInputStream in = new FileInputStream(credentialPath)) {
            keyStore.load(in, password.toCharArray());
        }
        return SSLContexts.custom().loadKeyMaterial(keyStore, password.toCharArray()).build().getSocketFactory();
    }

    private static X509TrustManager x509TrustManager() throws NoSuchAlgorithmException, KeyStoreException {
        TrustManagerFactory tmf = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        tmf.init((KeyStore)null);
        TrustManager[] tms = tmf.getTrustManagers();
        if (tms.length != 1 || !(tms[0] instanceof X509TrustManager)) {
            throw new IllegalStateException("Unexpected default trust managers: " + Arrays.toString(tms));
        }
        return (X509TrustManager)tms[0];
    }

    public enum ResponseType {
        STRING, BYTES
    }

    public static final class Options {
        private final Map<String, String> headers;
        private final Map<String, String> uploadParam;
        private final MediaType mediaType;
        private final String charset;
        private final Timeout timeout;
        private final ResponseType responseType;
        private final boolean userAgent;
        private final boolean trustAll;

        private Options(Builder b) {
            this.headers = Collections.unmodifiableMap(new LinkedHashMap<>(b.headers));
            this.uploadParam = Collections.unmodifiableMap(new LinkedHashMap<>(b.uploadParam));
            this.mediaType = b.mediaType;
            this.charset = b.charset;
            this.timeout = b.timeout;
            this.responseType = b.responseType;
            this.userAgent = b.userAgent;
            this.trustAll = b.trustAll;
        }

        public static Options defaults() {
            return builder().build();
        }

        public static Builder builder() {
            return new Builder();
        }

        public Builder toBuilder() {
            Builder b = new Builder();
            b.headers.putAll(headers);
            b.uploadParam.putAll(uploadParam);
            b.mediaType = mediaType;
            b.charset = charset;
            b.timeout = timeout;
            b.responseType = responseType;
            b.userAgent = userAgent;
            b.trustAll = trustAll;
            return b;
        }

        public static final class Builder {
            private final Map<String, String> headers = new LinkedHashMap<>();
            private final Map<String, String> uploadParam = new LinkedHashMap<>();
            private MediaType mediaType;
            private String charset;
            private Timeout timeout;
            private ResponseType responseType = ResponseType.STRING;
            private boolean userAgent = false;
            private boolean trustAll = false;

            public Builder header(String name, String value) {
                headers.put(name, value);
                return this;
            }

            public Builder headers(Map<String, String> values) {
                if (values != null) {
                    headers.putAll(values);
                }
                return this;
            }

            public Builder uploadParam(String name, String value) {
                uploadParam.put(name, value);
                return this;
            }

            public Builder uploadParams(Map<String, String> values) {
                if (values != null) {
                    uploadParam.putAll(values);
                }
                return this;
            }

            public Builder mediaType(MediaType mediaType) {
                this.mediaType = mediaType;
                return this;
            }

            public Builder charset(String charset) {
                this.charset = charset;
                return this;
            }

            public Builder timeout(Timeout timeout) {
                this.timeout = timeout;
                return this;
            }

            public Builder responseType(ResponseType responseType) {
                this.responseType = responseType;
                return this;
            }

            public Builder userAgent(boolean userAgent) {
                this.userAgent = userAgent;
                return this;
            }

            public Builder trustAll(boolean trustAll) {
                this.trustAll = trustAll;
                return this;
            }

            public Options build() {
                return new Options(this);
            }
        }
    }
}