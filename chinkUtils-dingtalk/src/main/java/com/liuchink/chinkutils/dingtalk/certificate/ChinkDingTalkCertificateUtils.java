package com.liuchink.chinkutils.dingtalk.certificate;

import com.aliyun.dingtalkoauth2_1_0.models.*;
import com.aliyun.tea.TeaException;
import com.aliyun.teautil.models.RuntimeOptions;
import com.dingtalk.api.DefaultDingTalkClient;
import com.dingtalk.api.DingTalkClient;
import com.dingtalk.api.request.OapiServiceGetCorpTokenRequest;
import com.dingtalk.api.request.OapiSsoGettokenRequest;
import com.dingtalk.api.response.OapiServiceGetCorpTokenResponse;
import com.dingtalk.api.response.OapiSsoGettokenResponse;
import com.liuchink.chinkutils.dingtalk.common.DingTalkCommonResult;
import com.liuchink.chinkutils.dingtalk.common.DingTalkCreateClient;

import lombok.extern.slf4j.Slf4j;

/**
 *
 * 获取凭证
 *
 * @author liugang
 * @since 2022/5/7 15:06
 */
@Slf4j
public class ChinkDingTalkCertificateUtils {
	private ChinkDingTalkCertificateUtils() {

	}

	/**
	 * 生成jsapi ticket
	 *
	 * @param accessToken
	 *            accessToken
	 *
	 * @return com.liuchink.chinkutils.dingtalk.common.DingTalkCommonResult
	 * @author liugang
	 * @since 2022/4/18 11:21
	 */
	public static DingTalkCommonResult<CreateJsapiTicketResponse> jsapiTickets(
			String accessToken) {
		DingTalkCommonResult<CreateJsapiTicketResponse> commonResult = new DingTalkCommonResult<>();
		try {
			com.aliyun.dingtalkoauth2_1_0.Client client = DingTalkCreateClient
					.createClient();
			CreateJsapiTicketHeaders createJsapiTicketHeaders = new CreateJsapiTicketHeaders();
			createJsapiTicketHeaders.xAcsDingtalkAccessToken = accessToken;
			CreateJsapiTicketResponse createJsapiTicketResponse = client
					.createJsapiTicketWithOptions(createJsapiTicketHeaders,
							new RuntimeOptions());
			commonResult.setDate(createJsapiTicketResponse);
		} catch (TeaException teaException) {
			if (!com.aliyun.teautil.Common.empty(teaException.code)
					&& !com.aliyun.teautil.Common.empty(teaException.message)) {
				commonResult.setCode(teaException.code);
				commonResult.setMessage(teaException.message);
			}

		} catch (Exception exception) {
			TeaException teaException = new TeaException(exception.getMessage(),
					exception);
			if (!com.aliyun.teautil.Common.empty(teaException.code)
					&& !com.aliyun.teautil.Common.empty(teaException.message)) {
				commonResult.setCode(teaException.code);
				commonResult.setMessage(teaException.message);
			}
		}
		return commonResult;
	}

	/**
	 * 生成微应用管理后台accessToken
	 *
	 * @param corpid
	 *            corpid
	 * @param ssoSecret
	 *            ssoSecret
	 *
	 * @return com.liuchink.chinkutils.dingtalk.common.DingTalkCommonResult
	 * @author liugang
	 * @since 2022/4/18 11:21
	 */
	public static DingTalkCommonResult<GetSsoAccessTokenResponse> ssoAccessToken(
			String corpid, String ssoSecret) {
		DingTalkCommonResult<GetSsoAccessTokenResponse> commonResult = new DingTalkCommonResult<>();
		try {
			com.aliyun.dingtalkoauth2_1_0.Client client = DingTalkCreateClient
					.createClient();
			GetSsoAccessTokenRequest getSsoAccessTokenRequest = new GetSsoAccessTokenRequest()
					.setCorpid(corpid).setSsoSecret(ssoSecret);
			GetSsoAccessTokenResponse ssoAccessToken = client
					.getSsoAccessToken(getSsoAccessTokenRequest);
			commonResult.setDate(ssoAccessToken);
		} catch (TeaException teaException) {
			if (!com.aliyun.teautil.Common.empty(teaException.code)
					&& !com.aliyun.teautil.Common.empty(teaException.message)) {
				commonResult.setCode(teaException.code);
				commonResult.setMessage(teaException.message);
			}
		} catch (Exception exception) {
			TeaException teaException = new TeaException(exception.getMessage(),
					exception);
			if (!com.aliyun.teautil.Common.empty(teaException.code)
					&& !com.aliyun.teautil.Common.empty(teaException.message)) {
				commonResult.setCode(teaException.code);
				commonResult.setMessage(teaException.message);
			}
		}
		return commonResult;
	}

