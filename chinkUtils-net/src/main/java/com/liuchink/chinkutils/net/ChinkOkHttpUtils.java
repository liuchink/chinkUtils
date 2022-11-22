package com.liuchink.chinkutils.net;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.UnknownHostException;
import java.security.*;
import java.security.cert.CertificateException;
import java.util.Map;
import java.util.Objects;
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
import okhttp3.*;

/**
 * http请求工具类
 *
 * @author liugang
 * @since 2020/10/27 16:08 2020/10/27 16:08
 */
@Slf4j
public class ChinkOkHttpUtils {
	private static final int CONN_TIMEOUT = 30000;
	private static final int READ_TIMEOUT = 60000;
	private static final int WRITE_TIMEOUT = 60000;
	private static final OkHttpClient OK_HTTP_CLIENT = new OkHttpClient();

	private ChinkOkHttpUtils() {

	}

	/**
	 *
	 * doHttpGet
	 *
	 * @param url
	 *            url
	 * @param head
	 *            head
	 * @param params
	 *            params
	 * @param timeOut
	 *            timeOut
	 *
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2022/11/21 16:50
	 */
	public static HttpResponse doHttpGet(String url, Map<String, String> params,
			int timeOut, Map<String, String> head)
			throws NoSuchAlgorithmException, IOException,
			KeyManagementException {
		Response response = sendGetRequest(url, params, timeOut, head);
		return responseResult(response);
	}

	/**
	 *
	 * doHttpGet
	 *
	 * @param url
	 *            url
	 * @param params
	 *            params
	 * @param timeOut
	 *            timeOut
	 *
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2022/11/21 16:50
	 */
	public static HttpResponse doHttpGet(String url, Map<String, String> params,
			int timeOut) throws NoSuchAlgorithmException, IOException,
			KeyManagementException {
		Response response = sendGetRequest(url, params, timeOut, null);
		return responseResult(response);
	}

	/**
	 *
	 * doHttpGet
	 *
	 * @param url
	 *            url
	 * @param params
	 *            params
	 *
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2022/11/21 16:50
	 */
	public static HttpResponse doHttpGet(String url, Map<String, String> params)
			throws NoSuchAlgorithmException, IOException,
			KeyManagementException {
		Response response = sendGetRequest(url, params, CONN_TIMEOUT, null);
		return responseResult(response);
	}

	/**
	 *
	 * doHttpGet
	 *
	 * @param url
	 *            url
	 *
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2022/11/21 16:50
	 */
	public static HttpResponse doHttpGet(String url)
			throws NoSuchAlgorithmException, IOException,
			KeyManagementException {
		Response response = sendGetRequest(url, null, CONN_TIMEOUT, null);
		return responseResult(response);
	}

	/**
	 *
	 * doHttpGet
	 *
	 * @param url
	 *            url
	 * @param head
	 *            head
	 * @param timeOut
	 *            timeOut
	 *
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2022/11/21 16:50
	 */
	public static HttpResponse doHttpGet(String url, int timeOut,
			Map<String, String> head) throws NoSuchAlgorithmException,
			IOException, KeyManagementException {
		Response response = sendGetRequest(url, null, timeOut, head);
		return responseResult(response);
	}

	/**
	 *
	 * doHttpGet
	 *
	 * @param url
	 *            url
	 * @param head
	 *            head
	 * @param params
	 *            params
	 *
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2022/11/21 16:50
	 */
	public static HttpResponse doHttpGet(String url, Map<String, String> params,
			Map<String, String> head) throws NoSuchAlgorithmException,
			IOException, KeyManagementException {
		Response response = sendGetRequest(url, params, CONN_TIMEOUT, head);
		return responseResult(response);
	}

	/**
	 * 发送请求
	 *
	 * @param head
	 *            head
	 * @param params
	 *            params
	 * @param timeOut
	 *            timeOut
	 * @param url
	 *            url
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return okhttp3.Response
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	private static Response sendGetRequest(String url,
			Map<String, String> params, int timeOut, Map<String, String> head)
			throws NoSuchAlgorithmException, KeyManagementException,
			IOException {
		OkHttpClient client = initOkHttpClient(timeOut, null);
		StringBuilder urlStr = new StringBuilder();
		if (params != null) {
			urlStr.append(url).append("?");
			for (Map.Entry<String, String> entry : params.entrySet()) {
				urlStr.append(entry.getKey()).append("=")
						.append(entry.getValue()).append("&");
			}
			url = StringUtils.substring(urlStr.toString(), 0,
					urlStr.toString().length() - 1);
		}
		Request.Builder requestBuilder = new Request.Builder();
		if (head != null) {
			for (Map.Entry<String, String> stringEntry : head.entrySet()) {
				requestBuilder.addHeader(stringEntry.getKey(),
						stringEntry.getValue());
			}
		}
		Request request = requestBuilder.url(url).build();
		return client.newCall(request).execute();
	}

	/**
	 *
	 * doHttpGet
	 *
	 * @param url
	 *            url
	 * @param head
	 *            head
	 * @param params
	 *            params
	 * @param timeOut
	 *            timeOut
	 *
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2022/11/21 16:50
	 */
	public static HttpResponse doHttpGetProxy(String url,
			Map<String, String> params, int timeOut, Map<String, String> head,
			HttpProxy httpProxy) throws NoSuchAlgorithmException, IOException,
			KeyManagementException {
		Response response = sendGetRequestProxy(url, params, timeOut, head,
				httpProxy);
		return responseResult(response);
	}

	/**
	 *
	 * doHttpGet
	 *
	 * @param url
	 *            url
	 * @param params
	 *            params
	 * @param timeOut
	 *            timeOut
	 *
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2022/11/21 16:50
	 */
	public static HttpResponse doHttpGetProxy(String url,
			Map<String, String> params, int timeOut, HttpProxy httpProxy)
			throws NoSuchAlgorithmException, IOException,
			KeyManagementException {
		Response response = sendGetRequestProxy(url, params, timeOut, null,
				httpProxy);
		return responseResult(response);
	}

	/**
	 *
	 * doHttpGet
	 *
	 * @param url
	 *            url
	 * @param params
	 *            params
	 *
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2022/11/21 16:50
	 */
	public static HttpResponse doHttpGetProxy(String url,
			Map<String, String> params, HttpProxy httpProxy)
			throws NoSuchAlgorithmException, IOException,
			KeyManagementException {
		Response response = sendGetRequestProxy(url, params, CONN_TIMEOUT, null,
				httpProxy);
		return responseResult(response);
	}

	/**
	 *
	 * doHttpGet
	 *
	 * @param url
	 *            url
	 *
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2022/11/21 16:50
	 */
	public static HttpResponse doHttpGetProxy(String url, HttpProxy httpProxy)
			throws NoSuchAlgorithmException, IOException,
			KeyManagementException {
		Response response = sendGetRequestProxy(url, null, CONN_TIMEOUT, null,
				httpProxy);
		return responseResult(response);
	}

	/**
	 *
	 * doHttpGet
	 *
	 * @param url
	 *            url
	 * @param head
	 *            head
	 * @param timeOut
	 *            timeOut
	 *
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2022/11/21 16:50
	 */
	public static HttpResponse doHttpGetProxy(String url, int timeOut,
			Map<String, String> head, HttpProxy httpProxy)
			throws NoSuchAlgorithmException, IOException,
			KeyManagementException {
		Response response = sendGetRequestProxy(url, null, timeOut, head,
				httpProxy);
		return responseResult(response);
	}

