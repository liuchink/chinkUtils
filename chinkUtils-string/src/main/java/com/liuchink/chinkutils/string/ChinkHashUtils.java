package com.liuchink.chinkutils.string;

import lombok.Data;

/**
 * @author liugang
 * @since 2024/05/11 09:54
 */
@Data
public class ChinkHashUtils {

    private ChinkHashUtils() {

    }

    public static int getHashCode(Object object) {
        return object.getClass().hashCode();
    }

    public static int getCrc(byte[] bytes) {
        int crc = 0xFFFF;
        for (byte b : bytes) {
            crc ^= b & 0xFF;
            for (int i = 0; i < 8; i++) {
                if ((crc & 1) == 1) {
                    crc = (crc >>> 1) ^ 0xA001;
                } else {
                    crc = crc >>> 1;
                }
            }
        }
        return crc;
    }
}
