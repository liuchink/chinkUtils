package com.liuchink.chinkutils.system;

/**
 * @author liugang
 * @since 2022/2/22 16:45
 */
public class ChinkSystemTypeUtils {
	private static final String OS = System.getProperty("os.name")
			.toLowerCase();
	private static final ChinkSystemTypeUtils INSTANCE = new ChinkSystemTypeUtils();
	private SystemType systemType;

	private ChinkSystemTypeUtils() {

	}

	/**
	 * 
	 * 系统判断
	 * 
	 * @return boolean
	 * @author liugang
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
	 * @author liugang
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
	 * @author liugang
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
	 * @author liugang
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
	 * @author liugang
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
	 * @author liugang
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
	 * @author liugang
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
	 * @author liugang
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
	 * @author liugang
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
	 * @author liugang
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
	 * @author liugang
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
	 * @author liugang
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
	 * @author liugang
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
	 * @author liugang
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
	 * @author liugang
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
	 * @author liugang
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
	 * @author liugang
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
	 * @author liugang
	 * @since 2022/2/22 17:10
	 */
	public static SystemType getOsName() {
		if (isAix()) {
			INSTANCE.systemType = SystemType.AIX;
		} else if (isDigitalUnix()) {
			INSTANCE.systemType = SystemType.DIGITAL_UNIX;
		} else if (isFreeBsd()) {
			INSTANCE.systemType = SystemType.FREEBSD;
		} else if (isHpUx()) {
			INSTANCE.systemType = SystemType.HP_UX;
		} else if (isIrix()) {
			INSTANCE.systemType = SystemType.IRIX;
		} else if (isLinux()) {
			INSTANCE.systemType = SystemType.LINUX;
		} else if (isMac()) {
			INSTANCE.systemType = SystemType.MAC_OS;
		} else if (isMacX()) {
			INSTANCE.systemType = SystemType.MAC_OS_X;
		} else if (isMpeiX()) {
			INSTANCE.systemType = SystemType.MPEIX;
		} else if (isNetWare()) {
			INSTANCE.systemType = SystemType.NETWARE_411;
		} else if (isOpenVms()) {
			INSTANCE.systemType = SystemType.OPENVMS;
		} else if (isOs2()) {
			INSTANCE.systemType = SystemType.OS2;
		} else if (isOs390()) {
			INSTANCE.systemType = SystemType.OS390;
		} else if (isOsf1()) {
			INSTANCE.systemType = SystemType.OSF1;
		} else if (isSolaris()) {
			INSTANCE.systemType = SystemType.SOLARIS;
		} else if (isSunOs()) {
			INSTANCE.systemType = SystemType.SUNOS;
		} else if (isWindows()) {
			INSTANCE.systemType = SystemType.WINDOWS;
		} else {
			INSTANCE.systemType = SystemType.OTHERS;
		}
		return INSTANCE.systemType;
	}
}