	/**
	 *
	 * doHttpGet
	 *
	 * @param url
	 *            url
	 * @param head
	 *            head
	 * @param params
	 *            params
	 *
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2022/11/21 16:50
	 */
	public static HttpResponse doHttpGetProxy(String url,
			Map<String, String> params, Map<String, String> head,
			HttpProxy httpProxy) throws NoSuchAlgorithmException, IOException,
			KeyManagementException {
		Response response = sendGetRequestProxy(url, params, CONN_TIMEOUT, head,
				httpProxy);
		return responseResult(response);
	}

	/**
	 * 发送请求
	 *
	 * @param head
	 *            head
	 * @param params
	 *            params
	 * @param timeOut
	 *            timeOut
	 * @param url
	 *            url
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return okhttp3.Response
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	private static Response sendGetRequestProxy(String url,
			Map<String, String> params, int timeOut, Map<String, String> head,
			HttpProxy httpProxy) throws NoSuchAlgorithmException,
			KeyManagementException, IOException {
		OkHttpClient client = initOkHttpClient(timeOut, httpProxy);
		StringBuilder urlStr = new StringBuilder();
		if (params != null) {
			urlStr.append(url).append("?");
			for (Map.Entry<String, String> entry : params.entrySet()) {
				urlStr.append(entry.getKey()).append("=")
						.append(entry.getValue()).append("&");
			}
			url = StringUtils.substring(urlStr.toString(), 0,
					urlStr.toString().length() - 1);
		}
		Request.Builder requestBuilder = new Request.Builder();
		if (head != null) {
			for (Map.Entry<String, String> stringEntry : head.entrySet()) {
				requestBuilder.addHeader(stringEntry.getKey(),
						stringEntry.getValue());
			}
		}
		Request request = requestBuilder.url(url).build();
		return client.newCall(request).execute();
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param head
	 *            head
	 * @param timeOut
	 *            timeOut
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPost(String url,
			Map<String, String> postBody, int timeOut, Map<String, String> head)
			throws IOException, KeyManagementException,
			NoSuchAlgorithmException {
		Response response = sendPostRequest(url, postBody, timeOut, head);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPost(String url,
			Map<String, String> postBody) throws IOException,
			KeyManagementException, NoSuchAlgorithmException {
		Response response = sendPostRequest(url, postBody, CONN_TIMEOUT, null);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param timeOut
	 *            timeOut
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPost(String url,
			Map<String, String> postBody, int timeOut) throws IOException,
			KeyManagementException, NoSuchAlgorithmException {
		Response response = sendPostRequest(url, postBody, timeOut, null);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param head
	 *            head
	 * @param timeOut
	 *            timeOut
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPost(String url, int timeOut,
			Map<String, String> head) throws IOException,
			KeyManagementException, NoSuchAlgorithmException {
		Response response = sendPostRequest(url, null, timeOut, head);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param head
	 *            head
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPost(String url,
			Map<String, String> postBody, Map<String, String> head)
			throws IOException, KeyManagementException,
			NoSuchAlgorithmException {
		Response response = sendPostRequest(url, postBody, CONN_TIMEOUT, head);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPost(String url) throws IOException,
			KeyManagementException, NoSuchAlgorithmException {
		Response response = sendPostRequest(url, null, CONN_TIMEOUT, null);
		return responseResult(response);
	}

	/**
	 * 发送请求
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param timeOut
	 *            timeOut
	 * @param head
	 *            head
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return okhttp3.Response
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	private static Response sendPostRequest(String url,
			Map<String, String> postBody, int timeOut, Map<String, String> head)
			throws NoSuchAlgorithmException, KeyManagementException,
			IOException {
		OkHttpClient client = initOkHttpClient(timeOut, null);
		FormBody.Builder builder = new FormBody.Builder();
		if (postBody != null) {
			for (Map.Entry<String, String> entry : postBody.entrySet()) {
				if (entry.getValue() != null) {
					builder.add(entry.getKey(), entry.getValue());
				}
			}
		}
		Request.Builder requestBuilder = new Request.Builder();
		if (head != null) {
			for (Map.Entry<String, String> stringEntry : head.entrySet()) {
				requestBuilder.addHeader(stringEntry.getKey(),
						stringEntry.getValue());
			}
		}
		Request request = requestBuilder.url(url).post(builder.build()).build();
		return client.newCall(request).execute();
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param head
	 *            head
	 * @param timeOut
	 *            timeOut
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPostProxy(String url,
			Map<String, String> postBody, int timeOut, Map<String, String> head,
			HttpProxy httpProxy) throws IOException, KeyManagementException,
			NoSuchAlgorithmException {
		Response response = sendPostRequestProxy(url, postBody, timeOut, head,
				httpProxy);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPostProxy(String url,
			Map<String, String> postBody, HttpProxy httpProxy)
			throws IOException, KeyManagementException,
			NoSuchAlgorithmException {
		Response response = sendPostRequestProxy(url, postBody, CONN_TIMEOUT,
				null, httpProxy);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param timeOut
	 *            timeOut
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPostProxy(String url,
			Map<String, String> postBody, int timeOut, HttpProxy httpProxy)
			throws IOException, KeyManagementException,
			NoSuchAlgorithmException {
		Response response = sendPostRequestProxy(url, postBody, timeOut, null,
				httpProxy);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param head
	 *            head
	 * @param timeOut
	 *            timeOut
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPostProxy(String url, int timeOut,
			Map<String, String> head, HttpProxy httpProxy) throws IOException,
			KeyManagementException, NoSuchAlgorithmException {
		Response response = sendPostRequestProxy(url, null, timeOut, head,
				httpProxy);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param head
	 *            head
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPostProxy(String url,
			Map<String, String> postBody, Map<String, String> head,
			HttpProxy httpProxy) throws IOException, KeyManagementException,
			NoSuchAlgorithmException {
		Response response = sendPostRequestProxy(url, postBody, CONN_TIMEOUT,
				head, httpProxy);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPostProxy(String url, HttpProxy httpProxy)
			throws IOException, KeyManagementException,
			NoSuchAlgorithmException {
		Response response = sendPostRequestProxy(url, null, CONN_TIMEOUT, null,
				httpProxy);
		return responseResult(response);
	}

	/**
	 * 发送请求
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param timeOut
	 *            timeOut
	 * @param head
	 *            head
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return okhttp3.Response
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	private static Response sendPostRequestProxy(String url,
			Map<String, String> postBody, int timeOut, Map<String, String> head,
			HttpProxy httpProxy) throws NoSuchAlgorithmException,
			KeyManagementException, IOException {
		OkHttpClient client = initOkHttpClient(timeOut, httpProxy);
		FormBody.Builder builder = new FormBody.Builder();
		if (postBody != null) {
			for (Map.Entry<String, String> entry : postBody.entrySet()) {
				if (entry.getValue() != null) {
					builder.add(entry.getKey(), entry.getValue());
				}
			}
		}
		Request.Builder requestBuilder = new Request.Builder();
		if (head != null) {
			for (Map.Entry<String, String> stringEntry : head.entrySet()) {
				requestBuilder.addHeader(stringEntry.getKey(),
						stringEntry.getValue());
			}
		}
		Request request = requestBuilder.url(url).post(builder.build()).build();
		return client.newCall(request).execute();
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPost(String url, String postBody,
			MediaType mediaType) throws IOException, KeyManagementException,
			NoSuchAlgorithmException {
		Response response = sendPostRequest(url, postBody, CONN_TIMEOUT,
				mediaType, null);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param timeOut
	 *            timeOut
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPost(String url, String postBody,
			int timeOut, MediaType mediaType) throws IOException,
			KeyManagementException, NoSuchAlgorithmException {
		Response response = sendPostRequest(url, postBody, timeOut, mediaType,
				null);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param head
	 *            head
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPost(String url, String postBody,
			MediaType mediaType, Map<String, String> head) throws IOException,
			KeyManagementException, NoSuchAlgorithmException {
		Response response = sendPostRequest(url, postBody, CONN_TIMEOUT,
				mediaType, head);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param head
	 *            head
	 * @param timeOut
	 *            timeOut
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPost(String url, String postBody,
			int timeOut, MediaType mediaType, Map<String, String> head)
			throws IOException, KeyManagementException,
			NoSuchAlgorithmException {
		Response response = sendPostRequest(url, postBody, timeOut, mediaType,
				head);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param head
	 *            head
	 * @param timeOut
	 *            timeOut
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPost(String url, String postBody,
			int timeOut, Map<String, String> head) throws IOException,
			KeyManagementException, NoSuchAlgorithmException {
		Response response = sendPostRequest(url, postBody, timeOut,
				ChinkHttpMediaType.APPLICATION_JSON, head);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPost(String url, String postBody)
			throws IOException, KeyManagementException,
			NoSuchAlgorithmException {
		Response response = sendPostRequest(url, postBody, CONN_TIMEOUT,
				ChinkHttpMediaType.APPLICATION_JSON, null);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param timeOut
	 *            timeOut
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPost(String url, String postBody,
			int timeOut) throws IOException, KeyManagementException,
			NoSuchAlgorithmException {
		Response response = sendPostRequest(url, postBody, timeOut,
				ChinkHttpMediaType.APPLICATION_JSON, null);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param head
	 *            head
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPost(String url, String postBody,
			Map<String, String> head) throws IOException,
			KeyManagementException, NoSuchAlgorithmException {
		Response response = sendPostRequest(url, postBody, CONN_TIMEOUT,
				ChinkHttpMediaType.APPLICATION_JSON, head);
		return responseResult(response);
	}

	/**
	 * 以POST方式请求URL地址
	 *
	 * @param url
	 *            url
	 * @param timeOut
	 *            timeOut
	 * @param postBody
	 *            postBody
	 * @param head
	 *            head
	 * @param mediaType
	 *            mediaType
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPostReturnBodyByte(String url,
			String postBody, int timeOut, MediaType mediaType,
			Map<String, String> head) throws IOException,
			NoSuchAlgorithmException, KeyManagementException {
		Response response = sendPostRequest(url, postBody, timeOut, mediaType,
				head);
		return responseResultByByte(response);
	}

	/**
	 * 以POST方式请求URL地址
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPostReturnBodyByte(String url,
			String postBody) throws IOException, NoSuchAlgorithmException,
			KeyManagementException {
		Response response = sendPostRequest(url, postBody, CONN_TIMEOUT,
				ChinkHttpMediaType.APPLICATION_JSON, null);
		return responseResultByByte(response);
	}

	/**
	 * 以POST方式请求URL地址
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param credentialPath
	 *            credentialPath
	 * @param password
	 *            password
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @throws UnrecoverableKeyException
	 *             UnrecoverableKeyException
	 * @throws CertificateException
	 *             CertificateException
	 * @throws KeyStoreException
	 *             KeyStoreException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPostWithSsl(String url, String postBody,
			String credentialPath, String password)
			throws IOException, UnrecoverableKeyException, CertificateException,
			NoSuchAlgorithmException, KeyStoreException,
			KeyManagementException {
		Response response = sendPostRequestWithSsl(url, postBody, CONN_TIMEOUT,
				ChinkHttpMediaType.APPLICATION_JSON, null, credentialPath,
				password);
		return responseResult(response);
	}

	/**
	 * 发送请求
	 *
	 * @param url
	 *            url
	 * @param head
	 *            head
	 * @param mediaType
	 *            mediaType
	 * @param postBody
	 *            postBody
	 * @param timeOut
	 *            timeOut
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return okhttp3.Response
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	private static Response sendPostRequest(String url, String postBody,
			int timeOut, MediaType mediaType, Map<String, String> head)
			throws NoSuchAlgorithmException, KeyManagementException,
			IOException {
		OkHttpClient client = initOkHttpClient(timeOut, null);
		Request.Builder requestBuild = new Request.Builder();
		if (head != null) {
			for (Map.Entry<String, String> stringEntry : head.entrySet()) {
				requestBuild.addHeader(stringEntry.getKey(),
						stringEntry.getValue());
			}
		}
		postBody = StringUtils.defaultString(postBody, "");
		Request request = requestBuild.url(url)
				.post(RequestBody.create(mediaType, postBody)).build();
		return client.newCall(request).execute();
	}

	/**
	 * 发送请求
	 *
	 * @param url
	 *            url
	 * @param head
	 *            head
	 * @param mediaType
	 *            mediaType
	 * @param postBody
	 *            postBody
	 * @param timeOut
	 *            timeOut
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return okhttp3.Response
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	private static Response sendPostRequestWithSsl(String url, String postBody,
			int timeOut, MediaType mediaType, Map<String, String> head,
			String credentialPath, String password)
			throws NoSuchAlgorithmException, KeyManagementException,
			IOException, UnrecoverableKeyException, CertificateException,
			KeyStoreException {
		OkHttpClient client = initOkHttpClientWithSsl(timeOut, credentialPath,
				password, null);
		Request.Builder requestBuild = new Request.Builder();
		if (head != null) {
			for (Map.Entry<String, String> stringEntry : head.entrySet()) {
				requestBuild.addHeader(stringEntry.getKey(),
						stringEntry.getValue());
			}
		}
		postBody = StringUtils.defaultString(postBody, "");
		Request request = requestBuild.url(url)
				.post(RequestBody.create(mediaType, postBody)).build();
		return client.newCall(request).execute();
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPostProxy(String url, String postBody,
			MediaType mediaType, HttpProxy httpProxy) throws IOException,
			KeyManagementException, NoSuchAlgorithmException {
		Response response = sendPostRequestProxy(url, postBody, CONN_TIMEOUT,
				mediaType, null, httpProxy);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param timeOut
	 *            timeOut
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPostProxy(String url, String postBody,
			int timeOut, MediaType mediaType, HttpProxy httpProxy)
			throws IOException, KeyManagementException,
			NoSuchAlgorithmException {
		Response response = sendPostRequestProxy(url, postBody, timeOut,
				mediaType, null, httpProxy);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param head
	 *            head
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPostProxy(String url, String postBody,
			MediaType mediaType, Map<String, String> head, HttpProxy httpProxy)
			throws IOException, KeyManagementException,
			NoSuchAlgorithmException {
		Response response = sendPostRequestProxy(url, postBody, CONN_TIMEOUT,
				mediaType, head, httpProxy);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param head
	 *            head
	 * @param timeOut
	 *            timeOut
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPostProxy(String url, String postBody,
			int timeOut, MediaType mediaType, Map<String, String> head,
			HttpProxy httpProxy) throws IOException, KeyManagementException,
			NoSuchAlgorithmException {
		Response response = sendPostRequestProxy(url, postBody, timeOut,
				mediaType, head, httpProxy);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param head
	 *            head
	 * @param timeOut
	 *            timeOut
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPostProxy(String url, String postBody,
			int timeOut, Map<String, String> head, HttpProxy httpProxy)
			throws IOException, KeyManagementException,
			NoSuchAlgorithmException {
		Response response = sendPostRequestProxy(url, postBody, timeOut,
				ChinkHttpMediaType.APPLICATION_JSON, head, httpProxy);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPostProxy(String url, String postBody,
			HttpProxy httpProxy) throws IOException, KeyManagementException,
			NoSuchAlgorithmException {
		Response response = sendPostRequestProxy(url, postBody, CONN_TIMEOUT,
				ChinkHttpMediaType.APPLICATION_JSON, null, httpProxy);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param timeOut
	 *            timeOut
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPostProxy(String url, String postBody,
			int timeOut, HttpProxy httpProxy) throws IOException,
			KeyManagementException, NoSuchAlgorithmException {
		Response response = sendPostRequestProxy(url, postBody, timeOut,
				ChinkHttpMediaType.APPLICATION_JSON, null, httpProxy);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param head
	 *            head
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPostProxy(String url, String postBody,
			Map<String, String> head, HttpProxy httpProxy) throws IOException,
			KeyManagementException, NoSuchAlgorithmException {
		Response response = sendPostRequestProxy(url, postBody, CONN_TIMEOUT,
				ChinkHttpMediaType.APPLICATION_JSON, head, httpProxy);
		return responseResult(response);
	}

	/**
	 * 以POST方式请求URL地址
	 *
	 * @param url
	 *            url
	 * @param timeOut
	 *            timeOut
	 * @param postBody
	 *            postBody
	 * @param head
	 *            head
	 * @param mediaType
	 *            mediaType
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPostReturnBodyByteProxy(String url,
			String postBody, int timeOut, MediaType mediaType,
			Map<String, String> head, HttpProxy httpProxy) throws IOException,
			NoSuchAlgorithmException, KeyManagementException {
		Response response = sendPostRequestProxy(url, postBody, timeOut,
				mediaType, head, httpProxy);
		return responseResultByByte(response);
	}

	/**
	 * 以POST方式请求URL地址
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param credentialPath
	 *            credentialPath
	 * @param password
	 *            password
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @throws UnrecoverableKeyException
	 *             UnrecoverableKeyException
	 * @throws CertificateException
	 *             CertificateException
	 * @throws KeyStoreException
	 *             KeyStoreException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPostWithSslProxy(String url,
			String postBody, String credentialPath, String password,
			HttpProxy httpProxy) throws IOException, UnrecoverableKeyException,
			CertificateException, NoSuchAlgorithmException, KeyStoreException,
			KeyManagementException {
		Response response = sendPostRequestWithSslProxy(url, postBody,
				CONN_TIMEOUT, ChinkHttpMediaType.APPLICATION_JSON, null,
				credentialPath, password, httpProxy);
		return responseResult(response);
	}

	/**
	 * 发送请求
	 *
	 * @param url
	 *            url
	 * @param head
	 *            head
	 * @param mediaType
	 *            mediaType
	 * @param postBody
	 *            postBody
	 * @param timeOut
	 *            timeOut
	 * @return okhttp3.Response
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	private static Response sendPostRequestProxy(String url, String postBody,
			int timeOut, MediaType mediaType, Map<String, String> head,
			HttpProxy httpProxy) throws NoSuchAlgorithmException,
			KeyManagementException, IOException {
		OkHttpClient client = initOkHttpClient(timeOut, httpProxy);
		Request.Builder requestBuild = new Request.Builder();
		if (head != null) {
			for (Map.Entry<String, String> stringEntry : head.entrySet()) {
				requestBuild.addHeader(stringEntry.getKey(),
						stringEntry.getValue());
			}
		}
		postBody = StringUtils.defaultString(postBody, "");
		Request request = requestBuild.url(url)
				.post(RequestBody.create(mediaType, postBody)).build();
		return client.newCall(request).execute();
	}

	/**
	 * 发送请求
	 *
	 * @param url
	 *            url
	 * @param head
	 *            head
	 * @param mediaType
	 *            mediaType
	 * @param postBody
	 *            postBody
	 * @param timeOut
	 *            timeOut
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return okhttp3.Response
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	private static Response sendPostRequestWithSslProxy(String url,
			String postBody, int timeOut, MediaType mediaType,
			Map<String, String> head, String credentialPath, String password,
			HttpProxy httpProxy) throws NoSuchAlgorithmException,
			KeyManagementException, IOException, UnrecoverableKeyException,
			CertificateException, KeyStoreException {
		OkHttpClient client = initOkHttpClientWithSsl(timeOut, credentialPath,
				password, httpProxy);
		Request.Builder requestBuild = new Request.Builder();
		if (head != null) {
			for (Map.Entry<String, String> stringEntry : head.entrySet()) {
				requestBuild.addHeader(stringEntry.getKey(),
						stringEntry.getValue());
			}
		}
		postBody = StringUtils.defaultString(postBody, "");
		Request request = requestBuild.url(url)
				.post(RequestBody.create(mediaType, postBody)).build();
		return client.newCall(request).execute();
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param head
	 *            head
	 * @param timeOut
	 *            timeOut
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpDelete(String url,
			Map<String, String> postBody, int timeOut, Map<String, String> head)
			throws IOException, KeyManagementException,
			NoSuchAlgorithmException {
		Response response = sendDeleteRequest(url, postBody, timeOut, head);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpDelete(String url,
			Map<String, String> postBody) throws IOException,
			KeyManagementException, NoSuchAlgorithmException {
		Response response = sendDeleteRequest(url, postBody, CONN_TIMEOUT,
				null);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param timeOut
	 *            timeOut
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpDelete(String url,
			Map<String, String> postBody, int timeOut) throws IOException,
			KeyManagementException, NoSuchAlgorithmException {
		Response response = sendDeleteRequest(url, postBody, timeOut, null);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param head
	 *            head
	 * @param timeOut
	 *            timeOut
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpDelete(String url, int timeOut,
			Map<String, String> head) throws IOException,
			KeyManagementException, NoSuchAlgorithmException {
		Response response = sendDeleteRequest(url, null, timeOut, head);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param head
	 *            head
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpDelete(String url,
			Map<String, String> postBody, Map<String, String> head)
			throws IOException, KeyManagementException,
			NoSuchAlgorithmException {
		Response response = sendDeleteRequest(url, postBody, CONN_TIMEOUT,
				head);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpDelete(String url) throws IOException,
			KeyManagementException, NoSuchAlgorithmException {
		Response response = sendDeleteRequest(url, null, CONN_TIMEOUT, null);
		return responseResult(response);
	}

	/**
	 * 发送请求
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param timeOut
	 *            timeOut
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return okhttp3.Response
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	private static Response sendDeleteRequest(String url,
			Map<String, String> postBody, int timeOut, Map<String, String> head)
			throws NoSuchAlgorithmException, KeyManagementException,
			IOException {
		OkHttpClient client = initOkHttpClient(timeOut, null);
		FormBody.Builder builder = new FormBody.Builder();
		if (postBody != null) {
			for (Map.Entry<String, String> entry : postBody.entrySet()) {
				if (entry.getValue() != null) {
					builder.add(entry.getKey(), entry.getValue());
				}
			}
		}
		Request.Builder requestBuild = new Request.Builder();
		if (head != null) {
			for (Map.Entry<String, String> stringEntry : head.entrySet()) {
				requestBuild.addHeader(stringEntry.getKey(),
						stringEntry.getValue());
			}
		}
		Request request = requestBuild.url(url).delete(builder.build()).build();
		return client.newCall(request).execute();
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param head
	 *            head
	 * @param timeOut
	 *            timeOut
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpDeleteProxy(String url,
			Map<String, String> postBody, int timeOut, Map<String, String> head,
			HttpProxy httpProxy) throws IOException, KeyManagementException,
			NoSuchAlgorithmException {
		Response response = sendDeleteRequestProxy(url, postBody, timeOut, head,
				httpProxy);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpDeleteProxy(String url,
			Map<String, String> postBody, HttpProxy httpProxy)
			throws IOException, KeyManagementException,
			NoSuchAlgorithmException {
		Response response = sendDeleteRequestProxy(url, postBody, CONN_TIMEOUT,
				null, httpProxy);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param timeOut
	 *            timeOut
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpDeleteProxy(String url,
			Map<String, String> postBody, int timeOut, HttpProxy httpProxy)
			throws IOException, KeyManagementException,
			NoSuchAlgorithmException {
		Response response = sendDeleteRequestProxy(url, postBody, timeOut, null,
				httpProxy);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param head
	 *            head
	 * @param timeOut
	 *            timeOut
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpDeleteProxy(String url, int timeOut,
			Map<String, String> head, HttpProxy httpProxy) throws IOException,
			KeyManagementException, NoSuchAlgorithmException {
		Response response = sendDeleteRequestProxy(url, null, timeOut, head,
				httpProxy);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param head
	 *            head
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpDeleteProxy(String url,
			Map<String, String> postBody, Map<String, String> head,
			HttpProxy httpProxy) throws IOException, KeyManagementException,
			NoSuchAlgorithmException {
		Response response = sendDeleteRequestProxy(url, postBody, CONN_TIMEOUT,
				head, httpProxy);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpDeleteProxy(String url,
			HttpProxy httpProxy) throws IOException, KeyManagementException,
			NoSuchAlgorithmException {
		Response response = sendDeleteRequestProxy(url, null, CONN_TIMEOUT,
				null, httpProxy);
		return responseResult(response);
	}

	/**
	 * 发送请求
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param timeOut
	 *            timeOut
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return okhttp3.Response
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	private static Response sendDeleteRequestProxy(String url,
			Map<String, String> postBody, int timeOut, Map<String, String> head,
			HttpProxy httpProxy) throws NoSuchAlgorithmException,
			KeyManagementException, IOException {
		OkHttpClient client = initOkHttpClient(timeOut, httpProxy);
		FormBody.Builder builder = new FormBody.Builder();
		if (postBody != null) {
			for (Map.Entry<String, String> entry : postBody.entrySet()) {
				if (entry.getValue() != null) {
					builder.add(entry.getKey(), entry.getValue());
				}
			}
		}
		Request.Builder requestBuild = new Request.Builder();
		if (head != null) {
			for (Map.Entry<String, String> stringEntry : head.entrySet()) {
				requestBuild.addHeader(stringEntry.getKey(),
						stringEntry.getValue());
			}
		}
		Request request = requestBuild.url(url).delete(builder.build()).build();
		return client.newCall(request).execute();
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpDelete(String url, String postBody,
			MediaType mediaType) throws IOException, KeyManagementException,
			NoSuchAlgorithmException {
		Response response = sendDeleteRequest(url, postBody, CONN_TIMEOUT,
				mediaType, null);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param timeOut
	 *            timeOut
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpDelete(String url, String postBody,
			int timeOut, MediaType mediaType) throws IOException,
			KeyManagementException, NoSuchAlgorithmException {
		Response response = sendDeleteRequest(url, postBody, timeOut, mediaType,
				null);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param head
	 *            head
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpDelete(String url, String postBody,
			MediaType mediaType, Map<String, String> head) throws IOException,
			KeyManagementException, NoSuchAlgorithmException {
		Response response = sendDeleteRequest(url, postBody, CONN_TIMEOUT,
				mediaType, head);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param head
	 *            head
	 * @param timeOut
	 *            timeOut
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpDelete(String url, String postBody,
			int timeOut, MediaType mediaType, Map<String, String> head)
			throws IOException, KeyManagementException,
			NoSuchAlgorithmException {
		Response response = sendDeleteRequest(url, postBody, timeOut, mediaType,
				head);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param head
	 *            head
	 * @param timeOut
	 *            timeOut
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpDelete(String url, String postBody,
			int timeOut, Map<String, String> head) throws IOException,
			KeyManagementException, NoSuchAlgorithmException {
		Response response = sendDeleteRequest(url, postBody, timeOut,
				ChinkHttpMediaType.APPLICATION_JSON, head);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpDelete(String url, String postBody)
			throws IOException, KeyManagementException,
			NoSuchAlgorithmException {
		Response response = sendDeleteRequest(url, postBody, CONN_TIMEOUT,
				ChinkHttpMediaType.APPLICATION_JSON, null);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param timeOut
	 *            timeOut
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpDelete(String url, String postBody,
			int timeOut) throws IOException, KeyManagementException,
			NoSuchAlgorithmException {
		Response response = sendDeleteRequest(url, postBody, timeOut,
				ChinkHttpMediaType.APPLICATION_JSON, null);
		return responseResult(response);
	}

	/**
	 * 发送请求
	 *
	 * @param url
	 *            url
	 * @param head
	 *            head
	 * @param mediaType
	 *            mediaType
	 * @param postBody
	 *            postBody
	 * @param timeOut
	 *            timeOut
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return okhttp3.Response
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	private static Response sendDeleteRequest(String url, String postBody,
			int timeOut, MediaType mediaType, Map<String, String> head)
			throws NoSuchAlgorithmException, KeyManagementException,
			IOException {
		OkHttpClient client = initOkHttpClient(timeOut, null);
		Request.Builder requestBuild = new Request.Builder();
		if (head != null) {
			for (Map.Entry<String, String> stringEntry : head.entrySet()) {
				requestBuild.addHeader(stringEntry.getKey(),
						stringEntry.getValue());
			}
		}
		postBody = StringUtils.defaultString(postBody, "");
		Request request = requestBuild.url(url)
				.delete(RequestBody.create(mediaType, postBody)).build();
		return client.newCall(request).execute();
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpDeleteProxy(String url, String postBody,
			MediaType mediaType, HttpProxy httpProxy) throws IOException,
			KeyManagementException, NoSuchAlgorithmException {
		Response response = sendDeleteRequestProxy(url, postBody, CONN_TIMEOUT,
				mediaType, null, httpProxy);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param timeOut
	 *            timeOut
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpDeleteProxy(String url, String postBody,
			int timeOut, MediaType mediaType, HttpProxy httpProxy)
			throws IOException, KeyManagementException,
			NoSuchAlgorithmException {
		Response response = sendDeleteRequestProxy(url, postBody, timeOut,
				mediaType, null, httpProxy);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param head
	 *            head
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpDeleteProxy(String url, String postBody,
			MediaType mediaType, Map<String, String> head, HttpProxy httpProxy)
			throws IOException, KeyManagementException,
			NoSuchAlgorithmException {
		Response response = sendDeleteRequestProxy(url, postBody, CONN_TIMEOUT,
				mediaType, head, httpProxy);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param head
	 *            head
	 * @param timeOut
	 *            timeOut
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpDeleteProxy(String url, String postBody,
			int timeOut, MediaType mediaType, Map<String, String> head,
			HttpProxy httpProxy) throws IOException, KeyManagementException,
			NoSuchAlgorithmException {
		Response response = sendDeleteRequestProxy(url, postBody, timeOut,
				mediaType, head, httpProxy);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param head
	 *            head
	 * @param timeOut
	 *            timeOut
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpDeleteProxy(String url, String postBody,
			int timeOut, Map<String, String> head, HttpProxy httpProxy)
			throws IOException, KeyManagementException,
			NoSuchAlgorithmException {
		Response response = sendDeleteRequestProxy(url, postBody, timeOut,
				ChinkHttpMediaType.APPLICATION_JSON, head, httpProxy);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpDeleteProxy(String url, String postBody,
			HttpProxy httpProxy) throws IOException, KeyManagementException,
			NoSuchAlgorithmException {
		Response response = sendDeleteRequestProxy(url, postBody, CONN_TIMEOUT,
				ChinkHttpMediaType.APPLICATION_JSON, null, httpProxy);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param timeOut
	 *            timeOut
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpDeleteProxy(String url, String postBody,
			int timeOut, HttpProxy httpProxy) throws IOException,
			KeyManagementException, NoSuchAlgorithmException {
		Response response = sendDeleteRequestProxy(url, postBody, timeOut,
				ChinkHttpMediaType.APPLICATION_JSON, null, httpProxy);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param head
	 *            head
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpDeleteProxy(String url, String postBody,
			Map<String, String> head, HttpProxy httpProxy) throws IOException,
			KeyManagementException, NoSuchAlgorithmException {
		Response response = sendDeleteRequestProxy(url, postBody, CONN_TIMEOUT,
				ChinkHttpMediaType.APPLICATION_JSON, head, httpProxy);
		return responseResult(response);
	}

	/**
	 * 发送请求
	 *
	 * @param url
	 *            url
	 * @param head
	 *            head
	 * @param mediaType
	 *            mediaType
	 * @param postBody
	 *            postBody
	 * @param timeOut
	 *            timeOut
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return okhttp3.Response
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	private static Response sendDeleteRequestProxy(String url, String postBody,
			int timeOut, MediaType mediaType, Map<String, String> head,
			HttpProxy httpProxy) throws NoSuchAlgorithmException,
			KeyManagementException, IOException {
		OkHttpClient client = initOkHttpClient(timeOut, httpProxy);
		Request.Builder requestBuild = new Request.Builder();
		if (head != null) {
			for (Map.Entry<String, String> stringEntry : head.entrySet()) {
				requestBuild.addHeader(stringEntry.getKey(),
						stringEntry.getValue());
			}
		}
		postBody = StringUtils.defaultString(postBody, "");
		Request request = requestBuild.url(url)
				.delete(RequestBody.create(mediaType, postBody)).build();
		return client.newCall(request).execute();
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param head
	 *            head
	 * @param timeOut
	 *            timeOut
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPut(String url,
			Map<String, String> postBody, int timeOut, Map<String, String> head)
			throws IOException, KeyManagementException,
			NoSuchAlgorithmException {
		Response response = sendPutRequest(url, postBody, timeOut, head);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPut(String url,
			Map<String, String> postBody) throws IOException,
			KeyManagementException, NoSuchAlgorithmException {
		Response response = sendPutRequest(url, postBody, CONN_TIMEOUT, null);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param timeOut
	 *            timeOut
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPut(String url,
			Map<String, String> postBody, int timeOut) throws IOException,
			KeyManagementException, NoSuchAlgorithmException {
		Response response = sendPutRequest(url, postBody, timeOut, null);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param head
	 *            head
	 * @param timeOut
	 *            timeOut
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPut(String url, int timeOut,
			Map<String, String> head) throws IOException,
			KeyManagementException, NoSuchAlgorithmException {
		Response response = sendPutRequest(url, null, timeOut, head);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param head
	 *            head
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPut(String url,
			Map<String, String> postBody, Map<String, String> head)
			throws IOException, KeyManagementException,
			NoSuchAlgorithmException {
		Response response = sendPutRequest(url, postBody, CONN_TIMEOUT, head);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPut(String url) throws IOException,
			KeyManagementException, NoSuchAlgorithmException {
		Response response = sendPutRequest(url, null, CONN_TIMEOUT, null);
		return responseResult(response);
	}

	/**
	 * 发送请求
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param timeOut
	 *            timeOut
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return okhttp3.Response
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	private static Response sendPutRequest(String url,
			Map<String, String> postBody, int timeOut, Map<String, String> head)
			throws NoSuchAlgorithmException, KeyManagementException,
			IOException {
		OkHttpClient client = initOkHttpClient(timeOut, null);
		FormBody.Builder builder = new FormBody.Builder();
		if (postBody != null) {
			for (Map.Entry<String, String> entry : postBody.entrySet()) {
				if (entry.getValue() != null) {
					builder.add(entry.getKey(), entry.getValue());
				}
			}
		}
		Request.Builder requestBuild = new Request.Builder();
		if (head != null) {
			for (Map.Entry<String, String> stringEntry : head.entrySet()) {
				requestBuild.addHeader(stringEntry.getKey(),
						stringEntry.getValue());
			}
		}
		Request request = requestBuild.url(url).put(builder.build()).build();
		return client.newCall(request).execute();
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param head
	 *            head
	 * @param timeOut
	 *            timeOut
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPutProxy(String url,
			Map<String, String> postBody, int timeOut, Map<String, String> head,
			HttpProxy httpProxy) throws IOException, KeyManagementException,
			NoSuchAlgorithmException {
		Response response = sendPutRequestProxy(url, postBody, timeOut, head,
				httpProxy);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPutProxy(String url,
			Map<String, String> postBody, HttpProxy httpProxy)
			throws IOException, KeyManagementException,
			NoSuchAlgorithmException {
		Response response = sendPutRequestProxy(url, postBody, CONN_TIMEOUT,
				null, httpProxy);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param timeOut
	 *            timeOut
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPutProxy(String url,
			Map<String, String> postBody, int timeOut, HttpProxy httpProxy)
			throws IOException, KeyManagementException,
			NoSuchAlgorithmException {
		Response response = sendPutRequestProxy(url, postBody, timeOut, null,
				httpProxy);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param head
	 *            head
	 * @param timeOut
	 *            timeOut
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPutProxy(String url, int timeOut,
			Map<String, String> head, HttpProxy httpProxy) throws IOException,
			KeyManagementException, NoSuchAlgorithmException {
		Response response = sendPutRequestProxy(url, null, timeOut, head,
				httpProxy);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param head
	 *            head
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPutProxy(String url,
			Map<String, String> postBody, Map<String, String> head,
			HttpProxy httpProxy) throws IOException, KeyManagementException,
			NoSuchAlgorithmException {
		Response response = sendPutRequestProxy(url, postBody, CONN_TIMEOUT,
				head, httpProxy);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPutProxy(String url, HttpProxy httpProxy)
			throws IOException, KeyManagementException,
			NoSuchAlgorithmException {
		Response response = sendPutRequestProxy(url, null, CONN_TIMEOUT, null,
				httpProxy);
		return responseResult(response);
	}

	/**
	 * 发送请求
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param timeOut
	 *            timeOut
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return okhttp3.Response
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	private static Response sendPutRequestProxy(String url,
			Map<String, String> postBody, int timeOut, Map<String, String> head,
			HttpProxy httpProxy) throws NoSuchAlgorithmException,
			KeyManagementException, IOException {
		OkHttpClient client = initOkHttpClient(timeOut, httpProxy);
		FormBody.Builder builder = new FormBody.Builder();
		if (postBody != null) {
			for (Map.Entry<String, String> entry : postBody.entrySet()) {
				if (entry.getValue() != null) {
					builder.add(entry.getKey(), entry.getValue());
				}
			}
		}
		Request.Builder requestBuild = new Request.Builder();
		if (head != null) {
			for (Map.Entry<String, String> stringEntry : head.entrySet()) {
				requestBuild.addHeader(stringEntry.getKey(),
						stringEntry.getValue());
			}
		}
		Request request = requestBuild.url(url).put(builder.build()).build();
		return client.newCall(request).execute();
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPut(String url, String postBody,
			MediaType mediaType) throws IOException, KeyManagementException,
			NoSuchAlgorithmException {
		Response response = sendPutRequest(url, postBody, CONN_TIMEOUT,
				mediaType, null);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param timeOut
	 *            timeOut
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPut(String url, String postBody,
			int timeOut, MediaType mediaType) throws IOException,
			KeyManagementException, NoSuchAlgorithmException {
		Response response = sendPutRequest(url, postBody, timeOut, mediaType,
				null);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param head
	 *            head
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPut(String url, String postBody,
			MediaType mediaType, Map<String, String> head) throws IOException,
			KeyManagementException, NoSuchAlgorithmException {
		Response response = sendPutRequest(url, postBody, CONN_TIMEOUT,
				mediaType, head);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param head
	 *            head
	 * @param timeOut
	 *            timeOut
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPut(String url, String postBody,
			int timeOut, MediaType mediaType, Map<String, String> head)
			throws IOException, KeyManagementException,
			NoSuchAlgorithmException {
		Response response = sendPutRequest(url, postBody, timeOut, mediaType,
				head);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param head
	 *            head
	 * @param timeOut
	 *            timeOut
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPut(String url, String postBody,
			int timeOut, Map<String, String> head) throws IOException,
			KeyManagementException, NoSuchAlgorithmException {
		Response response = sendPutRequest(url, postBody, timeOut,
				ChinkHttpMediaType.APPLICATION_JSON, head);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPut(String url, String postBody)
			throws IOException, KeyManagementException,
			NoSuchAlgorithmException {
		Response response = sendPutRequest(url, postBody, CONN_TIMEOUT,
				ChinkHttpMediaType.APPLICATION_JSON, null);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param timeOut
	 *            timeOut
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPut(String url, String postBody,
			int timeOut) throws IOException, KeyManagementException,
			NoSuchAlgorithmException {
		Response response = sendPutRequest(url, postBody, timeOut,
				ChinkHttpMediaType.APPLICATION_JSON, null);
		return responseResult(response);
	}

	/**
	 * 发送请求
	 *
	 * @param url
	 *            url
	 * @param head
	 *            head
	 * @param mediaType
	 *            mediaType
	 * @param postBody
	 *            postBody
	 * @param timeOut
	 *            timeOut
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return okhttp3.Response
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	private static Response sendPutRequest(String url, String postBody,
			int timeOut, MediaType mediaType, Map<String, String> head)
			throws NoSuchAlgorithmException, KeyManagementException,
			IOException {
		OkHttpClient client = initOkHttpClient(timeOut, null);
		Request.Builder requestBuild = new Request.Builder();
		if (head != null) {
			for (Map.Entry<String, String> stringEntry : head.entrySet()) {
				requestBuild.addHeader(stringEntry.getKey(),
						stringEntry.getValue());
			}
		}
		postBody = StringUtils.defaultString(postBody, "");
		Request request = requestBuild.url(url)
				.put(RequestBody.create(mediaType, postBody)).build();
		return client.newCall(request).execute();
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPutProxy(String url, String postBody,
			MediaType mediaType, HttpProxy httpProxy) throws IOException,
			KeyManagementException, NoSuchAlgorithmException {
		Response response = sendPutRequestProxy(url, postBody, CONN_TIMEOUT,
				mediaType, null, httpProxy);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param timeOut
	 *            timeOut
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPutProxy(String url, String postBody,
			int timeOut, MediaType mediaType, HttpProxy httpProxy)
			throws IOException, KeyManagementException,
			NoSuchAlgorithmException {
		Response response = sendPutRequestProxy(url, postBody, timeOut,
				mediaType, null, httpProxy);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param head
	 *            head
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPutProxy(String url, String postBody,
			MediaType mediaType, Map<String, String> head, HttpProxy httpProxy)
			throws IOException, KeyManagementException,
			NoSuchAlgorithmException {
		Response response = sendPutRequestProxy(url, postBody, CONN_TIMEOUT,
				mediaType, head, httpProxy);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param head
	 *            head
	 * @param timeOut
	 *            timeOut
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPutProxy(String url, String postBody,
			int timeOut, MediaType mediaType, Map<String, String> head,
			HttpProxy httpProxy) throws IOException, KeyManagementException,
			NoSuchAlgorithmException {
		Response response = sendPutRequestProxy(url, postBody, timeOut,
				mediaType, head, httpProxy);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param head
	 *            head
	 * @param timeOut
	 *            timeOut
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPutProxy(String url, String postBody,
			int timeOut, Map<String, String> head, HttpProxy httpProxy)
			throws IOException, KeyManagementException,
			NoSuchAlgorithmException {
		Response response = sendPutRequestProxy(url, postBody, timeOut,
				ChinkHttpMediaType.APPLICATION_JSON, head, httpProxy);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPutProxy(String url, String postBody,
			HttpProxy httpProxy) throws IOException, KeyManagementException,
			NoSuchAlgorithmException {
		Response response = sendPutRequestProxy(url, postBody, CONN_TIMEOUT,
				ChinkHttpMediaType.APPLICATION_JSON, null, httpProxy);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param timeOut
	 *            timeOut
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPutProxy(String url, String postBody,
			int timeOut, HttpProxy httpProxy) throws IOException,
			KeyManagementException, NoSuchAlgorithmException {
		Response response = sendPutRequestProxy(url, postBody, timeOut,
				ChinkHttpMediaType.APPLICATION_JSON, null, httpProxy);
		return responseResult(response);
	}

	/**
	 * POST
	 *
	 * @param url
	 *            url
	 * @param postBody
	 *            postBody
	 * @param head
	 *            head
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static HttpResponse doHttpPutProxy(String url, String postBody,
			Map<String, String> head, HttpProxy httpProxy) throws IOException,
			KeyManagementException, NoSuchAlgorithmException {
		Response response = sendPutRequestProxy(url, postBody, CONN_TIMEOUT,
				ChinkHttpMediaType.APPLICATION_JSON, head, httpProxy);
		return responseResult(response);
	}

	/**
	 * 发送请求
	 *
	 * @param url
	 *            url
	 * @param head
	 *            head
	 * @param mediaType
	 *            mediaType
	 * @param postBody
	 *            postBody
	 * @param timeOut
	 *            timeOut
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return okhttp3.Response
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	private static Response sendPutRequestProxy(String url, String postBody,
			int timeOut, MediaType mediaType, Map<String, String> head,
			HttpProxy httpProxy) throws NoSuchAlgorithmException,
			KeyManagementException, IOException {
		OkHttpClient client = initOkHttpClient(timeOut, httpProxy);
		Request.Builder requestBuild = new Request.Builder();
		if (head != null) {
			for (Map.Entry<String, String> stringEntry : head.entrySet()) {
				requestBuild.addHeader(stringEntry.getKey(),
						stringEntry.getValue());
			}
		}
		postBody = StringUtils.defaultString(postBody, "");
		Request request = requestBuild.url(url)
				.put(RequestBody.create(mediaType, postBody)).build();
		return client.newCall(request).execute();
	}

	/**
	 * 请求结果
	 *
	 * @param response
	 *            response
	 * @throws IOException
	 *             IOException
	 * @return com.liuchink.chinkutils.net.bean.HttpResponse
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	private static HttpResponse responseResult(Response response)
			throws IOException {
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
			response.close();
		}
		return httpResponse;
	}

	/**
	 * 请求结果
	 *
	 * @param response
	 *            response
	 * @throws IOException
	 *             IOException
	 * @return byte[]
	 * @author liugang
	 * @since 2020/10/27 16:08 2019/7/10 9:44
	 */
	private static HttpResponse responseResultByByte(Response response)
			throws IOException {
		HttpResponse httpResponse = new HttpResponse();
		if (response != null) {
			httpResponse.getStatus().setCode(response.code());
			httpResponse.getStatus().setMessage(response.message());
			httpResponse.getStatus().setHeaders(response.headers());
			ResponseBody responseBody = response.body();
			if (responseBody != null) {
				httpResponse.getResult().setBodyByte(responseBody.bytes());
			}
			response.close();
		}
		return httpResponse;
	}

