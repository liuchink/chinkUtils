package com.liuchink.chinkutils.random;

import org.apache.commons.lang3.RandomUtils;

/**
 * Base
 *
 * @author liugang
 * @since 2019/3/8 23:53
 */
class Base {
	private static final String BASE_STR = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";

	private Base() {

	}

	/**
	 * base62编码
	 *
	 * @param id
	 *            id
	 * @param random
	 *            random
	 * @return java.lang.String
	 * @author liugang
	 * @since 2019/3/8 23:44
	 */
	static String toBase62(long id, boolean random) {
		if (random) {
			id = insertRandomBitPer5Bits(id);
		}
		StringBuilder sb = new StringBuilder();
		int targetBase = BASE_STR.length();
		do {
			int i = (int) (id % targetBase);
			sb.append(BASE_STR.charAt(i));
			id /= targetBase;
		} while (id > 0);
		return sb.reverse().toString();
	}

	/**
	 * base10编码
	 *
	 * @param input
	 *            input
	 * @return long
	 * @author liugang
	 * @since 2019/3/8 23:46
	 */
	static long toBase10(String input) {
		int srcBase = BASE_STR.length();
		long id = 0;
		String r = new StringBuilder(input).reverse().toString();
		for (int i = 0; i < r.length(); i++) {
			int charIndex = BASE_STR.indexOf(r.charAt(i));
			id += charIndex * (long) Math.pow(srcBase, i);
		}
		return id;
	}

	/**
	 * 随机位
	 *
	 * @param val
	 *            val
	 * @return long
	 * @author liugang
	 * @since 2019/3/9 1:41
	 */
	private static long insertRandomBitPer5Bits(long val) {
		long result = val;
		long high = val;
		for (int i = 0; i < 10; i++) {
			if (high == 0) {
				break;
			}
			int pos = 5 + 5 * i + i;
			high = result >> pos;
			result = ((high << 1 | RandomUtils.nextInt(0, 2)) << pos)
					| (result & (-1L >>> (64 - pos)));
		}
		return Math.abs(result);
	}
}
