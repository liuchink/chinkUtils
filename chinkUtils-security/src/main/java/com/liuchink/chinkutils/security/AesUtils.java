package com.liuchink.chinkutils.security;

import cn.hutool.crypto.Mode;
import cn.hutool.crypto.Padding;
import cn.hutool.crypto.symmetric.AES;

import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.Base64;

/**
 * AES 加解密组件，key 由调用方传入。
 *
 * CBC 模式： - 默认：IV 每次随机生成，密文格式为 base64( iv(16字节) + cipherBytes ) - 自定义 IV：可传入 IV，但仍会把 IV 拼到密文前，解密时用原有 decrypt 即可 -
 * 纯密文：使用 encryptNoIv，密文只含 cipher，解密时必须用 decryptWithIv 传相同 IV
 *
 * ECB 模式：不需要 IV，密文格式为 base64( cipherBytes )
 */
public class AesUtils {

    private static final int IV_LENGTH = 16;

    /** 安全随机源，线程安全，可复用 */
    private static final SecureRandom SECURE_RANDOM = new SecureRandom();

    // ==================== 原有方法：默认 CBC，随机 IV，密文含 IV ====================

    /**
     * 加密，默认 CBC 模式，随机 IV。
     */
    public static String encrypt(String content, String key) {
        return encrypt(content, key, Mode.CBC);
    }

    /**
     * 加密，指定模式，随机 IV（仅 CBC 有效）。
     */
    public static String encrypt(String content, String key, Mode mode) {
        return encrypt(content, key, mode, (byte[])null);
    }

    /**
     * 解密，默认 CBC 模式。 密文格式：base64( iv(16字节) + cipherBytes )
     */
    public static String decrypt(String base64, String key) {
        return decrypt(base64, key, Mode.CBC);
    }

    /**
     * 解密，指定模式。 CBC 密文格式：base64( iv(16字节) + cipherBytes ) ECB 密文格式：base64( cipherBytes )
     */
    public static String decrypt(String base64, String key, Mode mode) {
        if (base64 == null) {
            return null;
        }
        byte[] keyBytes = validateKey(key);

        byte[] all;
        try {
            all = Base64.getDecoder().decode(base64);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("AES密文格式非法，不是合法base64");
        }

        if (mode == Mode.ECB) {
            if (all.length == 0) {
                throw new RuntimeException("AES密文长度非法");
            }
            AES aes = new AES(Mode.ECB, Padding.PKCS5Padding, keyBytes);
            byte[] plainBytes = aes.decrypt(all);
            return new String(plainBytes, StandardCharsets.UTF_8);
        }

        if (mode == Mode.CBC) {
            if (all.length <= IV_LENGTH) {
                throw new RuntimeException("AES密文长度非法");
            }
            byte[] ivBytes = new byte[IV_LENGTH];
            byte[] cipherBytes = new byte[all.length - IV_LENGTH];
            System.arraycopy(all, 0, ivBytes, 0, IV_LENGTH);
            System.arraycopy(all, IV_LENGTH, cipherBytes, 0, cipherBytes.length);

            AES aes = new AES(Mode.CBC, Padding.PKCS5Padding, keyBytes, ivBytes);
            byte[] plainBytes = aes.decrypt(cipherBytes);
            return new String(plainBytes, StandardCharsets.UTF_8);
        }

        throw new RuntimeException("不支持的AES模式：" + mode);
    }

    // ==================== 新增：支持自定义 IV，密文仍然包含 IV ====================

    /**
     * 加密，默认 CBC 模式，使用自定义 IV。 密文格式仍为 base64(iv + cipher)，因此解密时用原有 decrypt 方法即可，不需要再传 IV。
     */
    public static String encrypt(String content, String key, String iv) {
        return encrypt(content, key, Mode.CBC, iv);
    }

    /**
     * 加密，指定模式，使用自定义 IV（String 按 UTF-8 转为字节，必须 16 字节）。 只有 CBC 模式支持 IV；ECB 传入 IV 会抛异常。 如果 iv 为 null，则 CBC 下等同于随机 IV。
     */
    public static String encrypt(String content, String key, Mode mode, String iv) {
        return encrypt(content, key, mode, iv == null ? null : iv.getBytes(StandardCharsets.UTF_8));
    }

    /**
     * 加密，指定模式，使用自定义 IV（byte[]，长度必须 16）。 密文格式仍为 base64(iv + cipher)，解密用原有 decrypt 即可。
     */
    public static String encrypt(String content, String key, Mode mode, byte[] ivBytes) {
        if (content == null) {
            return null;
        }
        byte[] keyBytes = validateKey(key);
        byte[] plainBytes = content.getBytes(StandardCharsets.UTF_8);

        if (mode == Mode.ECB) {
            if (ivBytes != null) {
                throw new RuntimeException("ECB模式不支持IV");
            }
            AES aes = new AES(Mode.ECB, Padding.PKCS5Padding, keyBytes);
            return aes.encryptBase64(plainBytes);
        }

        if (mode == Mode.CBC) {
            byte[] useIv = validateIv(ivBytes);
            if (useIv == null) {
                useIv = new byte[IV_LENGTH];
                SECURE_RANDOM.nextBytes(useIv);
            }

            AES aes = new AES(Mode.CBC, Padding.PKCS5Padding, keyBytes, useIv);
            byte[] cipherBytes = aes.encrypt(plainBytes);

            byte[] result = new byte[IV_LENGTH + cipherBytes.length];
            System.arraycopy(useIv, 0, result, 0, IV_LENGTH);
            System.arraycopy(cipherBytes, 0, result, IV_LENGTH, cipherBytes.length);

            return Base64.getEncoder().encodeToString(result);
        }

        throw new RuntimeException("不支持的AES模式：" + mode);
    }