	/**
	 * 初始化一个OkHttpClient对象
	 *
	 * @param timeOut
	 *            超时时间
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return okhttp3.OkHttpClient
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	private static OkHttpClient initOkHttpClient(int timeOut,
			HttpProxy httpProxy) throws KeyManagementException,
			NoSuchAlgorithmException, UnknownHostException {
		TrustAllManager trustAllManager = new TrustAllManager();
		if (httpProxy != null) {
			InetAddress inetAddress = InetAddress
					.getByName(httpProxy.getHostName());
			return OK_HTTP_CLIENT.newBuilder()
					.proxy(new Proxy(Proxy.Type.HTTP,
							new InetSocketAddress(inetAddress,
									httpProxy.getPort())))
					.connectTimeout(timeOut, TimeUnit.MILLISECONDS)
					.readTimeout(READ_TIMEOUT, TimeUnit.MILLISECONDS)
					.writeTimeout(WRITE_TIMEOUT, TimeUnit.MILLISECONDS)
					.sslSocketFactory(createTrustAllSslFactory(trustAllManager),
							trustAllManager)
					.hostnameVerifier(createTrustAllHostnameVerifier())
					.retryOnConnectionFailure(true).build();
		}
		return OK_HTTP_CLIENT.newBuilder()
				.connectTimeout(timeOut, TimeUnit.MILLISECONDS)
				.readTimeout(READ_TIMEOUT, TimeUnit.MILLISECONDS)
				.writeTimeout(WRITE_TIMEOUT, TimeUnit.MILLISECONDS)
				.sslSocketFactory(createTrustAllSslFactory(trustAllManager),
						trustAllManager)
				.hostnameVerifier(createTrustAllHostnameVerifier())
				.retryOnConnectionFailure(true).build();
	}

	private static SSLSocketFactory createTrustAllSslFactory(
			TrustAllManager trustAllManager)
			throws NoSuchAlgorithmException, KeyManagementException {
		SSLSocketFactory ssfFactory;
		SSLContext sc = SSLContext.getInstance("TLS");
		sc.init(null, new TrustManager[] { trustAllManager },
				new SecureRandom());
		ssfFactory = sc.getSocketFactory();
		return ssfFactory;
	}

	private static HostnameVerifier createTrustAllHostnameVerifier() {
		return (hostname, session) -> true;
	}

	/**
	 * 证书专用
	 *
	 * @param timeOut
	 *            timeOut
	 * @param credentialPath
	 *            credentialPath
	 * @param password
	 *            password
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @throws CertificateException
	 *             CertificateException
	 * @throws UnrecoverableKeyException
	 *             UnrecoverableKeyException
	 * @throws KeyStoreException
	 *             KeyStoreException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return okhttp3.OkHttpClient
	 * @author liugang
	 * @since 2020/10/27 16:08 2019/4/27 14:02
	 * @deprecated
	 */
	private static OkHttpClient initOkHttpClientWithSsl(int timeOut,
			String credentialPath, String password, HttpProxy httpProxy)
			throws CertificateException, UnrecoverableKeyException,
			NoSuchAlgorithmException, KeyStoreException, KeyManagementException,
			IOException {
		if (httpProxy != null) {
			InetAddress inetAddress = InetAddress
					.getByName(httpProxy.getHostName());
			return OK_HTTP_CLIENT.newBuilder()
					.proxy(new Proxy(Proxy.Type.HTTP,
							new InetSocketAddress(inetAddress,
									httpProxy.getPort())))
					.connectTimeout(timeOut, TimeUnit.MILLISECONDS)
					.readTimeout(READ_TIMEOUT, TimeUnit.MILLISECONDS)
					.writeTimeout(WRITE_TIMEOUT, TimeUnit.MILLISECONDS)
					.sslSocketFactory(Objects.requireNonNull(
							getSocketFactory(credentialPath, password)))
					.retryOnConnectionFailure(true)
					// 此处将hostnameVerifier
					// 验证关闭掉,会使SSL的安全性降低,如果想要使用这个验证,请不要使用私签证书,注释掉下面这段代码,运行体验一下
					.hostnameVerifier((hostname, session) -> true)
					.connectTimeout(timeOut, TimeUnit.MILLISECONDS)
					.writeTimeout(WRITE_TIMEOUT, TimeUnit.MILLISECONDS)
					.readTimeout(READ_TIMEOUT, TimeUnit.MILLISECONDS).build();
		} else {
			return OK_HTTP_CLIENT.newBuilder()
					.connectTimeout(timeOut, TimeUnit.MILLISECONDS)
					.readTimeout(READ_TIMEOUT, TimeUnit.MILLISECONDS)
					.writeTimeout(WRITE_TIMEOUT, TimeUnit.MILLISECONDS)
					.sslSocketFactory(Objects.requireNonNull(
							getSocketFactory(credentialPath, password)))
					.retryOnConnectionFailure(true)
					// 此处将hostnameVerifier
					// 验证关闭掉,会使SSL的安全性降低,如果想要使用这个验证,请不要使用私签证书,注释掉下面这段代码,运行体验一下
					.hostnameVerifier((hostname, session) -> true)
					.connectTimeout(timeOut, TimeUnit.SECONDS)
					.writeTimeout(WRITE_TIMEOUT, TimeUnit.SECONDS)
					.readTimeout(READ_TIMEOUT, TimeUnit.SECONDS).build();
		}

	}

