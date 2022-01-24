package com.liuchink.chinkutils.map;

import lombok.extern.slf4j.Slf4j;

/**
 * gis工具类
 *
 * @author liugang
 * @since 2018/7/24 10:35
 */
@Slf4j
public class ChinkGisUtils {
	/**
	 * 单位千米
	 */
	private static final double EARTH_RADIUS = 6378.137;

	private ChinkGisUtils() {

	}

	/**
	 * 根据经纬度计算两点之间的距离
	 *
	 * @param lat1
	 *            lat1
	 * @param lat2
	 *            lat2
	 * @param lng1
	 *            lng1
	 * @param lng2
	 *            lng2
	 * @return double
	 * @author liugang
	 * @since 2019/7/10 14:51
	 */
	public static double getDistance(double lat1, double lng1, double lat2,
			double lng2) {
		double radLat1 = getRadian(lat1);
		double radLat2 = getRadian(lat2);
		// 两点纬度差
		double a = radLat1 - radLat2;
		// 两点的经度差
		double b = getRadian(lng1) - getRadian(lng2);
		double s = 2 * Math
				.asin(Math.sqrt(Math.pow(Math.sin(a / 2), 2) + Math.cos(radLat1)
						* Math.cos(radLat2) * Math.pow(Math.sin(b / 2), 2)));
		s = s * EARTH_RADIUS;
		return s * 1000;
	}

	/**
	 * 角度弧度计算公式
	 *
	 * @param degree
	 *            degree
	 * @return double
	 * @author liugang
	 * @since 2019/7/10 14:50
	 */
	private static double getRadian(double degree) {
		return degree * Math.PI / 180.0;
	}
}
