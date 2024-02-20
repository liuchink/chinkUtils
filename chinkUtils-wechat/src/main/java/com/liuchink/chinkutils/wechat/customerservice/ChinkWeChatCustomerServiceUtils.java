package com.liuchink.chinkutils.wechat.customerservice;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.wechat.common.ChinkWeChatSendRequestUtils;
import com.liuchink.chinkutils.wechat.common.bean.ErrorInfo;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResponse;
import com.liuchink.chinkutils.wechat.customerservice.bean.*;

import lombok.extern.slf4j.Slf4j;

/**
 * 微信客服消息处理类
 *
 * @author liugang
 * @since 2017/6/5 14:32
 */
@Slf4j
public final class ChinkWeChatCustomerServiceUtils {

	private ChinkWeChatCustomerServiceUtils() {

	}

	/**
	 * 添加客服
	 *
	 * @param accessToken
	 *            accessToken
	 * @param weChatKfAccount
	 *            weChatKfAccount
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @throws InstantiationException
	 *             InstantiationException
	 * @throws IllegalAccessException
	 *             IllegalAccessException
	 * @return com.liuchink.chinkutils.wechat.error.bean.ErrorInfo
	 * @author liugang
	 * @since 2018/6/27 13:00
	 */
	public static ErrorInfo addAccount(String accessToken,
			WeChatKfAccount weChatKfAccount) throws IOException,
			NoSuchAlgorithmException, KeyManagementException,
			InstantiationException, IllegalAccessException {
		String url = "https://api.weixin.qq.com/customservice/WeChatKfAccount/add?access_token="
				+ accessToken;
		String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(weChatKfAccount);
		return ChinkWeChatSendRequestUtils
				.sendPostRequest(WeChatCommonResponse.class, url, postValue,
						"<chink工具包-客服模块-添加客服>")
				.getErrorInfo();
	}