	/**
	 * 证书专用
	 *
	 * @param credentialPath
	 *            credentialPath
	 * @param password
	 *            password
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @throws CertificateException
	 *             CertificateException
	 * @throws UnrecoverableKeyException
	 *             UnrecoverableKeyException
	 * @throws KeyStoreException
	 *             KeyStoreException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return javax.net.ssl.SSLSocketFactory
	 * @author liugang
	 * @since 2020/10/27 16:08 2019/4/17 9:39
	 */
	private static SSLSocketFactory getSocketFactory(String credentialPath,
			String password) throws UnrecoverableKeyException,
			NoSuchAlgorithmException, KeyStoreException, KeyManagementException,
			IOException, CertificateException {
		// 指定读取证书格式为PKCS12
		KeyStore keyStore = KeyStore.getInstance("PKCS12");
		// 读取本机存放的PKCS12证书文件
		FileInputStream instream = new FileInputStream(
				new File(credentialPath));
		// 指定PKCS12的密码(商户ID)
		keyStore.load(instream, password.toCharArray());
		SSLContext sslcontext = SSLContexts.custom()
				.loadKeyMaterial(keyStore, password.toCharArray()).build();
		// 指定TLS版本
		// SSLConnectionSocketFactory sslsf = new SSLConnectionSocketFactory(
		// sslcontext, new String[] { "TLSv1" }, null,
		// SSLConnectionSocketFactory.BROWSER_COMPATIBLE_HOSTNAME_VERIFIER);
		return sslcontext.getSocketFactory();
	}
}
