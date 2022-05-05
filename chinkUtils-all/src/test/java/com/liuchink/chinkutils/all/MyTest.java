package com.liuchink.chinkutils.all;

import org.junit.Test;

import com.google.common.base.Preconditions;

import cn.hutool.core.text.CharSequenceUtil;
import lombok.Data;

/**
 * @author liugang
 * @since 2022/2/15 13:27
 */
public class MyTest {
	@Test
	public void test1() {
		MyClass myClass = null;
		MyClass xx = Preconditions.checkNotNull(myClass, "空了");
		System.out.println(xx.getName());
	}

	@Test
	public void test2() {
		String phone = "18646006388";
		System.out.println(CharSequenceUtil.subPre(phone, 7));
	}

	@Test
	public void test3() {
		System.out.println(str2HexStr("3040"));
	}

	@Test
	public void test4() {
		String s = "NP01";
		System.out.println(s.contains("N"));
		System.out.println(s.contains("np"));
	}

	@Test
	public void test5() {
		MyTestFace myTestFace = new MyTestFace() {
			@Override
			public void add(int x, int y) {
				System.out.println(x + y);
			}
		};
		MyTestFace myTestFace1 = (x, y) -> System.out.println(x + y);
		myTestFace1.add(10, 20);
	}

	@Data
	public class MyClass {
		private String name;
	}

	public static String str2HexStr(String str) {
		char[] chars = "0123456789ABCDEF".toCharArray();
		StringBuilder sb = new StringBuilder("");
		byte[] bs = str.getBytes();
		int bit;
		for (int i = 0; i < bs.length; i++) {
			bit = (bs[i] & 0x0f0) >> 4;
			sb.append(chars[bit]);
			bit = bs[i] & 0x0f;
			sb.append(chars[bit]);
			// sb.append(' ');
		}
		return sb.toString().trim();
	}

}
