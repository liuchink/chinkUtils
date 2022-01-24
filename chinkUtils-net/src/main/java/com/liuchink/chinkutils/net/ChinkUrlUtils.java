package com.liuchink.chinkutils.net;

/**
 * URL工具类
 *
 * @author liugang
 * @since 2019/7/9 15:05
 */
public class ChinkUrlUtils {

	private ChinkUrlUtils() {

	}

	/**
	 * URL路径匹配
	 *
	 * @param originalUrl
	 *            originalUrl
	 * @param tagUrl
	 *            tagUrl
	 * @return boolean
	 * @author liugang
	 * @since 2019/7/9 15:07
	 */
	public static boolean matching(String originalUrl, String tagUrl) {
		String suffix = "/*";
		int index = 0;
		if (suffix.equals(originalUrl)) {
			return true;
		}
		String[] regSplit = originalUrl.split("\\*");
		int regLen = regSplit.length;
		boolean b = originalUrl.charAt(originalUrl.length() - 1) == '*';
		while (tagUrl.length() > 0) {
			if (index == regLen) {
				return b;
			}
			String r = regSplit[index++];
			int indexOf = tagUrl.indexOf(r);
			if (indexOf == -1) {
				return false;
			}
			tagUrl = tagUrl.substring(indexOf + r.length());
		}
		return true;
	}
}
