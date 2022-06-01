package com.liuchink.chinkutils.all;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SignatureException;
import java.security.spec.InvalidKeySpecException;
import java.util.Collection;
import java.util.List;

import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

import org.junit.Test;

import com.google.common.base.Preconditions;
import com.google.common.collect.Lists;
import com.liuchink.chinkutils.security.ChinkRsaUtils;

import cn.hutool.core.codec.Base64;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.text.CharSequenceUtil;
import cn.hutool.core.util.DesensitizedUtil;
import cn.hutool.crypto.SecureUtil;
import cn.hutool.crypto.asymmetric.KeyType;
import cn.hutool.crypto.asymmetric.RSA;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

/**
 * @author liugang
 * @since 2022/2/15 13:27
 */
@Slf4j
public class MyTest {
	@Test
	public void test1() {
		MyClass myClass = null;
		MyClass xx = Preconditions.checkNotNull(myClass, "空了");
		System.out.println(xx.getName());
	}

	@Test
	public void test2() {
		String phone = "18646006388";
		System.out.println(CharSequenceUtil.subPre(phone, 7));
	}

	@Test
	public void test3() {
		System.out.println(str2HexStr("3040"));
	}

	@Test
	public void test4() {
		String s = "NP01";
		System.out.println(s.contains("N"));
		System.out.println(s.contains("np"));
	}

	@Test
	public void test5() {
		MyTestFace myTestFace = new MyTestFace() {
			@Override
			public void add(int x, int y) {
				System.out.println(x + y);
			}
		};
		MyTestFace myTestFace1 = (x, y) -> System.out.println(x + y);
		myTestFace1.add(10, 20);
	}

	@Test
	public void test6() {
		List<MyClass> list1 = Lists.newArrayList();
		List<MyClass> list2 = Lists.newArrayList();
		MyClass myClass1 = new MyClass();
		myClass1.setName("你");
		list1.add(myClass1);
		MyClass myClass2 = new MyClass();
		myClass1.setName("我");
		list1.add(myClass2);
		MyClass myClass3 = new MyClass();
		myClass1.setName("你");
		list2.add(myClass3);
		MyClass myClass4 = new MyClass();
		myClass1.setName("他");
		list2.add(myClass4);
		Collection<MyClass> intersection = CollUtil.intersection(list1, list2);
		log.info("intersection:{}", intersection);
	}

	@Test
	public void test7() {
		String phone = "18646006388";
		String card = "";
		System.out.println(DesensitizedUtil.mobilePhone(phone));
		System.out.println(DesensitizedUtil.idCardNum(card, 6, 4));
	}

	@Test
	public void test8() {
		RSA rsa = new RSA("PKCS1Padding");
		String pubKey = rsa.getPublicKeyBase64();
		String priKey = rsa.getPrivateKeyBase64();
		log.info("pubKey:{}", pubKey);
		log.info("priKey:{}", priKey);

	}

	@Test
	public void test9() {
		String pubKey = "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQDRNC1MHUVktRHiJ/0ZWKrXy9lU\n"
				+ "jKOKqzSMO3yRzEadHgEmJ1lxYPUl4RCQP4lbuGrUEhsEoNJv/eNmErdkAYOsPI5I\n"
				+ "St8pLH6em7WpbxCpodzI93KssWH+oc+1c5nibyL5oMVpiIl3RNT1KEps8bWGwZxz\n"
				+ "8KOcg/JLGMaF/cU/gwIDAQAB";
		String priKey = "MIICdwIBADANBgkqhkiG9w0BAQEFAASCAmEwggJdAgEAAoGBANE0LUwdRWS1EeIn\n"
				+ "/RlYqtfL2VSMo4qrNIw7fJHMRp0eASYnWXFg9SXhEJA/iVu4atQSGwSg0m/942YS\n"
				+ "t2QBg6w8jkhK3yksfp6btalvEKmh3Mj3cqyxYf6hz7VzmeJvIvmgxWmIiXdE1PUo\n"
				+ "SmzxtYbBnHPwo5yD8ksYxoX9xT+DAgMBAAECgYEAkyONkHEt82zfDR9vBjq0vl5j\n"
				+ "lvHrvIY5yT+1l54DNFJ8IGegovu8sE2hprLpWxdUG6A4XIL4P0hkfdBAKBhgkKen\n"
				+ "QHGazZr4/pfgCYZI7CnllvSh1k/fgkkw31TcYZiSWg8HVItIE1XmWOj5RSJLHg5J\n"
				+ "f9B1tKjJY3QM93JytCECQQDwiWthvPZAuzH4GMTLN90CdSejPk8RLPeSkh4XH+uI\n"
				+ "SYGNeN7SOjjfFGib4yBVcpyRHckC+wQmewCK5YIuTrz7AkEA3qcaHAtmLFzV8lz7\n"
				+ "iAImop3GkmoiDn8xa6lguUh88dMANxpFRjfKuL1j0fWLWWy7xgS8zQmugt2PDwmS\n"
				+ "b95xGQJAEvbSp4cNZzcbDnNteJQz8ZCpCl7MPw9riXvJsYsLt9gLxcqkzrBWcYgb\n"
				+ "Y0b58qKxo2NUyM5fmmUSOuEzbVE55wJBAKRy/YjbLoLzqp3Q6YMiO5D+QY0g0Liu\n"
				+ "Xz0qpCMVlBs0gkMwpxve118tmw2Xc24ALoxqMVyrmvZTWHd91WfE/vkCQCWwSF6L\n"
				+ "0f8nMXtiTVWu8AG2eabKgwoZ0282QXt77b1bHdTTgUZHdhT+tnwTx7AD5++hHQO3\n"
				+ "RUXnsH0MVryVzJs=";
		String a = "{\"phone\":\"18646006388\",\"name\":\"刘钢\",\"loginPwd\":\"123\",\"province\":\"黑龙江\",\"city\":\"哈尔滨\",\"area\":\"南岗区\",\"validCode\":\"2864\",\"mechanismsId\":\"110101\",\"type\":2}";
		String font = SecureUtil.rsa(priKey, pubKey).encryptBase64(a,
				KeyType.PublicKey);
		String back = SecureUtil.rsa(priKey, pubKey).decryptStr(font,
				KeyType.PrivateKey);
		log.info("font:{}", font);
		log.info("back:{}", back);

	}