	/**
	 * 查询个人授权记录
	 *
	 * @param accessToken
	 *            accessToken
	 *
	 * @return com.liuchink.chinkutils.dingtalk.common.DingTalkCommonResult
	 * @author liugang
	 * @since 2022/4/18 11:21
	 */
	public static DingTalkCommonResult<GetPersonalAuthRuleResponse> authRules(
			String accessToken) {
		DingTalkCommonResult<GetPersonalAuthRuleResponse> commonResult = new DingTalkCommonResult<>();
		try {
			com.aliyun.dingtalkoauth2_1_0.Client client = DingTalkCreateClient
					.createClient();
			GetPersonalAuthRuleHeaders getPersonalAuthRuleHeaders = new GetPersonalAuthRuleHeaders();
			getPersonalAuthRuleHeaders.xAcsDingtalkAccessToken = accessToken;
			GetPersonalAuthRuleResponse personalAuthRuleWithOptions = client
					.getPersonalAuthRuleWithOptions(getPersonalAuthRuleHeaders,
							new RuntimeOptions());
			commonResult.setDate(personalAuthRuleWithOptions);
		} catch (TeaException teaException) {
			if (!com.aliyun.teautil.Common.empty(teaException.code)
					&& !com.aliyun.teautil.Common.empty(teaException.message)) {
				commonResult.setCode(teaException.code);
				commonResult.setMessage(teaException.message);
			}
		} catch (Exception exception) {
			TeaException teaException = new TeaException(exception.getMessage(),
					exception);
			if (!com.aliyun.teautil.Common.empty(teaException.code)
					&& !com.aliyun.teautil.Common.empty(teaException.message)) {
				commonResult.setCode(teaException.code);
				commonResult.setMessage(teaException.message);
			}
		}
		return commonResult;
	}

	/**
	 *
	 * 获取企业内部应用的accessToken
	 *
	 * @param appKey
	 *            appKey
	 * @param appSecret
	 *            appSecret
	 *
	 * @return com.liuchink.chinkutils.dingtalk.common.DingTalkCommonResult
	 * @author liugang
	 * @since 2022/4/18 11:04
	 */
	public static DingTalkCommonResult<GetAccessTokenResponse> accessToken(
			String appKey, String appSecret) {
		DingTalkCommonResult<GetAccessTokenResponse> commonResult = new DingTalkCommonResult<>();
		try {
			com.aliyun.dingtalkoauth2_1_0.Client client = DingTalkCreateClient
					.createClient();
			GetAccessTokenRequest getAccessTokenRequest = new GetAccessTokenRequest()
					.setAppKey(appKey).setAppSecret(appSecret);
			GetAccessTokenResponse getAccessTokenResponse = client
					.getAccessToken(getAccessTokenRequest);
			commonResult.setDate(getAccessTokenResponse);
		} catch (TeaException teaException) {
			if (!com.aliyun.teautil.Common.empty(teaException.code)
					&& !com.aliyun.teautil.Common.empty(teaException.message)) {
				commonResult.setCode(teaException.code);
				commonResult.setMessage(teaException.message);
			}

		} catch (Exception exception) {
			TeaException teaException = new TeaException(exception.getMessage(),
					exception);
			if (!com.aliyun.teautil.Common.empty(teaException.code)
					&& !com.aliyun.teautil.Common.empty(teaException.message)) {
				commonResult.setCode(teaException.code);
				commonResult.setMessage(teaException.message);
			}
		}
		return commonResult;
	}