	/**
	 * 获取客服基本信息
	 *
	 * @param accessToken
	 *            accessToken
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @throws InstantiationException
	 *             InstantiationException
	 * @throws IllegalAccessException
	 *             IllegalAccessException
	 * @return com.liuchink.chinkutils.wechat.customerservice.bean.KfList
	 * @author liugang
	 * @since 2018/6/29 15:49
	 */
	public static WeChatKfList listAccount(String accessToken)
			throws IOException, NoSuchAlgorithmException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		String url = "https://api.weixin.qq.com/cgi-bin/customservic/getkflist?access_token="
				+ accessToken;
		return ChinkWeChatSendRequestUtils.sendGetRequest(WeChatKfList.class, url,
				"<chink工具包-客服模块-获取客服基本信息>");
	}

	/**
	 * 获取所有在线客服
	 *
	 * @param accessToken
	 *            accessToken
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @throws InstantiationException
	 *             InstantiationException
	 * @throws IllegalAccessException
	 *             IllegalAccessException
	 * @return com.liuchink.chinkutils.wechat.customerservice.bean.KfOnlineList
	 * @author liugang
	 * @since 2018/7/6 15:02
	 */
	public static WeChatKfOnlineList getOnlineKfList(String accessToken)
			throws IOException, NoSuchAlgorithmException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		String url = "https://api.weixin.qq.com/cgi-bin/customservice/getonlinekflist?access_token="
				+ accessToken;
		return ChinkWeChatSendRequestUtils.sendGetRequest(WeChatKfOnlineList.class,
				url, "<chink工具包-客服模块-获取所有在线客服>");
	}

	/**
	 * 设置客服信息
	 *
	 * @param accessToken
	 *            accessToken
	 * @param weChatKfAccount
	 *            weChatKfAccount
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @throws InstantiationException
	 *             InstantiationException
	 * @throws IllegalAccessException
	 *             IllegalAccessException
	 * @return com.liuchink.chinkutils.wechat.error.bean.ErrorInfo
	 * @author liugang
	 * @since 2018/6/27 13:00
	 */
	public static ErrorInfo updateAccount(String accessToken,
			WeChatKfAccount weChatKfAccount) throws IOException,
			NoSuchAlgorithmException, KeyManagementException,
			InstantiationException, IllegalAccessException {
		String url = "https://api.weixin.qq.com/customservice/WeChatKfAccount/update?access_token="
				+ accessToken;
		String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(weChatKfAccount);
		return ChinkWeChatSendRequestUtils
				.sendPostRequest(WeChatCommonResponse.class, url, postValue,
						"<chink工具包-客服模块-设置客服信息>")
				.getErrorInfo();
	}

	/**
	 * 删除客服
	 *
	 * @param accessToken
	 *            accessToken
	 * @param weChatKfAccount
	 *            weChatKfAccount
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @throws InstantiationException
	 *             InstantiationException
	 * @throws IllegalAccessException
	 *             IllegalAccessException
	 * @return com.liuchink.chinkutils.wechat.error.bean.ErrorInfo
	 * @author liugang
	 * @since 2018/6/27 13:00
	 */
	public static ErrorInfo delAccount(String accessToken,
			WeChatKfAccount weChatKfAccount) throws IOException,
			NoSuchAlgorithmException, KeyManagementException,
			InstantiationException, IllegalAccessException {
		String url = "https://api.weixin.qq.com/customservice/WeChatKfAccount/del?access_token="
				+ accessToken + "&kf_account=" + weChatKfAccount.getKfAccount();
		return ChinkWeChatSendRequestUtils
				.sendGetRequest(WeChatCommonResponse.class, url, "<chink工具包-客服模块-删除客服>")
				.getErrorInfo();
	}

	/**
	 * 邀请绑定客服帐号
	 *
	 * @param accessToken
	 *            accessToken
	 * @param weChatKfAccount
	 *            weChatKfAccount
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @throws InstantiationException
	 *             InstantiationException
	 * @throws IllegalAccessException
	 *             IllegalAccessException
	 * @return com.liuchink.chinkutils.wechat.error.bean.ErrorInfo
	 * @author liugang
	 * @since 2018/6/27 13:00
	 */
	public static ErrorInfo inviteWorker(String accessToken,
			WeChatKfAccount weChatKfAccount) throws IOException,
			NoSuchAlgorithmException, KeyManagementException,
			InstantiationException, IllegalAccessException {
		String url = "https://api.weixin.qq.com/customservice/WeChatKfAccount/inviteworker?access_token="
				+ accessToken;
		String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(weChatKfAccount);
		return ChinkWeChatSendRequestUtils
				.sendPostRequest(WeChatCommonResponse.class, url, postValue,
						"<chink工具包-客服模块-邀请绑定客服帐号>")
				.getErrorInfo();
	}

	/**
	 * 上传客服头像
	 *
	 * @param accessToken
	 *            accessToken
	 * @param weChatKfAccount
	 *            weChatKfAccount
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @throws InstantiationException
	 *             InstantiationException
	 * @throws IllegalAccessException
	 *             IllegalAccessException
	 * @return com.liuchink.chinkutils.wechat.error.bean.ErrorInfo
	 * @author liugang
	 * @since 2018/6/27 13:00
	 */
	public static ErrorInfo uploadHeadImg(String accessToken,
			WeChatKfAccount weChatKfAccount) throws IOException,
			NoSuchAlgorithmException, KeyManagementException,
			InstantiationException, IllegalAccessException {
		String url = "https://api.weixin.qq.com/customservice/WeChatKfAccount/uploadheadimg?access_token="
				+ accessToken + "&kf_account=WeChatKfAccount;";
		String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(weChatKfAccount);
		return ChinkWeChatSendRequestUtils
				.sendPostRequest(WeChatCommonResponse.class, url, postValue,
						"<chink工具包-客服模块-上传客服头像>")
				.getErrorInfo();
	}

	/**
	 * 获取聊天记录
	 *
	 * @param accessToken
	 *            accessToken
	 * @param weChatMessageList
	 *            weChatMessageList
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @throws InstantiationException
	 *             InstantiationException
	 * @throws IllegalAccessException
	 *             IllegalAccessException
	 * @return com.liuchink.chinkutils.wechat.customerservice.bean.RecordList
	 * @author liugang
	 * @since 2018/6/27 13:42
	 */
	public static WeChatRecordList getMsgList(String accessToken,
			WeChatMessageList weChatMessageList) throws IOException,
			NoSuchAlgorithmException, KeyManagementException,
			InstantiationException, IllegalAccessException {
		String url = "https://api.weixin.qq.com/customservice/msgrecord/getmsglist?access_token="
				+ accessToken;
		String postValue = ChinkFastJson2Utils
				.toJsonStringByNoNull(weChatMessageList);
		return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatRecordList.class,
				url, postValue, "<chink工具包-客服模块-获取聊天记录>");
	}

	/**
	 * 创建会话
	 *
	 * @param accessToken
	 *            accessToken
	 * @param weChatKfAccount
	 *            weChatKfAccount
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @throws InstantiationException
	 *             InstantiationException
	 * @throws IllegalAccessException
	 *             IllegalAccessException
	 * @return com.liuchink.chinkutils.wechat.error.bean.ErrorInfo
	 * @author liugang
	 * @since 2018/7/6 15:08
	 */
	public static ErrorInfo createSession(String accessToken,
			WeChatKfAccount weChatKfAccount) throws IOException,
			NoSuchAlgorithmException, KeyManagementException,
			InstantiationException, IllegalAccessException {
		String url = "https://api.weixin.qq.com/customservice/kfsession/create?access_token="
				+ accessToken;
		String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(weChatKfAccount);
		return ChinkWeChatSendRequestUtils
				.sendPostRequest(WeChatCommonResponse.class, url, postValue,
						"<chink工具包-客服模块-创建会话>")
				.getErrorInfo();
	}

}
