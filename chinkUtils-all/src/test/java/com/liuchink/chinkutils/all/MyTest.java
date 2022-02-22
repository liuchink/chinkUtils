package com.liuchink.chinkutils.all;

import cn.hutool.core.text.CharSequenceUtil;
import lombok.Data;
import org.junit.Test;

import com.google.common.base.Preconditions;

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

	@Data
	public class MyClass {
		private String name;
	}

}