	/**
	 *
	 * 获取企业accessToken(应用商店应用)
	 *
	 * @param suiteKey
	 *            suiteKey
	 * @param suiteSecret
	 *            suiteSecret
	 * @param authCorpId
	 *            authCorpId
	 * @param suiteTicket
	 *            suiteTicket
	 *
	 * @return com.liuchink.chinkutils.dingtalk.common.DingTalkCommonResult
	 * @author liugang
	 * @since 2022/4/18 11:04
	 */
	public static DingTalkCommonResult<GetCorpAccessTokenResponse> corpAccessToken(
			String suiteKey, String suiteSecret, String authCorpId,
			String suiteTicket) {
		DingTalkCommonResult<GetCorpAccessTokenResponse> commonResult = new DingTalkCommonResult<>();
		try {
			com.aliyun.dingtalkoauth2_1_0.Client client = DingTalkCreateClient
					.createClient();
			GetCorpAccessTokenRequest getCorpAccessTokenRequest = new GetCorpAccessTokenRequest()
					.setSuiteKey(suiteKey).setSuiteSecret(suiteSecret)
					.setAuthCorpId(authCorpId).setSuiteTicket(suiteTicket);
			GetCorpAccessTokenResponse corpAccessToken = client
					.getCorpAccessToken(getCorpAccessTokenRequest);
			commonResult.setDate(corpAccessToken);
		} catch (TeaException teaException) {
			if (!com.aliyun.teautil.Common.empty(teaException.code)
					&& !com.aliyun.teautil.Common.empty(teaException.message)) {
				commonResult.setCode(teaException.code);
				commonResult.setMessage(teaException.message);
			}

		} catch (Exception exception) {
			TeaException teaException = new TeaException(exception.getMessage(),
					exception);
			if (!com.aliyun.teautil.Common.empty(teaException.code)
					&& !com.aliyun.teautil.Common.empty(teaException.message)) {
				commonResult.setCode(teaException.code);
				commonResult.setMessage(teaException.message);
			}
		}
		return commonResult;
	}

	/**
	 *
	 * 获取企业accessToken(应用商店应用)
	 *
	 * @param clientSecret
	 *            clientSecret
	 * @param clientId
	 *            clientId
	 * @param code
	 *            code
	 * @param grantType
	 *            grantType
	 * @param refreshToken
	 *            refreshToken
	 *
	 * @return com.liuchink.chinkutils.dingtalk.common.DingTalkCommonResult
	 * @author liugang
	 * @since 2022/4/18 11:04
	 */
	public static DingTalkCommonResult<GetUserTokenResponse> userAccessToken(
			String clientSecret, String clientId, String code, String grantType,
			String refreshToken) {
		DingTalkCommonResult<GetUserTokenResponse> commonResult = new DingTalkCommonResult<>();
		try {
			com.aliyun.dingtalkoauth2_1_0.Client client = DingTalkCreateClient
					.createClient();
			GetUserTokenRequest getUserTokenRequest = new GetUserTokenRequest()
					.setClientSecret(clientSecret).setClientId(clientId)
					.setCode(code).setGrantType(grantType)
					.setRefreshToken(refreshToken);
			GetUserTokenResponse userToken = client
					.getUserToken(getUserTokenRequest);
			commonResult.setDate(userToken);
		} catch (TeaException teaException) {
			if (!com.aliyun.teautil.Common.empty(teaException.code)
					&& !com.aliyun.teautil.Common.empty(teaException.message)) {
				commonResult.setCode(teaException.code);
				commonResult.setMessage(teaException.message);
			}

		} catch (Exception exception) {
			TeaException teaException = new TeaException(exception.getMessage(),
					exception);
			if (!com.aliyun.teautil.Common.empty(teaException.code)
					&& !com.aliyun.teautil.Common.empty(teaException.message)) {
				commonResult.setCode(teaException.code);
				commonResult.setMessage(teaException.message);
			}
		}
		return commonResult;
	}

