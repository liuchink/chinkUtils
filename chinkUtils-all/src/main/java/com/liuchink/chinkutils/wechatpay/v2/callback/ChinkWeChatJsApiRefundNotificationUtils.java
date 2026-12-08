package com.liuchink.chinkutils.wechatpay.v2.callback;

import com.liuchink.chinkutils.wechatpay.v2.callback.bean.WeChatRefundNotificationResp;
import com.liuchink.chinkutils.xml.ChinkXmlUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.codec.digest.DigestUtils;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.SecretKeySpec;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

/**
 * 微信支付-退款结果通知解析工具
 *
 * @author liuchink
 * @since 2020/12/28 9:43 2019/4/17 15:34
 */
@Slf4j
public final class ChinkWeChatJsApiRefundNotificationUtils {

    /**
     * 密钥算法
     */
    private static final String ALGORITHM = "AES";

    /**
     * 加解密算法/工作模式/填充方式
     */
    private static final String ALGORITHM_STR = "AES/ECB/PKCS5Padding";

    private ChinkWeChatJsApiRefundNotificationUtils() {

    }

    /**
     * 退款结果解析
     *
     * @param xml xml
     * @param key 商户KEY
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws NoSuchPaddingException NoSuchPaddingException
     * @throws BadPaddingException BadPaddingException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws BadPaddingException BadPaddingException
     * @throws IllegalBlockSizeException IllegalBlockSizeException
     * @return com.Chinkutils.weixin.pay.bean.RefundNotificationResult
     * @author liuchink
     * @since 2020/12/28 9:43
     */
    public static WeChatRefundNotificationResp resultParse(String xml, String key) throws NoSuchPaddingException,
        NoSuchAlgorithmException, IOException, BadPaddingException, IllegalBlockSizeException, InvalidKeyException {
        log.debug("chinkUtils-wechatPay-resultParse-resp：{}", xml);
        WeChatRefundNotificationResp weChatRefundNotificationResp =
            ChinkXmlUtils.xmlToBean(xml, WeChatRefundNotificationResp.class);
        // 退款结果解密
        String reqInfo = resultParseDecode(weChatRefundNotificationResp.getReqInfo(), key);
        log.debug("chinkUtils-wechatPay-resultParse-resp：{}", reqInfo);
        return ChinkXmlUtils.xmlToBean(reqInfo, WeChatRefundNotificationResp.class);
    }

    /**
     * 退款结果解密
     *
     * @param xml 退款通知字符串
     * @param key 商户KEY
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws BadPaddingException BadPaddingException
     * @throws NoSuchPaddingException NoSuchPaddingException
     * @throws InvalidKeyException InvalidKeyException
     * @throws IllegalBlockSizeException IllegalBlockSizeException
     * @return java.lang.String
     * @author liuchink
     * @since 2020/12/28 9:43 2017-08-29 14:39
     */

    public static String resultParseDecode(String xml, String key) throws NoSuchPaddingException,
        NoSuchAlgorithmException, InvalidKeyException, IOException, BadPaddingException, IllegalBlockSizeException {
        Cipher cipher;
        cipher = Cipher.getInstance(ALGORITHM_STR);
        cipher.init(Cipher.DECRYPT_MODE,
            new SecretKeySpec(DigestUtils.md5Hex(key).getBytes(StandardCharsets.UTF_8), ALGORITHM));
        byte[] decoded = Base64.getMimeDecoder().decode(xml);
        return new String(cipher.doFinal(decoded), StandardCharsets.UTF_8);
    }
}
