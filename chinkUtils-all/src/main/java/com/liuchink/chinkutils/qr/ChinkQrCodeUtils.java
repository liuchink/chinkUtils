package com.liuchink.chinkutils.qr;

import com.google.common.collect.Maps;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.client.j2se.MatrixToImageConfig;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import lombok.extern.slf4j.Slf4j;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Map;

/**
 * 二维码
 *
 * @author liuchink
 * @since 2022/11/10 15:17
 */
@Slf4j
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

    private ChinkQrCodeUtils() {

    }

    /**
     *
     * 生成二维码
     *
     * @param logoPath logoPath
     * @param text text
     * @param height height
     * @param width width
     * @author liuchink
     * @since 2022/11/10 15:36
     */
    public static ByteArrayOutputStream encodeLogoQrCode(String logoPath, String text, int width, int height) {
        Map<EncodeHintType, Object> hints = Maps.newHashMap();
        // 内容编码格式
        hints.put(EncodeHintType.CHARACTER_SET, StandardCharsets.UTF_8);
        // 指定纠错等级
        hints.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.H);
        // 设置二维码边的空度，非负数
        hints.put(EncodeHintType.MARGIN, 1);
        try (ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream()) {
            // 输出原图片
            BitMatrix bitMatrix = new MultiFormatWriter().encode(text, BarcodeFormat.QR_CODE, width, height, hints);
            // MatrixToImageWriter.writeToStream(bitMatrix, PIC_FORMAT,
            // byteArrayOutputStream);
            MatrixToImageConfig matrixToImageConfig = new MatrixToImageConfig(0xFF000001, 0xFFFFFFFF);
            /*
             * 问题：生成二维码正常,生成带logo的二维码logo变成黑白
             * 原因：MatrixToImageConfig默认黑白，需要设置BLACK、WHITE
             * 解决：https://ququjioulai.iteye.com/blog/2254382
             */
            BufferedImage bufferedImage =
                logoMatrix(MatrixToImageWriter.toBufferedImage(bitMatrix, matrixToImageConfig), new File(logoPath));
            // 输出带logo图片
            ImageIO.write(bufferedImage, "gif", byteArrayOutputStream);
            return byteArrayOutputStream;
        } catch (Exception exception) {
            throw new RuntimeException(exception);
        }
    }

    /**
     *
     * 生成二维码
     *
     * @param filePath filePath
     * @param logoPath logoPath
     * @param text text
     * @author liuchink
     * @since 2022/11/10 15:36
     */
    public static void encodeLogoQrCode(String filePath, String logoPath, String text) {
        encodeLogoQrCode(filePath, logoPath, text, WIDTH, HEIGHT);
    }

    /**
     *
     * 生成二维码
     *
     * @param filePath filePath
     * @param logoPath logoPath
     * @param text text
     * @param width width
     * @param height height
     * @author liuchink
     * @since 2022/11/10 15:36
     */
    public static void encodeLogoQrCode(String filePath, String logoPath, String text, int width, int height) {
        Map<EncodeHintType, Object> hints = Maps.newHashMap();
        // 内容编码格式
        hints.put(EncodeHintType.CHARACTER_SET, StandardCharsets.UTF_8);
        // 指定纠错等级
        hints.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.H);
        // 设置二维码边的空度，非负数
        hints.put(EncodeHintType.MARGIN, 1);
        try {
            // 输出原图片
            BitMatrix bitMatrix = new MultiFormatWriter().encode(text, BarcodeFormat.QR_CODE, width, height, hints);
            MatrixToImageWriter.writeToPath(bitMatrix, PIC_FORMAT, new File(filePath).toPath());
            MatrixToImageConfig matrixToImageConfig = new MatrixToImageConfig(0xFF000001, 0xFFFFFFFF);
            /*
             * 问题：生成二维码正常,生成带logo的二维码logo变成黑白
             * 原因：MatrixToImageConfig默认黑白，需要设置BLACK、WHITE
             * 解决：https://ququjioulai.iteye.com/blog/2254382
             */
            BufferedImage bufferedImage =
                logoMatrix(MatrixToImageWriter.toBufferedImage(bitMatrix, matrixToImageConfig), new File(logoPath));
            // 输出带logo图片
            ImageIO.write(bufferedImage, "gif", new File(filePath));
        } catch (Exception exception) {
            throw new RuntimeException(exception);
        }

    }

    /**
     *
     * 生成二维码
     *
     * @param filePath filePath
     * @param text text
     * @author liuchink
     * @since 2022/11/10 15:36
     */
    public static void encodeQrCode(String filePath, String text) {
        encodeQrCode(filePath, text, WIDTH, HEIGHT);
    }

    /**
     *
     * 生成二维码
     *
     * @param filePath filePath
     * @param text text
     * @param width width
     * @param height height
     * @author liuchink
     * @since 2022/11/10 15:36
     */
    public static void encodeQrCode(String filePath, String text, int width, int height) {
        try (FileOutputStream fileOutputStream = new FileOutputStream(filePath);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream()) {
            Map<EncodeHintType, Object> hints = Maps.newHashMap();
            // 设置字符集编码
            hints.put(EncodeHintType.CHARACTER_SET, StandardCharsets.UTF_8);
            // ErrorCorrectionLevel：误差校正等级，L = ~7% correction、M = ~15%
            // correction、Q = ~25% correction、H = ~30% correction
            // 不设置时，默认为 L 等级，等级不一样，生成的图案不同，但扫描的结果是一样的
            hints.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.M);
            // 设置二维码边距，单位像素，值越小，二维码距离四周越近
            hints.put(EncodeHintType.MARGIN, 1);
            // 生成二维码矩阵
            BitMatrix bitMatrix = new MultiFormatWriter().encode(text, BarcodeFormat.QR_CODE, width, height, hints);
            // 写入文件
            MatrixToImageWriter.writeToStream(bitMatrix, PIC_FORMAT, byteArrayOutputStream);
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
     * @param text text
     * @author liuchink
     * @since 2022/11/10 15:36
     */
    public static ByteArrayOutputStream encodeQrCode(String text) {
        return encodeQrCode(text, WIDTH, HEIGHT);
    }

    /**
     *
     * 生成二维码
     *
     * @param text text
     * @param width width
     * @param height height
     * @author liuchink
     * @since 2022/11/10 15:36
     */
    public static ByteArrayOutputStream encodeQrCode(String text, int width, int height) {
        try (ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream()) {
            Map<EncodeHintType, Object> hints = Maps.newHashMap();
            // 设置字符集编码
            hints.put(EncodeHintType.CHARACTER_SET, StandardCharsets.UTF_8);
            // ErrorCorrectionLevel：误差校正等级，L = ~7% correction、M = ~15%
            // correction、Q = ~25% correction、H = ~30% correction
            // 不设置时，默认为 L 等级，等级不一样，生成的图案不同，但扫描的结果是一样的
            hints.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.M);
            // 设置二维码边距，单位像素，值越小，二维码距离四周越近
            hints.put(EncodeHintType.MARGIN, 1);
            // 生成二维码矩阵
            BitMatrix bitMatrix = new MultiFormatWriter().encode(text, BarcodeFormat.QR_CODE, width, height, hints);
            // 写入文件
            MatrixToImageWriter.writeToStream(bitMatrix, PIC_FORMAT, byteArrayOutputStream);
            bitMatrix.clear();
            return byteArrayOutputStream;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /**
     *
     * logo
     *
     * @param matrixImage matrixImage
     * @param logoFile logoFile
     *
     * @return java.awt.image.BufferedImage
     * @author liuchink
     * @since 2022/11/14 10:58
     */
    private static BufferedImage logoMatrix(BufferedImage matrixImage, File logoFile) throws IOException {
        // 读取二维码图片，并构建绘图对象
        Graphics2D g2 = matrixImage.createGraphics();
        int matrixWidth = matrixImage.getWidth();
        int matrixHeigh = matrixImage.getHeight();
        // 读取Logo图片
        BufferedImage logo = ImageIO.read(logoFile);
        // 开始绘制图片
        g2.drawImage(logo, matrixWidth / 5 * 2, matrixHeigh / 5 * 2, matrixWidth / 5, matrixHeigh / 5, null);
        BasicStroke stroke = new BasicStroke(5, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND);
        // 设置笔画对象
        g2.setStroke(stroke);
        // 指定弧度的圆角矩形
        RoundRectangle2D.Float round = new RoundRectangle2D.Float(matrixWidth / 5 * 2, matrixHeigh / 5 * 2,
            matrixWidth / 5, matrixHeigh / 5, 20, 20);
        g2.setColor(Color.white);
        // 绘制圆弧矩形
        g2.draw(round);
        // 设置logo 有一道灰色边框
        BasicStroke stroke2 = new BasicStroke(1, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND);
        // 设置笔画对象
        g2.setStroke(stroke2);
        RoundRectangle2D.Float round2 = new RoundRectangle2D.Float(matrixWidth / 5 * 2 + 2, matrixHeigh / 5 * 2 + 2,
            matrixWidth / 5 - 4, matrixHeigh / 5 - 4, 20, 20);
        g2.setColor(new Color(128, 128, 128));
        // 绘制圆弧矩形
        g2.draw(round2);
        g2.dispose();
        matrixImage.flush();
        return matrixImage;
    }
}
