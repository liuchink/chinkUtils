package com.liuchink.chinkutils.all;

import lombok.Data;
import org.jetbrains.annotations.NotNull;

/**
 * @author liugang
 * @since 2023/3/10 15:01
 */
@Data
public class TestClass implements Comparable<TestClass> {
	private Integer age;

	@Override
	public int compareTo(@NotNull TestClass o) {
		return o.age - this.age;
	}
}
