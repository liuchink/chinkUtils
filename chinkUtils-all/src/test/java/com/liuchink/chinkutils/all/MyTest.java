package com.liuchink.chinkutils.all;

import java.util.Collection;
import java.util.List;

import org.junit.Test;

import com.google.common.base.Preconditions;
import com.google.common.collect.Lists;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.text.CharSequenceUtil;
import cn.hutool.core.util.DesensitizedUtil;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

/**
 * @author liugang
 * @since 2022/2/15 13:27
 */
@Slf4j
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

	@Test
	public void test6() {
		List<MyClass> list1 = Lists.newArrayList();
		List<MyClass> list2 = Lists.newArrayList();
		MyClass myClass1 = new MyClass();
		myClass1.setName("你");
		list1.add(myClass1);
		MyClass myClass2 = new MyClass();
		myClass1.setName("我");
		list1.add(myClass2);
		MyClass myClass3 = new MyClass();
		myClass1.setName("你");
		list2.add(myClass3);
		MyClass myClass4 = new MyClass();
		myClass1.setName("他");
		list2.add(myClass4);
		Collection<MyClass> intersection = CollUtil.intersection(list1, list2);
		log.info("intersection:{}", intersection);
	}

	@Test
	public void test7() {
		String phone = "18646006388";
		String card = "";
		System.out.println(DesensitizedUtil.mobilePhone(phone));
		System.out.println(DesensitizedUtil.idCardNum(card,6,4));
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
