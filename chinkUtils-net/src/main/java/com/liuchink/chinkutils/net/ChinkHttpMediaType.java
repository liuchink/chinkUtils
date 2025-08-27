package com.liuchink.chinkutils.net;

import okhttp3.MediaType;

/**
 * MediaType常量
 *
 * @author liugang
 * @since 2019/8/15 20:13
 */
public class ChinkHttpMediaType {
	public static final MediaType TEXT_HTML = MediaType
			.parse("text/htm; charset=utf-8");
	public static final MediaType TEXT_PLAIN = MediaType
			.parse("text/plain; charset=utf-8");
	public static final MediaType TEXT_XML = MediaType
			.parse("text/xml; charset=utf-8");
	public static final MediaType IMAGE_GIF = MediaType
			.parse("image/gif; charset=utf-8");
	public static final MediaType IMAGE_JPEG = MediaType
			.parse("image/jpeg; charset=utf-8");
	public static final MediaType IMAGE_PGN = MediaType
			.parse("image/png; charset=utf-8");
	public static final MediaType APPLICATION_XHTML = MediaType
			.parse("application/xhtml; charset=utf-8");
	public static final MediaType APPLICATION_XML = MediaType
			.parse("application/xml; charset=utf-8");
	public static final MediaType APPLICATION_ATOM = MediaType
			.parse("application/atom; charset=utf-8");
	public static final MediaType APPLICATION_JSON = MediaType
			.parse("application/json; charset=utf-8");
	public static final MediaType APPLICATION_PDF = MediaType
			.parse("application/pdf; charset=utf-8");
	public static final MediaType APPLICATION_MSWORD = MediaType
			.parse("application/msword; charset=utf-8");
	public static final MediaType APPLICATION_OCTET_STREAM = MediaType
			.parse("application/octet-stream; charset=utf-8");
	public static final MediaType APPLICATION_X_WWW_FORM_URLENCODED = MediaType
			.parse("application/x-www-form-urlencoded; charset=utf-8");

	private ChinkHttpMediaType() {

	}
}
