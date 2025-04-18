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
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;
import com.liuchink.chinkutils.wechat.coupon.bean.category.CategoryResp;
import com.liuchink.chinkutils.wechat.coupon.bean.coupon.WeChatCoupon;
import com.liuchink.chinkutils.wechat.coupon.bean.qrcode.QrCode;
import com.liuchink.chinkutils.wechat.coupon.result.*;
import com.liuchink.chinkutils.wechat.material.ChinkWeChatMaterialUtils;
import com.liuchink.chinkutils.wechat.material.result.WeChatMaterialUrlResp;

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
     * @param accessToken accessToken
     * @param file file
     * @throws IllegalAccessException IllegalAccessException
     * @throws InstantiationException InstantiationException
     * @return com.liuchink.chinkutils.wechat.coupon.result.CouponImageResult
     * @author liugang
     * @since 2019/6/26 13:32
     */
    public static CouponImageResp uploadCouponImage(String accessToken, File file)
        throws IllegalAccessException, InstantiationException, IOException {
        CouponImageResp couponImageResult = new CouponImageResp();
        WeChatMaterialUrlResp weChatMaterialUrlResp = ChinkWeChatMaterialUtils.uploadImageForUrl(accessToken, file);
        couponImageResult.setErrorInfo(weChatMaterialUrlResp.getErrorInfo());
        couponImageResult.setUrl(weChatMaterialUrlResp.getUrl());
        return couponImageResult;
    }

    /**
     * 创建卡券
     *
     * @param weChatCoupon weChatCoupon
     * @param accessToken accessToken
     * @throws IOException IOException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @throws InstantiationException InstantiationException
     * @throws IllegalAccessException IllegalAccessException
     * @return com.liuchink.chinkutils.wechat.coupon.result.CreateCouponResult
     * @author liugang
     * @since 2018/6/25 16:24
     */
    public static CreateCouponResp createCoupon(String accessToken, WeChatCoupon weChatCoupon) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/card/create?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(weChatCoupon);
        return ChinkWeChatSendRequestUtils.sendPostRequest(CreateCouponResp.class, url, postValue,
            "chinkUtils-wechat-card-createCoupon>");
    }

    /**
     * 设置买单
     *
     * @param accessToken accessToken
     * @param cardId 卡片ID
     * @param isOpen isOpen
     * @throws IOException IOException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @throws InstantiationException InstantiationException
     * @throws IllegalAccessException IllegalAccessException
     * @return com.liuchink.chinkutils.wechat.error.bean.WeChatErrorInfo
     * @author liugang
     * @since 2018/7/17 10:16
     */
    public static ErrorInfo setPayCell(String accessToken, String cardId, boolean isOpen) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/card/paycell/set?access_token=" + accessToken;
        Map<String, Object> map = Maps.newHashMap();
        map.put("card_id", cardId);
        map.put("is_open", isOpen);
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(map);
        return ChinkWeChatSendRequestUtils
            .sendPostRequest(WeChatCommonResp.class, url, postValue, "chinkUtils-wechat-card-setPayCell>")
            .getErrorInfo();
    }

    /**
     * 设置自助核销
     *
     * @param accessToken accessToken
     * @param cardId 卡片ID
     * @param isOpen isOpen
     * @param needRemarkAmount needRemarkAmount
     * @param needVerifyCod needVerifyCod
     * @throws IOException IOException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @throws InstantiationException InstantiationException
     * @throws IllegalAccessException IllegalAccessException
     * @return com.liuchink.chinkutils.wechat.error.bean.WeChatErrorInfo
     * @author liugang
     * @since 2018/7/17 10:16
     */
    public static ErrorInfo selfConsumeCell(String accessToken, String cardId, boolean isOpen, boolean needVerifyCod,
        boolean needRemarkAmount) throws IOException, NoSuchAlgorithmException, KeyManagementException,
        InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/card/selfconsumecell/set?access_token=" + accessToken;
        Map<String, Object> map = Maps.newHashMap();
        map.put("card_id", cardId);
        map.put("is_open", isOpen);
        map.put("need_verify_cod", needVerifyCod);
        map.put("need_remark_amount", needRemarkAmount);
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(map);
        return ChinkWeChatSendRequestUtils
            .sendPostRequest(WeChatCommonResp.class, url, postValue, "chinkUtils-wechat-card-selfConsumeCell>")
            .getErrorInfo();
    }

    /**
     * 创建惠券二维码
     *
     * @param accessToken accessToken
     * @param qrCode qrcode
     * @throws IOException IOException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @throws InstantiationException InstantiationException
     * @throws IllegalAccessException IllegalAccessException
     * @return com.liuchink.chinkutils.wechat.coupon.result.QrCodeResult
     * @author liugang
     * @since 2018/6/29 11:11
     */
    public static QrCodeResp createQrCode(String accessToken, QrCode qrCode) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/card/qrcode/create?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(qrCode);
        return ChinkWeChatSendRequestUtils.sendPostRequest(QrCodeResp.class, url, postValue,
            "chinkUtils-wechat-card-createQrCode>");
    }

    /**
     * 导入卡券code接口
     *
     * @param accessToken accessToken
     * @param cardId cardId
     * @param listCode listCode
     * @throws IOException IOException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @throws InstantiationException InstantiationException
     * @throws IllegalAccessException IllegalAccessException
     * @return com.liuchink.chinkutils.wechat.coupon.result.ImportCodeResult
     * @author liugang
     * @since 2019/6/29 16:00
     */
    public static ImportCodeResp importCode(String accessToken, String cardId, List<String> listCode)
        throws NoSuchAlgorithmException, IOException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "http://api.weixin.qq.com/card/code/deposit?access_token=" + accessToken;
        Map<String, Object> map = Maps.newHashMap();
        map.put("card_id", cardId);
        map.put("code", listCode);
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(map);
        return ChinkWeChatSendRequestUtils.sendPostRequest(ImportCodeResp.class, url, postValue,
            "chinkUtils-wechat-card-importCode>");
    }

    /**
     * 查询导入code数目接口
     *
     * @param accessToken accessToken
     * @param cardId cardId
     * @throws IOException IOException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @throws InstantiationException InstantiationException
     * @throws IllegalAccessException IllegalAccessException
     * @return com.liuchink.chinkutils.wechat.coupon.result.FindImportCodeResult
     * @author liugang
     * @since 2019/6/29 16:00
     */
    public static FindImportCodeResp findImportCode(String accessToken, String cardId) throws NoSuchAlgorithmException,
        IOException, KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "http://api.weixin.qq.com/card/code/getdepositcount?access_token=" + accessToken;
        Map<String, String> map = Maps.newHashMap();
        map.put("card_id", cardId);
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(map);
        return ChinkWeChatSendRequestUtils.sendPostRequest(FindImportCodeResp.class, url, postValue,
            "chinkUtils-wechat-card-findImportCode>");
    }

    /**
     * 核查code接
     *
     * @param accessToken accessToken
     * @param cardId cardId
     * @param listCode listCode
     * @throws IOException IOException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @throws InstantiationException InstantiationException
     * @throws IllegalAccessException IllegalAccessException
     * @return com.liuchink.chinkutils.wechat.coupon.result.CheckImportCodeResult
     * @author liugang
     * @since 2019/6/29 16:00
     */
    public static CheckImportCodeResp checkImportCode(String accessToken, String cardId, List<String> listCode)
        throws NoSuchAlgorithmException, IOException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "http://api.weixin.qq.com/card/code/checkcode?access_token=" + accessToken;
        Map<String, Object> map = Maps.newHashMap();
        map.put("card_id", cardId);
        map.put("code", listCode);
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(map);
        return ChinkWeChatSendRequestUtils.sendPostRequest(CheckImportCodeResp.class, url, postValue,
            "chinkUtils-wechat-card-checkImportCode>");
    }

    /**
     * 图文消息群发卡券
     *
     * @param accessToken accessToken
     * @param cardId cardId
     * @throws IOException IOException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @throws InstantiationException InstantiationException
     * @throws IllegalAccessException IllegalAccessException
     * @return com.liuchink.chinkutils.wechat.error.bean.WeChatErrorInfo
     * @author liugang
     * @since 2018/7/17 11:37
     */
    public static ErrorInfo sendMpNews(String accessToken, String cardId) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/card/mpnews/gethtml?access_token=" + accessToken;
        Map<String, Object> map = Maps.newHashMap();
        map.put("card_id", cardId);
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(map);
        return ChinkWeChatSendRequestUtils
            .sendPostRequest(WeChatCommonResp.class, url, postValue, "chinkUtils-wechat-card-sendMpNews>")
            .getErrorInfo();
    }

    /**
     * 设置测试白名单
     *
     * @param accessToken accessToken
     * @param userId userId
     * @param listOpenId listOpenId
     * @throws IOException IOException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @throws InstantiationException InstantiationException
     * @throws IllegalAccessException IllegalAccessException
     * @return com.liuchink.chinkutils.wechat.error.bean.WeChatErrorInfo
     * @author liugang
     * @since 2018/7/17 11:52
     */
    public static ErrorInfo testwhitelist(String accessToken, List<String> listOpenId, List<String> userId)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/card/testwhitelist/set?access_token=" + accessToken;
        Map<String, List<String>> map = Maps.newHashMap();
        map.put("openid", listOpenId);
        map.put("username", userId);
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(map);
        return ChinkWeChatSendRequestUtils
            .sendPostRequest(WeChatCommonResp.class, url, postValue, "chinkUtils-wechat-card-testwhitelist>")
            .getErrorInfo();
    }

    /**
     * 查询核销Code接口
     *
     * @param accessToken accessToken
     * @param code code
     * @param cardId cardId
     * @param checkConsume checkConsume
     * @throws IOException IOException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @throws InstantiationException InstantiationException
     * @throws IllegalAccessException IllegalAccessException
     * @return com.liuchink.chinkutils.wechat.coupon.result.FindCouponCodeResult
     * @author liugang
     * @since 2019/6/30 13:24
     */
    public static FindCouponCodeResp findCouponCode(String accessToken, String cardId, String code,
        boolean checkConsume) throws IOException, NoSuchAlgorithmException, KeyManagementException,
        InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/card/code/get?access_token=" + accessToken;
        Map<String, Object> map = Maps.newHashMap();
        map.put("card_id", cardId);
        map.put("code", code);
        map.put("check_consume", checkConsume);
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(map);
        return ChinkWeChatSendRequestUtils.sendPostRequest(FindCouponCodeResp.class, url, postValue,
            "chinkUtils-wechat-card-findCouponCode>");
    }

    /**
     * 核销Code
     *
     * @param accessToken accessToken
     * @param cardId cardId
     * @param code code
     * @throws IOException IOException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @throws InstantiationException InstantiationException
     * @throws IllegalAccessException IllegalAccessException
     * @return com.liuchink.chinkutils.wechat.coupon.result.DestroyCouponCodeResult
     * @author liugang
     * @since 2019/6/30 13:30
     */
    public static DestroyCouponCodeResp destoryCouponCode(String accessToken, String cardId, String code)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/card/code/consume?access_token=" + accessToken;
        Map<String, Object> map = Maps.newHashMap();
        map.put("card_id", cardId);
        map.put("code", code);
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(map);
        return ChinkWeChatSendRequestUtils.sendPostRequest(DestroyCouponCodeResp.class, url, postValue,
            "chinkUtils-wechat-card-destoryCouponCode>");
    }

    /**
     * 获取用户已领取卡券接口
     *
     * @param accessToken accessToken
     * @param cardId cardId
     * @param openId openId
     * @throws IOException IOException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @throws InstantiationException InstantiationException
     * @throws IllegalAccessException IllegalAccessException
     * @return com.liuchink.chinkutils.wechat.coupon.result.GetUserCouponResult
     * @author liugang
     * @since 2019/7/1 20:30
     */
    public static GetUserCouponResp getUserCoupon(String accessToken, String cardId, String openId) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/card/user/getcardlist?access_token=" + accessToken;
        Map<String, Object> map = Maps.newHashMap();
        map.put("card_id", cardId);
        map.put("openid", openId);
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(map);
        return ChinkWeChatSendRequestUtils.sendPostRequest(GetUserCouponResp.class, url, postValue,
            "chinkUtils-wechat-card-getUserCoupon>");
    }

    /**
     * 查看卡券详情
     *
     * @param accessToken accessToken
     * @param cardId cardId
     * @throws IOException IOException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @throws InstantiationException InstantiationException
     * @throws IllegalAccessException IllegalAccessException
     * @return com.liuchink.chinkutils.wechat.coupon.result.CouponDetailResult
     * @author liugang
     * @since 2019/7/1 20:35
     */
    public static CouponDetailResp getCouponDetail(String accessToken, String cardId) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/card/get?access_token=" + accessToken;
        Map<String, Object> map = Maps.newHashMap();
        map.put("card_id", cardId);
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(map);
        return ChinkWeChatSendRequestUtils.sendPostRequest(CouponDetailResp.class, url, postValue,
            "chinkUtils-wechat-card-getCouponDetail>");
    }

    /**
     * 批量查询卡券列表
     *
     * @param accessToken accessToken
     * @param offset offset
     * @param count count
     * @param listStatus listStatus
     * @throws IOException IOException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @throws InstantiationException InstantiationException
     * @throws IllegalAccessException IllegalAccessException
     * @return com.liuchink.chinkutils.wechat.coupon.result.BatchCouponListResult
     * @author liugang
     * @since 2019/7/1 20:43
     */
    public static BatchCouponListResp batchCouponList(String accessToken, int offset, int count,
        List<String> listStatus) throws IOException, NoSuchAlgorithmException, KeyManagementException,
        InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/card/batchget?access_token=" + accessToken;
        Map<String, Object> map = Maps.newHashMap();
        map.put("offset", offset);
        map.put("count", count);
        map.put("status_list", listStatus);
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(map);
        return ChinkWeChatSendRequestUtils.sendPostRequest(BatchCouponListResp.class, url, postValue,
            "chinkUtils-wechat-card-batchCouponList>");
    }

    /**
     * 修改卡券信息
     *
     * @param accessToken accessToken
     * @throws IOException IOException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @throws InstantiationException InstantiationException
     * @throws IllegalAccessException IllegalAccessException
     * @return com.liuchink.chinkutils.wechat.coupon.result.UpdateCouponResult
     * @author liugang
     * @since 2018/7/24 9:20
     */
    public static UpdateCouponResp updateCoupon(String accessToken, WeChatCoupon weChatCoupon) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/card/update?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(weChatCoupon.getWeChatCouponCard());
        return ChinkWeChatSendRequestUtils.sendPostRequest(UpdateCouponResp.class, url, postValue,
            "chinkUtils-wechat-card-updateCoupon>");
    }

    /**
     * 修改库存接口
     *
     * @param accessToken accessToken
     * @param cardId cardId
     * @param increaseStockValue increaseStockValue
     * @param reduceStockValue reduceStockValue
     * @throws IOException IOException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @throws InstantiationException InstantiationException
     * @throws IllegalAccessException IllegalAccessException
     * @return com.liuchink.chinkutils.wechat.error.bean.WeChatErrorInfo
     * @author liugang
     * @since 2019/7/1 20:55
     */
    public static ErrorInfo modifyCouponStock(String accessToken, String cardId, int increaseStockValue,
        int reduceStockValue) throws IOException, NoSuchAlgorithmException, KeyManagementException,
        InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/card/modifystock?access_token=" + accessToken;
        Map<String, Object> map = Maps.newHashMap();
        map.put("card_id", cardId);
        map.put("increase_stock_value", increaseStockValue);
        map.put("reduce_stock_value", reduceStockValue);
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(map);
        return ChinkWeChatSendRequestUtils
            .sendPostRequest(WeChatCommonResp.class, url, postValue, "chinkUtils-wechat-card-modifyCouponStock>")
            .getErrorInfo();
    }

    /**
     * 更改Code接口
     *
     * @param accessToken accessToken
     * @param cardId cardId
     * @param code code
     * @param newCode newCode
     * @throws IOException IOException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @throws InstantiationException InstantiationException
     * @throws IllegalAccessException IllegalAccessException
     * @return com.liuchink.chinkutils.wechat.error.bean.WeChatErrorInfo
     * @author liugang
     * @since 2019/7/1 20:57
     */
    public static ErrorInfo modifyCouponCode(String accessToken, String code, String cardId, String newCode)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/card/code/update?access_token=" + accessToken;
        Map<String, Object> map = Maps.newHashMap();
        map.put("code", code);
        map.put("card_id", cardId);
        map.put("new_code", newCode);
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(map);
        return ChinkWeChatSendRequestUtils
            .sendPostRequest(WeChatCommonResp.class, url, postValue, "chinkUtils-wechat-card-modifyCouponCode>")
            .getErrorInfo();
    }

    /**
     * 删除卡券
     *
     * @param accessToken accessToken
     * @param cardId cardId
     * @throws IOException IOException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @throws InstantiationException InstantiationException
     * @throws IllegalAccessException IllegalAccessException
     * @return com.liuchink.chinkutils.wechat.error.bean.WeChatErrorInfo
     * @author liugang
     * @since 2018/7/24 9:32
     */
    public static ErrorInfo deleteCoupon(String accessToken, String cardId) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/card/delete?access_token=" + accessToken;
        Map<String, String> map = Maps.newHashMap();
        map.put("card_id", cardId);
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(map);
        return ChinkWeChatSendRequestUtils
            .sendPostRequest(WeChatCommonResp.class, url, postValue, "chinkUtils-wechat-card-deleteCoupon>")
            .getErrorInfo();
    }

    /**
     * 设置卡券失效接口
     *
     * @param accessToken accessToken
     * @param code code
     * @param cardId cardId
     * @param reason reason
     * @throws IOException IOException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @throws InstantiationException InstantiationException
     * @throws IllegalAccessException IllegalAccessException
     * @return com.liuchink.chinkutils.wechat.error.bean.WeChatErrorInfo
     * @author liugang
     * @since 2019/7/1 20:59
     */
    public static ErrorInfo unavailableCoupon(String accessToken, String code, String cardId, String reason)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/card/code/unavailable?access_token=" + accessToken;
        Map<String, Object> map = Maps.newHashMap();
        map.put("code", code);
        map.put("card_id", cardId);
        map.put("reason", reason);
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(map);
        return ChinkWeChatSendRequestUtils
            .sendPostRequest(WeChatCommonResp.class, url, postValue, "chinkUtils-wechat-card-unavailableCoupon>")
            .getErrorInfo();
    }

    /**
     * 拉取卡券概况数据接口
     *
     * @param accessToken accessToken
     * @param beginDate beginDate
     * @param condSource condSource
     * @param endDate endDate
     * @throws IOException IOException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @throws InstantiationException InstantiationException
     * @throws IllegalAccessException IllegalAccessException
     * @return com.liuchink.chinkutils.wechat.coupon.result.StatisticsCouponResult
     * @author liugang
     * @since 2019/7/1 21:12
     */
    public static StatisticsCouponResp statisticsCoupon(String accessToken, String beginDate, String endDate,
        int condSource) throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/datacube/getcardbizuininfo?access_token=" + accessToken;
        Map<String, Object> map = Maps.newHashMap();
        map.put("begin_date", beginDate);
        map.put("end_date", endDate);
        map.put("cond_source", condSource);
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(map);
        return ChinkWeChatSendRequestUtils.sendPostRequest(StatisticsCouponResp.class, url, postValue,
            "chinkUtils-wechat-card-statisticsCoupon>");
    }

    /**
     * 卡券开放类目查询接口
     *
     * @param accessToken accessToken
     * @throws IOException IOException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @throws InstantiationException InstantiationException
     * @throws IllegalAccessException IllegalAccessException
     * @return com.liuchink.chinkutils.wechat.coupon.bean.category.CategoryResult
     * @author liugang
     * @since 2018/7/19 17:21
     */
    public static CategoryResp getApplyProtocol(String accessToken) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/card/getapplyprotocol?access_token=" + accessToken;
        return ChinkWeChatSendRequestUtils.sendGetRequest(CategoryResp.class, url,
            "chinkUtils-wechat-card-getApplyProtocol>");
    }

}