	@Test
	public void test10() throws NoSuchPaddingException,
			IllegalBlockSizeException, NoSuchAlgorithmException,
			InvalidKeySpecException, BadPaddingException, IOException,
			InvalidKeyException, SignatureException {
		String pubKey = "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQDRNC1MHUVktRHiJ/0ZWKrXy9lU\n"
				+ "jKOKqzSMO3yRzEadHgEmJ1lxYPUl4RCQP4lbuGrUEhsEoNJv/eNmErdkAYOsPI5I\n"
				+ "St8pLH6em7WpbxCpodzI93KssWH+oc+1c5nibyL5oMVpiIl3RNT1KEps8bWGwZxz\n"
				+ "8KOcg/JLGMaF/cU/gwIDAQAB";
		String priKey = "MIICdwIBADANBgkqhkiG9w0BAQEFAASCAmEwggJdAgEAAoGBANE0LUwdRWS1EeIn\n"
				+ "/RlYqtfL2VSMo4qrNIw7fJHMRp0eASYnWXFg9SXhEJA/iVu4atQSGwSg0m/942YS\n"
				+ "t2QBg6w8jkhK3yksfp6btalvEKmh3Mj3cqyxYf6hz7VzmeJvIvmgxWmIiXdE1PUo\n"
				+ "SmzxtYbBnHPwo5yD8ksYxoX9xT+DAgMBAAECgYEAkyONkHEt82zfDR9vBjq0vl5j\n"
				+ "lvHrvIY5yT+1l54DNFJ8IGegovu8sE2hprLpWxdUG6A4XIL4P0hkfdBAKBhgkKen\n"
				+ "QHGazZr4/pfgCYZI7CnllvSh1k/fgkkw31TcYZiSWg8HVItIE1XmWOj5RSJLHg5J\n"
				+ "f9B1tKjJY3QM93JytCECQQDwiWthvPZAuzH4GMTLN90CdSejPk8RLPeSkh4XH+uI\n"
				+ "SYGNeN7SOjjfFGib4yBVcpyRHckC+wQmewCK5YIuTrz7AkEA3qcaHAtmLFzV8lz7\n"
				+ "iAImop3GkmoiDn8xa6lguUh88dMANxpFRjfKuL1j0fWLWWy7xgS8zQmugt2PDwmS\n"
				+ "b95xGQJAEvbSp4cNZzcbDnNteJQz8ZCpCl7MPw9riXvJsYsLt9gLxcqkzrBWcYgb\n"
				+ "Y0b58qKxo2NUyM5fmmUSOuEzbVE55wJBAKRy/YjbLoLzqp3Q6YMiO5D+QY0g0Liu\n"
				+ "Xz0qpCMVlBs0gkMwpxve118tmw2Xc24ALoxqMVyrmvZTWHd91WfE/vkCQCWwSF6L\n"
				+ "0f8nMXtiTVWu8AG2eabKgwoZ0282QXt77b1bHdTTgUZHdhT+tnwTx7AD5++hHQO3\n"
				+ "RUXnsH0MVryVzJs=";
		String a = "{\"phone\":\"18646006388\",\"name\":\"刘钢\",\"loginPwd\":\"123\",\"province\":\"黑龙江\",\"city\":\"哈尔滨\",\"area\":\"南岗区\",\"validCode\":\"2864\",\"mechanismsId\":\"110101\",\"type\":2}";

		String font = Base64.encode(ChinkRsaUtils.encryptByPublicKey(
				a.getBytes(StandardCharsets.UTF_8), pubKey));
		log.info("font:{}", font);
		String sign = ChinkRsaUtils.sign(font.getBytes(StandardCharsets.UTF_8),
				priKey);
		log.info("sign:{}", sign);
		String back = new String(
				ChinkRsaUtils.decryptByPrivateKey(Base64.decode(font), priKey));
		log.info("back:{}", back);
		boolean verify = ChinkRsaUtils
				.verify(font.getBytes(StandardCharsets.UTF_8), pubKey, sign);
		log.info("verify:{}", verify);

	}

	@Data
	public class MyClass {
		private String name;
	}

	public static String str2HexStr(String str) {
		char[] chars = "0123456789ABCDEF".toCharArray();
		StringBuilder sb = new StringBuilder("");
		byte[] bs = str.getBytes();
		int bit;
		for (int i = 0; i < bs.length; i++) {
			bit = (bs[i] & 0x0f0) >> 4;
			sb.append(chars[bit]);
			bit = bs[i] & 0x0f;
			sb.append(chars[bit]);
			// sb.append(' ');
		}
		return sb.toString().trim();
	}

}
