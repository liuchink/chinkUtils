package com.liuchink.chinkutils.wechat.coupon;


import java.io.File;
import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Map;

import com.google.common.collect.Maps;
import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.wechat.common.ChinkWeChatSendRequestUtils;
import com.liuchink.chinkutils.wechat.common.bean.ErrorInfo;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResponse;
import com.liuchink.chinkutils.wechat.coupon.bean.category.CategoryResult;
import com.liuchink.chinkutils.wechat.coupon.bean.coupon.WeChatCoupon;
import com.liuchink.chinkutils.wechat.coupon.bean.qrcode.QrCode;
import com.liuchink.chinkutils.wechat.coupon.result.*;
import com.liuchink.chinkutils.wechat.material.ChinkWeChatMaterialUtils;
import com.liuchink.chinkutils.wechat.material.result.WeChatMaterialUrlResult;

import lombok.extern.slf4j.Slf4j;

/**
 * 微信卡券
 *
 * @author liugang
 * @since 2018/6/25 16:22
 */
@Slf4j
public class ChinkWeChatCouponUtils {

	private ChinkWeChatCouponUtils() {

	}

	/**
	 * 上传卡券图片
	 *
	 * @param accessToken
	 *            accessToken
	 * @param file
	 *            file
	 * @throws IllegalAccessException
	 *             IllegalAccessException
	 * @throws InstantiationException
	 *             InstantiationException
	 * @return com.liuchink.chinkutils.wechat.coupon.result.CouponImageResult
	 * @author liugang
	 * @since 2019/6/26 13:32
	 */
	public static CouponImageResult uploadCouponImage(String accessToken,
													  File file)
			throws IllegalAccessException, InstantiationException, IOException {
		CouponImageResult couponImageResult = new CouponImageResult();
		WeChatMaterialUrlResult weChatMaterialUrlResult = ChinkWeChatMaterialUtils
				.uploadImageForUrl(accessToken, file);
		couponImageResult.setErrorInfo(weChatMaterialUrlResult.getErrorInfo());
		couponImageResult.setUrl(weChatMaterialUrlResult.getUrl());
		return couponImageResult;
	}

	/**
	 * 创建卡券
	 *
	 * @param weChatCoupon
	 *            weChatCoupon
	 * @param accessToken
	 *            accessToken
	 * @throws IOException
	 *             IOException
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @throws InstantiationException
	 *             InstantiationException
	 * @throws IllegalAccessException
	 *             IllegalAccessException
	 * @return com.liuchink.chinkutils.wechat.coupon.result.CreateCouponResult
	 * @author liugang
	 * @since 2018/6/25 16:24
	 */
	public static CreateCouponResult createCoupon(String accessToken,
												  WeChatCoupon weChatCoupon) throws IOException,
			NoSuchAlgorithmException, KeyManagementException,
			InstantiationException, IllegalAccessException {
		String url = "https://api.weixin.qq.com/card/create?access_token="
				+ accessToken;
		String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(weChatCoupon);
		return ChinkWeChatSendRequestUtils.sendPostRequest(
				CreateCouponResult.class, url, postValue, "<chink工具包-卡券模块-创建卡券>");
	}

