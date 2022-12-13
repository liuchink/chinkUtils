package com.liuchink.chinkutils.wechat.mini.security;

import java.io.UnsupportedEncodingException;
import java.security.*;
import java.security.spec.InvalidParameterSpecException;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

import org.apache.commons.codec.binary.Base64;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

import com.liuchink.chinkutils.wechat.mini.common.ChinkWeChatMiniSendRequestUtils;
import com.liuchink.chinkutils.wechat.mini.security.bean.WeChatMiniUserInfoResult;

import lombok.extern.slf4j.Slf4j;

/**
 * 微信小程序解密
 *
 * @author liugang
 * @since 2018/7/19 13:12
 */
@Slf4j
public class ChinkWeChatMiniDecodeUtils {
	static {
		Security.addProvider(new BouncyCastleProvider());
	}

	/**
	 * AES解密
	 *
	 * @param data
	 *            //密文，被加密的数据
	 * @param key
	 *            //秘钥
	 * @param iv
	 *            //偏移量
	 * @param encodingFormat
	 *            //解密后的结果需要进行的编码
	 * @throws NoSuchPaddingException
	 *             NoSuchPaddingException
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws InvalidParameterSpecException
	 *             InvalidParameterSpecException
	 * @throws BadPaddingException
	 *             BadPaddingException
	 * @throws IllegalBlockSizeException
	 *             IllegalBlockSizeException
	 * @throws InvalidAlgorithmParameterException
	 *             InvalidAlgorithmParameterException
	 * @throws InvalidKeyException
	 *             InvalidKeyException
	 * @throws UnsupportedEncodingException
	 *             UnsupportedEncodingException
	 * @throws InstantiationException
	 *             InstantiationException
	 * @throws IllegalAccessException
	 *             IllegalAccessException
	 * @return com.liuchink.hcutils.wechat.mini.security.bean.WeChatMiniUserInfo
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static WeChatMiniUserInfoResult decrypt(String data, String key,
			String iv, String encodingFormat)
			throws NoSuchPaddingException, NoSuchAlgorithmException,
			InvalidParameterSpecException, BadPaddingException,
			IllegalBlockSizeException, InvalidAlgorithmParameterException,
			InvalidKeyException, UnsupportedEncodingException,
			InstantiationException, IllegalAccessException {
		// 被加密的数据
		byte[] dataByte = Base64.decodeBase64(data);
		// 加密秘钥
		byte[] keyByte = Base64.decodeBase64(key);
		// 偏移量
		byte[] ivByte = Base64.decodeBase64(iv);
		Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
		SecretKeySpec spec = new SecretKeySpec(keyByte, "AES");
		AlgorithmParameters parameters = AlgorithmParameters.getInstance("AES");
		parameters.init(new IvParameterSpec(ivByte));
		// 初始化
		cipher.init(Cipher.DECRYPT_MODE, spec, parameters);
		byte[] resultByte = cipher.doFinal(dataByte);
		if (null != resultByte && resultByte.length > 0) {
			String result = new String(resultByte, encodingFormat);
			return ChinkWeChatMiniSendRequestUtils
					.parseResult(WeChatMiniUserInfoResult.class, result);
		}
		return new WeChatMiniUserInfoResult();
	}

}
