package com.liuchink.chinkutils.qr.code;

import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;
import java.util.Map;

import com.google.common.collect.Maps;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;

/**
 * 二维码
 *
 * @author liugang
 * @since 2022/11/10 15:17
 */
public class ChinkQrCodeUtils {
	/**
	 * 宽度
	 */
	private static final int WIDTH = 400;
	/**
	 * 长度
	 */
	private static final int HEIGHT = 400;
	/**
	 * 图片格式
	 */
	private static final String PIC_FORMAT = "png";

	/**
	 *
	 * 生成二维码
	 *
	 * @param filePath
	 *            filePath
	 * @param text
	 *            text
	 * @author liugang
	 * @since 2022/11/10 15:36
	 */
	public static void encodeQrCode(String filePath, String text, int width,
			int height) {
		try (FileOutputStream fileOutputStream = new FileOutputStream(filePath);
				ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream()) {
			Map<EncodeHintType, Object> hints = Maps.newHashMap();
			// 设置字符集编码
			hints.put(EncodeHintType.CHARACTER_SET, "UTF-8");
			// ErrorCorrectionLevel：误差校正等级，L = ~7% correction、M = ~15%
			// correction、Q = ~25% correction、H = ~30% correction
			// 不设置时，默认为 L 等级，等级不一样，生成的图案不同，但扫描的结果是一样的
			hints.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.M);
			// 设置二维码边距，单位像素，值越小，二维码距离四周越近
			hints.put(EncodeHintType.MARGIN, 1);
			// 生成二维码矩阵
			BitMatrix bitMatrix = new MultiFormatWriter().encode(text,
					BarcodeFormat.QR_CODE, width, height, hints);
			// 写入文件
			MatrixToImageWriter.writeToStream(bitMatrix, PIC_FORMAT,
					byteArrayOutputStream);
			bitMatrix.clear();
			byteArrayOutputStream.writeTo(fileOutputStream);
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
	}

	/**
	 *
	 * 生成二维码
	 *
	 * @param filePath
	 *            filePath
	 * @param text
	 *            text
	 * @author liugang
	 * @since 2022/11/10 15:36
	 */
	public static void encodeQrCode(String filePath, String text) {
		encodeQrCode(filePath, text, WIDTH, HEIGHT);
	}

	/**
	 *
	 * 生成二维码
	 *
	 * @param text
	 *            text
	 * @author liugang
	 * @since 2022/11/10 15:36
	 */
	public static ByteArrayOutputStream encodeQrCode(String text, int width,
			int height) {
		try (ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream()) {
			Map<EncodeHintType, Object> hints = Maps.newHashMap();
			// 设置字符集编码
			hints.put(EncodeHintType.CHARACTER_SET, "UTF-8");
			// ErrorCorrectionLevel：误差校正等级，L = ~7% correction、M = ~15%
			// correction、Q = ~25% correction、H = ~30% correction
			// 不设置时，默认为 L 等级，等级不一样，生成的图案不同，但扫描的结果是一样的
			hints.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.M);
			// 设置二维码边距，单位像素，值越小，二维码距离四周越近
			hints.put(EncodeHintType.MARGIN, 1);
			// 生成二维码矩阵
			BitMatrix bitMatrix = new MultiFormatWriter().encode(text,
					BarcodeFormat.QR_CODE, width, height, hints);
			// 写入文件
			MatrixToImageWriter.writeToStream(bitMatrix, PIC_FORMAT,
					byteArrayOutputStream);
			bitMatrix.clear();
			return byteArrayOutputStream;
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
	}

	/**
	 *
	 * 生成二维码
	 *
	 * @param text
	 *            text
	 * @author liugang
	 * @since 2022/11/10 15:36
	 */
	public static ByteArrayOutputStream encodeQrCode(String text) {
		return encodeQrCode(text, WIDTH, HEIGHT);
	}
}