	/**
	 * 设置买单
	 *
	 * @param accessToken
	 *            accessToken
	 * @param cardId
	 *            卡片ID
	 * @param isOpen
	 *            isOpen
	 * @throws IOException
	 *             IOException
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @throws InstantiationException
	 *             InstantiationException
	 * @throws IllegalAccessException
	 *             IllegalAccessException
	 * @return com.liuchink.chinkutils.wechat.error.bean.WeChatErrorInfo
	 * @author liugang
	 * @since 2018/7/17 10:16
	 */
	public static ErrorInfo setPayCell(String accessToken, String cardId,
									   boolean isOpen) throws IOException, NoSuchAlgorithmException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		String url = "https://api.weixin.qq.com/card/paycell/set?access_token="
				+ accessToken;
		Map<String, Object> map = Maps.newHashMap();
		map.put("card_id", cardId);
		map.put("is_open", isOpen);
		String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(map);
		return ChinkWeChatSendRequestUtils
				.sendPostRequest(WeChatCommonResponse.class, url, postValue,
						"<chink工具包-卡券模块-设置买单>")
				.getErrorInfo();
	}

	/**
	 * 设置自助核销
	 *
	 * @param accessToken
	 *            accessToken
	 * @param cardId
	 *            卡片ID
	 * @param isOpen
	 *            isOpen
	 * @param needRemarkAmount
	 *            needRemarkAmount
	 * @param needVerifyCod
	 *            needVerifyCod
	 * @throws IOException
	 *             IOException
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @throws InstantiationException
	 *             InstantiationException
	 * @throws IllegalAccessException
	 *             IllegalAccessException
	 * @return com.liuchink.chinkutils.wechat.error.bean.WeChatErrorInfo
	 * @author liugang
	 * @since 2018/7/17 10:16
	 */
	public static ErrorInfo selfConsumeCell(String accessToken, String cardId,
			boolean isOpen, boolean needVerifyCod, boolean needRemarkAmount)
			throws IOException, NoSuchAlgorithmException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		String url = "https://api.weixin.qq.com/card/selfconsumecell/set?access_token="
				+ accessToken;
		Map<String, Object> map = Maps.newHashMap();
		map.put("card_id", cardId);
		map.put("is_open", isOpen);
		map.put("need_verify_cod", needVerifyCod);
		map.put("need_remark_amount", needRemarkAmount);
		String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(map);
		return ChinkWeChatSendRequestUtils
				.sendPostRequest(WeChatCommonResponse.class, url, postValue,
						"<chink工具包-卡券模块-设置自助核销>")
				.getErrorInfo();
	}

	/**
	 * 创建惠券二维码
	 *
	 * @param accessToken
	 *            accessToken
	 * @param qrCode
	 *            qrcode
	 * @throws IOException
	 *             IOException
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @throws InstantiationException
	 *             InstantiationException
	 * @throws IllegalAccessException
	 *             IllegalAccessException
	 * @return com.liuchink.chinkutils.wechat.coupon.result.QrCodeResult
	 * @author liugang
	 * @since 2018/6/29 11:11
	 */
	public static QrCodeResult createQrCode(String accessToken, QrCode qrCode)
			throws IOException, NoSuchAlgorithmException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		String url = "https://api.weixin.qq.com/card/qrcode/create?access_token="
				+ accessToken;
		String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(qrCode);
		return ChinkWeChatSendRequestUtils.sendPostRequest(QrCodeResult.class, url,
				postValue, "<chink工具包-卡券模块-创建惠券二维码>");
	}

	/**
	 * 导入卡券code接口
	 *
	 * @param accessToken
	 *            accessToken
	 * @param cardId
	 *            cardId
	 * @param listCode
	 *            listCode
	 * @throws IOException
	 *             IOException
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @throws InstantiationException
	 *             InstantiationException
	 * @throws IllegalAccessException
	 *             IllegalAccessException
	 * @return com.liuchink.chinkutils.wechat.coupon.result.ImportCodeResult
	 * @author liugang
	 * @since 2019/6/29 16:00
	 */
	public static ImportCodeResult importCode(String accessToken, String cardId,
											  List<String> listCode) throws NoSuchAlgorithmException, IOException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		String url = "http://api.weixin.qq.com/card/code/deposit?access_token="
				+ accessToken;
		Map<String, Object> map = Maps.newHashMap();
		map.put("card_id", cardId);
		map.put("code", listCode);
		String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(map);
		return ChinkWeChatSendRequestUtils.sendPostRequest(ImportCodeResult.class,
				url, postValue, "<chink工具包-卡券模块-导入卡券code>");
	}

	/**
	 * 查询导入code数目接口
	 *
	 * @param accessToken
	 *            accessToken
	 * @param cardId
	 *            cardId
	 * @throws IOException
	 *             IOException
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @throws InstantiationException
	 *             InstantiationException
	 * @throws IllegalAccessException
	 *             IllegalAccessException
	 * @return com.liuchink.chinkutils.wechat.coupon.result.FindImportCodeResult
	 * @author liugang
	 * @since 2019/6/29 16:00
	 */
	public static FindImportCodeResult findImportCode(String accessToken,
													  String cardId) throws NoSuchAlgorithmException, IOException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		String url = "http://api.weixin.qq.com/card/code/getdepositcount?access_token="
				+ accessToken;
		Map<String, String> map = Maps.newHashMap();
		map.put("card_id", cardId);
		String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(map);
		return ChinkWeChatSendRequestUtils.sendPostRequest(
				FindImportCodeResult.class, url, postValue,
				"<chink工具包-卡券模块-查询导入code数目>");
	}

	/**
	 * 核查code接
	 *
	 * @param accessToken
	 *            accessToken
	 * @param cardId
	 *            cardId
	 * @param listCode
	 *            listCode
	 * @throws IOException
	 *             IOException
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @throws InstantiationException
	 *             InstantiationException
	 * @throws IllegalAccessException
	 *             IllegalAccessException
	 * @return com.liuchink.chinkutils.wechat.coupon.result.CheckImportCodeResult
	 * @author liugang
	 * @since 2019/6/29 16:00
	 */
	public static CheckImportCodeResult checkImportCode(String accessToken,
			String cardId, List<String> listCode)
			throws NoSuchAlgorithmException, IOException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		String url = "http://api.weixin.qq.com/card/code/checkcode?access_token="
				+ accessToken;
		Map<String, Object> map = Maps.newHashMap();
		map.put("card_id", cardId);
		map.put("code", listCode);
		String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(map);
		return ChinkWeChatSendRequestUtils.sendPostRequest(
				CheckImportCodeResult.class, url, postValue,
				"<chink工具包-卡券模块-核查code>");
	}

	/**
	 * 图文消息群发卡券
	 *
	 * @param accessToken
	 *            accessToken
	 * @param cardId
	 *            cardId
	 * @throws IOException
	 *             IOException
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @throws InstantiationException
	 *             InstantiationException
	 * @throws IllegalAccessException
	 *             IllegalAccessException
	 * @return com.liuchink.chinkutils.wechat.error.bean.WeChatErrorInfo
	 * @author liugang
	 * @since 2018/7/17 11:37
	 */
	public static ErrorInfo sendMpNews(String accessToken, String cardId)
			throws IOException, NoSuchAlgorithmException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		String url = "https://api.weixin.qq.com/card/mpnews/gethtml?access_token="
				+ accessToken;
		Map<String, Object> map = Maps.newHashMap();
		map.put("card_id", cardId);
		String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(map);
		return ChinkWeChatSendRequestUtils
				.sendPostRequest(WeChatCommonResponse.class, url, postValue,
						"<chink工具包-卡券模块-图文发送卡券>")
				.getErrorInfo();
	}

	/**
	 * 设置测试白名单
	 *
	 * @param accessToken
	 *            accessToken
	 * @param userId
	 *            userId
	 * @param listOpenId
	 *            listOpenId
	 * @throws IOException
	 *             IOException
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @throws InstantiationException
	 *             InstantiationException
	 * @throws IllegalAccessException
	 *             IllegalAccessException
	 * @return com.liuchink.chinkutils.wechat.error.bean.WeChatErrorInfo
	 * @author liugang
	 * @since 2018/7/17 11:52
	 */
	public static ErrorInfo testwhitelist(String accessToken,
			List<String> listOpenId, List<String> userId) throws IOException,
			NoSuchAlgorithmException, KeyManagementException,
			InstantiationException, IllegalAccessException {
		String url = "https://api.weixin.qq.com/card/testwhitelist/set?access_token="
				+ accessToken;
		Map<String, List<String>> map = Maps.newHashMap();
		map.put("openid", listOpenId);
		map.put("username", userId);
		String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(map);
		return ChinkWeChatSendRequestUtils
				.sendPostRequest(WeChatCommonResponse.class, url, postValue,
						"<chink工具包-卡券模块-设置测试白名单>")
				.getErrorInfo();
	}

	/**
	 * 查询核销Code接口
	 *
	 * @param accessToken
	 *            accessToken
	 * @param code
	 *            code
	 * @param cardId
	 *            cardId
	 * @param checkConsume
	 *            checkConsume
	 * @throws IOException
	 *             IOException
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @throws InstantiationException
	 *             InstantiationException
	 * @throws IllegalAccessException
	 *             IllegalAccessException
	 * @return com.liuchink.chinkutils.wechat.coupon.result.FindCouponCodeResult
	 * @author liugang
	 * @since 2019/6/30 13:24
	 */
	public static FindCouponCodeResult findCouponCode(String accessToken,
			String cardId, String code, boolean checkConsume)
			throws IOException, NoSuchAlgorithmException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		String url = "https://api.weixin.qq.com/card/code/get?access_token="
				+ accessToken;
		Map<String, Object> map = Maps.newHashMap();
		map.put("card_id", cardId);
		map.put("code", code);
		map.put("check_consume", checkConsume);
		String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(map);
		return ChinkWeChatSendRequestUtils.sendPostRequest(
				FindCouponCodeResult.class, url, postValue,
				"<chink工具包-卡券模块-线下核销-查询Code接口>");
	}

	/**
	 * 核销Code
	 *
	 * @param accessToken
	 *            accessToken
	 * @param cardId
	 *            cardId
	 * @param code
	 *            code
	 * @throws IOException
	 *             IOException
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @throws InstantiationException
	 *             InstantiationException
	 * @throws IllegalAccessException
	 *             IllegalAccessException
	 * @return com.liuchink.chinkutils.wechat.coupon.result.DestroyCouponCodeResult
	 * @author liugang
	 * @since 2019/6/30 13:30
	 */
	public static DestroyCouponCodeResult destoryCouponCode(String accessToken,
			String cardId, String code) throws IOException,
			NoSuchAlgorithmException, KeyManagementException,
			InstantiationException, IllegalAccessException {
		String url = "https://api.weixin.qq.com/card/code/consume?access_token="
				+ accessToken;
		Map<String, Object> map = Maps.newHashMap();
		map.put("card_id", cardId);
		map.put("code", code);
		String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(map);
		return ChinkWeChatSendRequestUtils.sendPostRequest(
				DestroyCouponCodeResult.class, url, postValue,
				"<chink工具包-卡券模块-线下核销-核销Code接口>");
	}

	/**
	 * 获取用户已领取卡券接口
	 *
	 * @param accessToken
	 *            accessToken
	 * @param cardId
	 *            cardId
	 * @param openId
	 *            openId
	 * @throws IOException
	 *             IOException
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @throws InstantiationException
	 *             InstantiationException
	 * @throws IllegalAccessException
	 *             IllegalAccessException
	 * @return com.liuchink.chinkutils.wechat.coupon.result.GetUserCouponResult
	 * @author liugang
	 * @since 2019/7/1 20:30
	 */
	public static GetUserCouponResult getUserCoupon(String accessToken,
			String cardId, String openId) throws IOException,
			NoSuchAlgorithmException, KeyManagementException,
			InstantiationException, IllegalAccessException {
		String url = "https://api.weixin.qq.com/card/user/getcardlist?access_token="
				+ accessToken;
		Map<String, Object> map = Maps.newHashMap();
		map.put("card_id", cardId);
		map.put("openid", openId);
		String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(map);
		return ChinkWeChatSendRequestUtils.sendPostRequest(
				GetUserCouponResult.class, url, postValue,
				"<chink工具包-卡券模块-获取用户已领取卡券接口>");
	}

	/**
	 * 查看卡券详情
	 *
	 * @param accessToken
	 *            accessToken
	 * @param cardId
	 *            cardId
	 * @throws IOException
	 *             IOException
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @throws InstantiationException
	 *             InstantiationException
	 * @throws IllegalAccessException
	 *             IllegalAccessException
	 * @return com.liuchink.chinkutils.wechat.coupon.result.CouponDetailResult
	 * @author liugang
	 * @since 2019/7/1 20:35
	 */
	public static CouponDetailResult getCouponDetail(String accessToken,
			String cardId) throws IOException, NoSuchAlgorithmException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		String url = "https://api.weixin.qq.com/card/get?access_token="
				+ accessToken;
		Map<String, Object> map = Maps.newHashMap();
		map.put("card_id", cardId);
		String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(map);
		return ChinkWeChatSendRequestUtils.sendPostRequest(
				CouponDetailResult.class, url, postValue,
				"<chink工具包-卡券模块-查看卡券详情>");
	}

	/**
	 * 批量查询卡券列表
	 *
	 * @param accessToken
	 *            accessToken
	 * @param offset
	 *            offset
	 * @param count
	 *            count
	 * @param listStatus
	 *            listStatus
	 * @throws IOException
	 *             IOException
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @throws InstantiationException
	 *             InstantiationException
	 * @throws IllegalAccessException
	 *             IllegalAccessException
	 * @return com.liuchink.chinkutils.wechat.coupon.result.BatchCouponListResult
	 * @author liugang
	 * @since 2019/7/1 20:43
	 */
	public static BatchCouponListResult batchCouponList(String accessToken,
			int offset, int count, List<String> listStatus) throws IOException,
			NoSuchAlgorithmException, KeyManagementException,
			InstantiationException, IllegalAccessException {
		String url = "https://api.weixin.qq.com/card/batchget?access_token="
				+ accessToken;
		Map<String, Object> map = Maps.newHashMap();
		map.put("offset", offset);
		map.put("count", count);
		map.put("status_list", listStatus);
		String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(map);
		return ChinkWeChatSendRequestUtils.sendPostRequest(
				BatchCouponListResult.class, url, postValue,
				"<chink工具包-卡券模块-批量查询卡券列表>");
	}

	/**
	 * 修改卡券信息
	 *
	 * @param accessToken
	 *            accessToken
	 * @throws IOException
	 *             IOException
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @throws InstantiationException
	 *             InstantiationException
	 * @throws IllegalAccessException
	 *             IllegalAccessException
	 * @return com.liuchink.chinkutils.wechat.coupon.result.UpdateCouponResult
	 * @author liugang
	 * @since 2018/7/24 9:20
	 */
	public static UpdateCouponResult updateCoupon(String accessToken,
			WeChatCoupon weChatCoupon) throws IOException,
			NoSuchAlgorithmException, KeyManagementException,
			InstantiationException, IllegalAccessException {
		String url = "https://api.weixin.qq.com/card/update?access_token="
				+ accessToken;
		String postValue = ChinkFastJson2Utils
				.toJsonStringByNoNull(weChatCoupon.getWeChatCouponCard());
		return ChinkWeChatSendRequestUtils.sendPostRequest(
				UpdateCouponResult.class, url, postValue,
				"<chink工具包-卡券模块-修改卡券信息>");
	}

	/**
	 * 修改库存接口
	 *
	 * @param accessToken
	 *            accessToken
	 * @param cardId
	 *            cardId
	 * @param increaseStockValue
	 *            increaseStockValue
	 * @param reduceStockValue
	 *            reduceStockValue
	 * @throws IOException
	 *             IOException
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @throws InstantiationException
	 *             InstantiationException
	 * @throws IllegalAccessException
	 *             IllegalAccessException
	 * @return com.liuchink.chinkutils.wechat.error.bean.WeChatErrorInfo
	 * @author liugang
	 * @since 2019/7/1 20:55
	 */
	public static ErrorInfo modifyCouponStock(String accessToken, String cardId,
			int increaseStockValue, int reduceStockValue) throws IOException,
			NoSuchAlgorithmException, KeyManagementException,
			InstantiationException, IllegalAccessException {
		String url = "https://api.weixin.qq.com/card/modifystock?access_token="
				+ accessToken;
		Map<String, Object> map = Maps.newHashMap();
		map.put("card_id", cardId);
		map.put("increase_stock_value", increaseStockValue);
		map.put("reduce_stock_value", reduceStockValue);
		String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(map);
		return ChinkWeChatSendRequestUtils
				.sendPostRequest(WeChatCommonResponse.class, url, postValue,
						"<chink工具包-卡券模块-修改库存接口>")
				.getErrorInfo();
	}

	/**
	 * 更改Code接口
	 *
	 * @param accessToken
	 *            accessToken
	 * @param cardId
	 *            cardId
	 * @param code
	 *            code
	 * @param newCode
	 *            newCode
	 * @throws IOException
	 *             IOException
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @throws InstantiationException
	 *             InstantiationException
	 * @throws IllegalAccessException
	 *             IllegalAccessException
	 * @return com.liuchink.chinkutils.wechat.error.bean.WeChatErrorInfo
	 * @author liugang
	 * @since 2019/7/1 20:57
	 */
	public static ErrorInfo modifyCouponCode(String accessToken, String code,
			String cardId, String newCode) throws IOException,
			NoSuchAlgorithmException, KeyManagementException,
			InstantiationException, IllegalAccessException {
		String url = "https://api.weixin.qq.com/card/code/update?access_token="
				+ accessToken;
		Map<String, Object> map = Maps.newHashMap();
		map.put("code", code);
		map.put("card_id", cardId);
		map.put("new_code", newCode);
		String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(map);
		return ChinkWeChatSendRequestUtils
				.sendPostRequest(WeChatCommonResponse.class, url, postValue,
						"<chink工具包-卡券模块-更改Code接口>")
				.getErrorInfo();
	}

	/**
	 * 删除卡券
	 *
	 * @param accessToken
	 *            accessToken
	 * @param cardId
	 *            cardId
	 * @throws IOException
	 *             IOException
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @throws InstantiationException
	 *             InstantiationException
	 * @throws IllegalAccessException
	 *             IllegalAccessException
	 * @return com.liuchink.chinkutils.wechat.error.bean.WeChatErrorInfo
	 * @author liugang
	 * @since 2018/7/24 9:32
	 */
	public static ErrorInfo deleteCoupon(String accessToken, String cardId)
			throws IOException, NoSuchAlgorithmException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		String url = "https://api.weixin.qq.com/card/delete?access_token="
				+ accessToken;
		Map<String, String> map = Maps.newHashMap();
		map.put("card_id", cardId);
		String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(map);
		return ChinkWeChatSendRequestUtils
				.sendPostRequest(WeChatCommonResponse.class, url, postValue,
						"<chink工具包-卡券模块-删除卡券>")
				.getErrorInfo();
	}

	/**
	 * 设置卡券失效接口
	 *
	 * @param accessToken
	 *            accessToken
	 * @param code
	 *            code
	 * @param cardId
	 *            cardId
	 * @param reason
	 *            reason
	 * @throws IOException
	 *             IOException
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @throws InstantiationException
	 *             InstantiationException
	 * @throws IllegalAccessException
	 *             IllegalAccessException
	 * @return com.liuchink.chinkutils.wechat.error.bean.WeChatErrorInfo
	 * @author liugang
	 * @since 2019/7/1 20:59
	 */
	public static ErrorInfo unavailableCoupon(String accessToken, String code,
			String cardId, String reason) throws IOException,
			NoSuchAlgorithmException, KeyManagementException,
			InstantiationException, IllegalAccessException {
		String url = "https://api.weixin.qq.com/card/code/unavailable?access_token="
				+ accessToken;
		Map<String, Object> map = Maps.newHashMap();
		map.put("code", code);
		map.put("card_id", cardId);
		map.put("reason", reason);
		String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(map);
		return ChinkWeChatSendRequestUtils
				.sendPostRequest(WeChatCommonResponse.class, url, postValue,
						"<chink工具包-卡券模块-设置卡券失效接口>")
				.getErrorInfo();
	}

	/**
	 * 拉取卡券概况数据接口
	 *
	 * @param accessToken
	 *            accessToken
	 * @param beginDate
	 *            beginDate
	 * @param condSource
	 *            condSource
	 * @param endDate
	 *            endDate
	 * @throws IOException
	 *             IOException
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @throws InstantiationException
	 *             InstantiationException
	 * @throws IllegalAccessException
	 *             IllegalAccessException
	 * @return com.liuchink.chinkutils.wechat.coupon.result.StatisticsCouponResult
	 * @author liugang
	 * @since 2019/7/1 21:12
	 */
	public static StatisticsCouponResult statisticsCoupon(String accessToken,
			String beginDate, String endDate, int condSource)
			throws IOException, NoSuchAlgorithmException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		String url = "https://api.weixin.qq.com/datacube/getcardbizuininfo?access_token="
				+ accessToken;
		Map<String, Object> map = Maps.newHashMap();
		map.put("begin_date", beginDate);
		map.put("end_date", endDate);
		map.put("cond_source", condSource);
		String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(map);
		return ChinkWeChatSendRequestUtils.sendPostRequest(
				StatisticsCouponResult.class, url, postValue,
				"<chink工具包-卡券模块-拉取卡券概况数据接口>");
	}

	/**
	 * 卡券开放类目查询接口
	 *
	 * @param accessToken
	 *            accessToken
	 * @throws IOException
	 *             IOException
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @throws InstantiationException
	 *             InstantiationException
	 * @throws IllegalAccessException
	 *             IllegalAccessException
	 * @return com.liuchink.chinkutils.wechat.coupon.bean.category.CategoryResult
	 * @author liugang
	 * @since 2018/7/19 17:21
	 */
	public static CategoryResult getApplyProtocol(String accessToken)
			throws IOException, NoSuchAlgorithmException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		String url = "https://api.weixin.qq.com/card/getapplyprotocol?access_token="
				+ accessToken;
		return ChinkWeChatSendRequestUtils.sendGetRequest(CategoryResult.class,
				url, "<chink工具包-卡券模块-卡券开放类目查询>");
	}

}