	/**
	 *
	 * 获取第三方应用授权企业的access_token
	 *
	 * @param accessKey
	 *            accessKey
	 * @param accessSecret
	 *            accessSecret
	 * @param suiteTicket
	 *            suiteTicket
	 * @param authCorpid
	 *            authCorpid
	 *
	 * @return com.liuchink.chinkutils.dingtalk.common.DingTalkCommonResult
	 * @author liugang
	 * @since 2022/4/18 11:04
	 */
	public static DingTalkCommonResult<OapiServiceGetCorpTokenResponse> getCorpToken(
			String accessKey, String accessSecret, String suiteTicket,
			String authCorpid) {
		DingTalkCommonResult<OapiServiceGetCorpTokenResponse> commonResult = new DingTalkCommonResult<>();
		try {
			DefaultDingTalkClient client = new DefaultDingTalkClient(
					"https://oapi.dingtalk.com/service/get_corp_token");
			OapiServiceGetCorpTokenRequest oapiServiceGetCorpTokenRequest = new OapiServiceGetCorpTokenRequest();
			oapiServiceGetCorpTokenRequest.setAuthCorpid(authCorpid);
			OapiServiceGetCorpTokenResponse oapiServiceGetCorpTokenResponse = client
					.execute(oapiServiceGetCorpTokenRequest, accessKey,
							accessSecret, suiteTicket);
			commonResult.setDate(oapiServiceGetCorpTokenResponse);
		} catch (TeaException teaException) {
			if (!com.aliyun.teautil.Common.empty(teaException.code)
					&& !com.aliyun.teautil.Common.empty(teaException.message)) {
				commonResult.setCode(teaException.code);
				commonResult.setMessage(teaException.message);
			}

		} catch (Exception exception) {
			TeaException teaException = new TeaException(exception.getMessage(),
					exception);
			if (!com.aliyun.teautil.Common.empty(teaException.code)
					&& !com.aliyun.teautil.Common.empty(teaException.message)) {
				commonResult.setCode(teaException.code);
				commonResult.setMessage(teaException.message);
			}
		}
		return commonResult;
	}

	/**
	 *
	 * 获取第三方应用授权企业的access_token
	 *
	 * @param corpid
	 *            corpid
	 * @param corpsecret
	 *            corpsecret
	 *
	 * @return com.liuchink.chinkutils.dingtalk.common.DingTalkCommonResult
	 * @author liugang
	 * @since 2022/4/18 11:04
	 */
	public static DingTalkCommonResult<OapiSsoGettokenResponse> getToken(
			String corpid, String corpsecret) {
		DingTalkCommonResult<OapiSsoGettokenResponse> commonResult = new DingTalkCommonResult<>();
		try {
			DingTalkClient client = new DefaultDingTalkClient(
					"https://oapi.dingtalk.com/sso/gettoken");
			OapiSsoGettokenRequest oapiSsoGettokenRequest = new OapiSsoGettokenRequest();
			oapiSsoGettokenRequest.setHttpMethod("GET");
			oapiSsoGettokenRequest.setCorpid(corpid);
			oapiSsoGettokenRequest.setCorpsecret(corpsecret);
			OapiSsoGettokenResponse oapiServiceGetCorpTokenResponse = client
					.execute(oapiSsoGettokenRequest);
			commonResult.setDate(oapiServiceGetCorpTokenResponse);
		} catch (TeaException teaException) {
			if (!com.aliyun.teautil.Common.empty(teaException.code)
					&& !com.aliyun.teautil.Common.empty(teaException.message)) {
				commonResult.setCode(teaException.code);
				commonResult.setMessage(teaException.message);
			}

		} catch (Exception exception) {
			TeaException teaException = new TeaException(exception.getMessage(),
					exception);
			if (!com.aliyun.teautil.Common.empty(teaException.code)
					&& !com.aliyun.teautil.Common.empty(teaException.message)) {
				commonResult.setCode(teaException.code);
				commonResult.setMessage(teaException.message);
			}
		}
		return commonResult;
	}
}
