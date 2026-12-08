package com.liuchink.chinkutils.system;

import java.util.Arrays;
import java.util.List;
import java.util.function.BooleanSupplier;

/**
 * @author liuchink
 * @since 2022/2/22 16:45
 */
public class ChinkSystemTypeUtils {
    private static final String OS = System.getProperty("os.name").toLowerCase();
    private static final ChinkSystemTypeUtils INSTANCE = new ChinkSystemTypeUtils();
    private static final List<SystemChecker> CHECKERS =
        Arrays.asList(new SystemChecker(SystemType.AIX, ChinkSystemTypeUtils::isAix),
            new SystemChecker(SystemType.DIGITAL_UNIX, ChinkSystemTypeUtils::isDigitalUnix),
            new SystemChecker(SystemType.FREEBSD, ChinkSystemTypeUtils::isFreeBsd),
            new SystemChecker(SystemType.HP_UX, ChinkSystemTypeUtils::isHpUx),
            new SystemChecker(SystemType.IRIX, ChinkSystemTypeUtils::isIrix),
            new SystemChecker(SystemType.LINUX, ChinkSystemTypeUtils::isLinux),
            new SystemChecker(SystemType.MAC_OS, ChinkSystemTypeUtils::isMac),
            new SystemChecker(SystemType.MAC_OS_X, ChinkSystemTypeUtils::isMacX),
            new SystemChecker(SystemType.MPEIX, ChinkSystemTypeUtils::isMpeiX),
            new SystemChecker(SystemType.NETWARE_411, ChinkSystemTypeUtils::isNetWare),
            new SystemChecker(SystemType.OPENVMS, ChinkSystemTypeUtils::isOpenVms),
            new SystemChecker(SystemType.OS2, ChinkSystemTypeUtils::isOs2),
            new SystemChecker(SystemType.OS390, ChinkSystemTypeUtils::isOs390),
            new SystemChecker(SystemType.OSF1, ChinkSystemTypeUtils::isOsf1),
            new SystemChecker(SystemType.SOLARIS, ChinkSystemTypeUtils::isSolaris),
            new SystemChecker(SystemType.SUNOS, ChinkSystemTypeUtils::isSunOs),
            new SystemChecker(SystemType.WINDOWS, ChinkSystemTypeUtils::isWindows));
    private SystemType systemType;

    private ChinkSystemTypeUtils() {

    }

    private static class SystemChecker {
        final SystemType type;
        final BooleanSupplier checker;

        SystemChecker(SystemType type, BooleanSupplier checker) {
            this.type = type;
            this.checker = checker;
        }
    }

    /**
     *
     * 系统判断
     *
     * @return boolean
     * @author liuchink
     * @since 2022/2/22 17:09
     */
    public static boolean isLinux() {
        return OS.contains("linux");
    }

    /**
     *
     * 系统判断
     *
     * @return boolean
     * @author liuchink
     * @since 2022/2/22 17:09
     */
    public static boolean isMac() {
        return OS.contains("mac") && OS.contains("os") && !OS.contains("x");
    }

    /**
     *
     * 系统判断
     *
     * @return boolean
     * @author liuchink
     * @since 2022/2/22 17:09
     */
    public static boolean isMacX() {
        return OS.contains("mac") && OS.contains("os") && OS.contains("x");
    }

    /**
     *
     * 系统判断
     *
     * @return boolean
     * @author liuchink
     * @since 2022/2/22 17:09
     */
    public static boolean isWindows() {
        return OS.contains("windows");
    }

    /**
     *
     * 系统判断
     *
     * @return boolean
     * @author liuchink
     * @since 2022/2/22 17:09
     */
    public static boolean isOs2() {
        return OS.contains("os/2");
    }

    /**
     *
     * 系统判断
     *
     * @return boolean
     * @author liuchink
     * @since 2022/2/22 17:09
     */
    public static boolean isSolaris() {
        return OS.contains("solaris");
    }

    /**
     *
     * 系统判断
     *
     * @return boolean
     * @author liuchink
     * @since 2022/2/22 17:09
     */
    public static boolean isSunOs() {
        return OS.contains("sunos");
    }

    /**
     *
     * 系统判断
     *
     * @return boolean
     * @author liuchink
     * @since 2022/2/22 17:09
     */
    public static boolean isMpeiX() {
        return OS.contains("mpe/ix");
    }

    /**
     *
     * 系统判断
     *
     * @return boolean
     * @author liuchink
     * @since 2022/2/22 17:09
     */
    public static boolean isHpUx() {
        return OS.contains("hp-ux");
    }

    /**
     *
     * 系统判断
     *
     * @return boolean
     * @author liuchink
     * @since 2022/2/22 17:09
     */
    public static boolean isAix() {
        return OS.contains("aix");
    }

    /**
     *
     * 系统判断
     *
     * @return boolean
     * @author liuchink
     * @since 2022/2/22 17:09
     */
    public static boolean isOs390() {
        return OS.contains("os/390");
    }

    /**
     *
     * 系统判断
     *
     * @return boolean
     * @author liuchink
     * @since 2022/2/22 17:09
     */
    public static boolean isFreeBsd() {
        return OS.contains("freebsd");
    }

    /**
     *
     * 系统判断
     *
     * @return boolean
     * @author liuchink
     * @since 2022/2/22 17:09
     */
    public static boolean isIrix() {
        return OS.contains("irix");
    }

    /**
     *
     * 系统判断
     *
     * @return boolean
     * @author liuchink
     * @since 2022/2/22 17:09
     */
    public static boolean isDigitalUnix() {
        return OS.contains("digital") && OS.contains("unix");
    }

    /**
     *
     * 系统判断
     *
     * @return boolean
     * @author liuchink
     * @since 2022/2/22 17:09
     */
    public static boolean isNetWare() {
        return OS.contains("netware");
    }

    /**
     *
     * 系统判断
     *
     * @return boolean
     * @author liuchink
     * @since 2022/2/22 17:09
     */
    public static boolean isOsf1() {
        return OS.contains("osf1");
    }

    /**
     *
     * 系统判断
     *
     * @return boolean
     * @author liuchink
     * @since 2022/2/22 17:09
     */
    public static boolean isOpenVms() {
        return OS.contains("openvms");
    }

    /**
     *
     * 获取系统名称
     *
     * @return com.liuchink.chinkutils.system.SystemType
     * @author liuchink
     * @since 2022/2/22 17:10
     */
    public static SystemType getOsName() {
        if (INSTANCE.systemType != null) {
            return INSTANCE.systemType;
        }

        for (SystemChecker checker : CHECKERS) {
            if (checker.checker.getAsBoolean()) {
                INSTANCE.systemType = checker.type;
                return INSTANCE.systemType;
            }
        }

        INSTANCE.systemType = SystemType.OTHERS;
        return INSTANCE.systemType;
    }
}
