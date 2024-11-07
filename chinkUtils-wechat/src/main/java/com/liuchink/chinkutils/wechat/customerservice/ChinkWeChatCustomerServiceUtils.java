package com.liuchink.chinkutils.wechat.customerservice;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.wechat.common.ChinkWeChatSendRequestUtils;
import com.liuchink.chinkutils.wechat.common.bean.ErrorInfo;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;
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
	 * @param weChatKfAccountReq
	 *            weChatKfAccountReq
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
			WeChatKfAccountReq weChatKfAccountReq) throws IOException,
			NoSuchAlgorithmException, KeyManagementException,
			InstantiationException, IllegalAccessException {
		String url = "https://api.weixin.qq.com/customservice/WeChatKfAccount/add?access_token="
				+ accessToken;
		String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(weChatKfAccountReq);
		return ChinkWeChatSendRequestUtils
				.sendPostRequest(WeChatCommonResp.class, url, postValue,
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
	public static WeChatKfListResp listAccount(String accessToken)
			throws IOException, NoSuchAlgorithmException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		String url = "https://api.weixin.qq.com/cgi-bin/customservic/getkflist?access_token="
				+ accessToken;
		return ChinkWeChatSendRequestUtils.sendGetRequest(WeChatKfListResp.class, url,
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
	public static WeChatKfOnlineListResp getOnlineKfList(String accessToken)
			throws IOException, NoSuchAlgorithmException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		String url = "https://api.weixin.qq.com/cgi-bin/customservice/getonlinekflist?access_token="
				+ accessToken;
		return ChinkWeChatSendRequestUtils.sendGetRequest(WeChatKfOnlineListResp.class,
				url, "<chink工具包-客服模块-获取所有在线客服>");
	}

	/**
	 * 设置客服信息
	 *
	 * @param accessToken
	 *            accessToken
	 * @param weChatKfAccountReq
	 *            weChatKfAccountReq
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
			WeChatKfAccountReq weChatKfAccountReq) throws IOException,
			NoSuchAlgorithmException, KeyManagementException,
			InstantiationException, IllegalAccessException {
		String url = "https://api.weixin.qq.com/customservice/WeChatKfAccount/update?access_token="
				+ accessToken;
		String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(weChatKfAccountReq);
		return ChinkWeChatSendRequestUtils
				.sendPostRequest(WeChatCommonResp.class, url, postValue,
						"<chink工具包-客服模块-设置客服信息>")
				.getErrorInfo();
	}

	/**
	 * 删除客服
	 *
	 * @param accessToken
	 *            accessToken
	 * @param weChatKfAccountReq
	 *            weChatKfAccountReq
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
			WeChatKfAccountReq weChatKfAccountReq) throws IOException,
			NoSuchAlgorithmException, KeyManagementException,
			InstantiationException, IllegalAccessException {
		String url = "https://api.weixin.qq.com/customservice/WeChatKfAccount/del?access_token="
				+ accessToken + "&kf_account=" + weChatKfAccountReq.getKfAccount();
		return ChinkWeChatSendRequestUtils
				.sendGetRequest(WeChatCommonResp.class, url, "<chink工具包-客服模块-删除客服>")
				.getErrorInfo();
	}

	/**
	 * 邀请绑定客服帐号
	 *
	 * @param accessToken
	 *            accessToken
	 * @param weChatKfAccountReq
	 *            weChatKfAccountReq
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
			WeChatKfAccountReq weChatKfAccountReq) throws IOException,
			NoSuchAlgorithmException, KeyManagementException,
			InstantiationException, IllegalAccessException {
		String url = "https://api.weixin.qq.com/customservice/WeChatKfAccount/inviteworker?access_token="
				+ accessToken;
		String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(weChatKfAccountReq);
		return ChinkWeChatSendRequestUtils
				.sendPostRequest(WeChatCommonResp.class, url, postValue,
						"<chink工具包-客服模块-邀请绑定客服帐号>")
				.getErrorInfo();
	}

	/**
	 * 上传客服头像
	 *
	 * @param accessToken
	 *            accessToken
	 * @param weChatKfAccountReq
	 *            weChatKfAccountReq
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
			WeChatKfAccountReq weChatKfAccountReq) throws IOException,
			NoSuchAlgorithmException, KeyManagementException,
			InstantiationException, IllegalAccessException {
		String url = "https://api.weixin.qq.com/customservice/WeChatKfAccount/uploadheadimg?access_token="
				+ accessToken + "&kf_account=WeChatKfAccountReq;";
		String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(weChatKfAccountReq);
		return ChinkWeChatSendRequestUtils
				.sendPostRequest(WeChatCommonResp.class, url, postValue,
						"<chink工具包-客服模块-上传客服头像>")
				.getErrorInfo();
	}

	/**
	 * 获取聊天记录
	 *
	 * @param accessToken
	 *            accessToken
	 * @param weChatMessageListReq
	 *            weChatMessageListReq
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
	public static WeChatRecordListResp getMsgList(String accessToken,
												  WeChatMessageListReq weChatMessageListReq) throws IOException,
			NoSuchAlgorithmException, KeyManagementException,
			InstantiationException, IllegalAccessException {
		String url = "https://api.weixin.qq.com/customservice/msgrecord/getmsglist?access_token="
				+ accessToken;
		String postValue = ChinkFastJson2Utils
				.toJsonStringByNoNull(weChatMessageListReq);
		return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatRecordListResp.class,
				url, postValue, "<chink工具包-客服模块-获取聊天记录>");
	}

	/**
	 * 创建会话
	 *
	 * @param accessToken
	 *            accessToken
	 * @param weChatKfAccountReq
	 *            weChatKfAccountReq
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
			WeChatKfAccountReq weChatKfAccountReq) throws IOException,
			NoSuchAlgorithmException, KeyManagementException,
			InstantiationException, IllegalAccessException {
		String url = "https://api.weixin.qq.com/customservice/kfsession/create?access_token="
				+ accessToken;
		String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(weChatKfAccountReq);
		return ChinkWeChatSendRequestUtils
				.sendPostRequest(WeChatCommonResp.class, url, postValue,
						"<chink工具包-客服模块-创建会话>")
				.getErrorInfo();
	}

}