    // ==================== 新增：支持自定义 IV，密文不包含 IV（纯密文） ====================

    /**
     * 加密，默认 CBC，使用自定义 IV，返回纯密文（不包含 IV）。 解密时必须使用 decryptWithIv 并传入相同 IV。
     */
    public static String encryptNoIv(String content, String key, String iv) {
        return encryptNoIv(content, key, Mode.CBC, iv);
    }

    public static String encryptNoIv(String content, String key, Mode mode, String iv) {
        return encryptNoIv(content, key, mode, iv == null ? null : iv.getBytes(StandardCharsets.UTF_8));
    }

    public static String encryptNoIv(String content, String key, Mode mode, byte[] ivBytes) {
        if (content == null) {
            return null;
        }
        byte[] keyBytes = validateKey(key);
        byte[] plainBytes = content.getBytes(StandardCharsets.UTF_8);

        if (mode == Mode.ECB) {
            if (ivBytes != null) {
                throw new RuntimeException("ECB模式不支持IV");
            }
            AES aes = new AES(Mode.ECB, Padding.PKCS5Padding, keyBytes);
            return aes.encryptBase64(plainBytes);
        }

        if (mode == Mode.CBC) {
            byte[] useIv = validateIv(ivBytes);
            if (useIv == null) {
                throw new RuntimeException("CBC纯密文加密必须指定IV");
            }
            AES aes = new AES(Mode.CBC, Padding.PKCS5Padding, keyBytes, useIv);
            return aes.encryptBase64(plainBytes);
        }

        throw new RuntimeException("不支持的AES模式：" + mode);
    }

    /**
     * 解密纯密文，默认 CBC，使用自定义 IV。
     */
    public static String decryptWithIv(String base64, String key, String iv) {
        return decryptWithIv(base64, key, Mode.CBC, iv);
    }

    public static String decryptWithIv(String base64, String key, Mode mode, String iv) {
        return decryptWithIv(base64, key, mode, iv == null ? null : iv.getBytes(StandardCharsets.UTF_8));
    }

    public static String decryptWithIv(String base64, String key, Mode mode, byte[] ivBytes) {
        if (base64 == null) {
            return null;
        }
        byte[] keyBytes = validateKey(key);

        byte[] all;
        try {
            all = Base64.getDecoder().decode(base64);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("AES密文格式非法，不是合法base64");
        }

        if (mode == Mode.ECB) {
            if (ivBytes != null) {
                throw new RuntimeException("ECB模式不支持IV");
            }
            if (all.length == 0) {
                throw new RuntimeException("AES密文长度非法");
            }
            AES aes = new AES(Mode.ECB, Padding.PKCS5Padding, keyBytes);
            byte[] plainBytes = aes.decrypt(all);
            return new String(plainBytes, StandardCharsets.UTF_8);
        }

        if (mode == Mode.CBC) {
            byte[] useIv = validateIv(ivBytes);
            if (useIv == null) {
                throw new RuntimeException("CBC解密必须指定IV");
            }
            if (all.length == 0) {
                throw new RuntimeException("AES密文长度非法");
            }
            AES aes = new AES(Mode.CBC, Padding.PKCS5Padding, keyBytes, useIv);
            byte[] plainBytes = aes.decrypt(all);
            return new String(plainBytes, StandardCharsets.UTF_8);
        }

        throw new RuntimeException("不支持的AES模式：" + mode);
    }

    // ==================== 校验方法 ====================

    /**
     * 校验 key 并返回 UTF-8 字节数组。
     */
    private static byte[] validateKey(String key) {
        if (key == null || key.isEmpty()) {
            throw new RuntimeException("AES密钥不能为空");
        }
        byte[] keyBytes = key.getBytes(StandardCharsets.UTF_8);
        int len = keyBytes.length;
        if (len != 16 && len != 24 && len != 32) {
            throw new RuntimeException("AES密钥长度非法，UTF-8后必须为16/24/32 字节，当前为" + len);
        }
        return keyBytes;
    }

    /**
     * 校验 IV，允许为 null（表示随机 IV）。
     */
    private static byte[] validateIv(byte[] ivBytes) {
        if (ivBytes == null) {
            return null;
        }
        if (ivBytes.length != IV_LENGTH) {
            throw new RuntimeException("AES IV长度非法，必须为" + IV_LENGTH + "字节，当前为" + ivBytes.length);
        }
        return ivBytes;
    }

    public static void main(String[] args) {
        String key = "1234567890abcdef";
        String iv = "abcdef1234567890"; // 16 字节

        // 1. 原有：随机 IV，密文含 IV
        String cipher1 = AesUtils.encrypt("hello world", key);
        System.out.println("随机 IV 密文: " + cipher1);
        System.out.println("解密: " + AesUtils.decrypt(cipher1, key));

        // 2. 自定义 IV，密文仍含 IV，解密用原有 decrypt
        String cipher2 = AesUtils.encrypt("hello world", key, iv);
        System.out.println("自定义 IV 密文(含IV): " + cipher2);
        System.out.println("解密: " + AesUtils.decrypt(cipher2, key));

        // 3. 自定义 IV，纯密文，解密需传 IV
        String cipher3 = AesUtils.encryptNoIv("hello world", key, iv);
        System.out.println("自定义 IV 纯密文: " + cipher3);
        System.out.println("解密: " + AesUtils.decryptWithIv(cipher3, key, iv));
    }
}