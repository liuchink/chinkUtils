package com.liuchink.chinkutils.net.bean;

import okhttp3.MediaType;

/**
 * MediaType 常量类（遵循 HTTP MediaType 规范） 分类说明： 1. 文本类型：携带 charset=utf-8（符合规范） 2. 二进制类型：不携带 charset（图片/音视频/压缩包/Office/流类型等）
 *
 * @author liuchink
 * @since 2019/8/15 20:13
 */
public final class ChinkHttpMediaType {

    // ========== 基础文本类型 ==========
    /** HTML文本：text/html */
    public static final MediaType TEXT_HTML = MediaType.get("text/html; charset=utf-8");
    /** 纯文本：text/plain */
    public static final MediaType TEXT_PLAIN = MediaType.get("text/plain; charset=utf-8");
    /** XML文本：text/xml */
    public static final MediaType TEXT_XML = MediaType.get("text/xml; charset=utf-8");
    /** CSS文本：text/css */
    public static final MediaType TEXT_CSS = MediaType.get("text/css; charset=utf-8");
    /** Markdown文本：text/markdown */
    public static final MediaType TEXT_MARKDOWN = MediaType.get("text/markdown; charset=utf-8");

    // ========== 图片类型（二进制） ==========
    /** GIF图片：image/gif */
    public static final MediaType IMAGE_GIF = MediaType.get("image/gif");
    /** JPEG图片：image/jpeg */
    public static final MediaType IMAGE_JPEG = MediaType.get("image/jpeg");
    /** PNG图片：image/png（原笔误IMAGE_PGN已修正） */
    public static final MediaType IMAGE_PNG = MediaType.get("image/png");
    /** BMP图片：image/bmp */
    public static final MediaType IMAGE_BMP = MediaType.get("image/bmp");
    /** WEBP图片：image/webp */
    public static final MediaType IMAGE_WEBP = MediaType.get("image/webp");
    /** SVG矢量图：image/svg+xml（特殊二进制，无charset） */
    public static final MediaType IMAGE_SVG_XML = MediaType.get("image/svg+xml");

    // ========== 音频/视频类型（二进制） ==========
    /** MP3音频：audio/mpeg */
    public static final MediaType AUDIO_MP3 = MediaType.get("audio/mpeg");
    /** WAV音频：audio/wav */
    public static final MediaType AUDIO_WAV = MediaType.get("audio/wav");
    /** MP4视频：video/mp4 */
    public static final MediaType VIDEO_MP4 = MediaType.get("video/mp4");
    /** MPEG视频：video/mpeg */
    public static final MediaType VIDEO_MPEG = MediaType.get("video/mpeg");
    /** AVI视频：video/x-msvideo */
    public static final MediaType VIDEO_AVI = MediaType.get("video/x-msvideo");

    // ========== 应用程序文本类型（带charset） ==========
    /** XHTML文档：application/xhtml+xml */
    public static final MediaType APPLICATION_XHTML = MediaType.get("application/xhtml+xml; charset=utf-8");
    /** XML应用文档：application/xml */
    public static final MediaType APPLICATION_XML = MediaType.get("application/xml; charset=utf-8");
    /** ATOM文档：application/atom+xml */
    public static final MediaType APPLICATION_ATOM = MediaType.get("application/atom+xml; charset=utf-8");
    /** JSON数据：application/json */
    public static final MediaType APPLICATION_JSON = MediaType.get("application/json; charset=utf-8");
    /** JavaScript脚本：application/javascript */
    public static final MediaType APPLICATION_JAVASCRIPT = MediaType.get("application/javascript; charset=utf-8");
    /** 表单编码：application/x-www-form-urlencoded */
    public static final MediaType APPLICATION_X_WWW_FORM_URLENCODED =
        MediaType.get("application/x-www-form-urlencoded; charset=utf-8");

    // ========== 应用程序二进制类型 ==========
    /** PDF文档：application/pdf */
    public static final MediaType APPLICATION_PDF = MediaType.get("application/pdf");
    /** Word文档（旧版）：application/msword */
    public static final MediaType APPLICATION_MSWORD = MediaType.get("application/msword");
    /** 二进制流：application/octet-stream */
    public static final MediaType APPLICATION_OCTET_STREAM = MediaType.get("application/octet-stream");

    // ========== Office 2007+ 格式（二进制） ==========
    /** Word文档（新版）：.docx */
    public static final MediaType APPLICATION_VND_OPENXMLFORMATS_WORDPROCESSINGML_DOCUMENT =
        MediaType.get("application/vnd.openxmlformats-officedocument.wordprocessingml.document");
    /** Excel文档（新版）：.xlsx */
    public static final MediaType APPLICATION_VND_OPENXMLFORMATS_SPREADSHEETML_SHEET =
        MediaType.get("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
    /** PPT文档（新版）：.pptx */
    public static final MediaType APPLICATION_VND_OPENXMLFORMATS_PRESENTATIONML_PRESENTATION =
        MediaType.get("application/vnd.openxmlformats-officedocument.presentationml.presentation");

    // ========== 压缩包类型（二进制） ==========
    /** ZIP压缩包：application/zip */
    public static final MediaType APPLICATION_ZIP = MediaType.get("application/zip");
    /** GZIP压缩包：application/gzip */
    public static final MediaType APPLICATION_GZIP = MediaType.get("application/gzip");
    /** RAR压缩包：application/x-rar-compressed */
    public static final MediaType APPLICATION_RAR = MediaType.get("application/x-rar-compressed");

    /**
     * 私有构造器：禁止实例化常量类
     */
    private ChinkHttpMediaType() {
    }
}