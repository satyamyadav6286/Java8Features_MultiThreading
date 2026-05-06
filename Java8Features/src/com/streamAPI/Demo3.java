package com.streamAPI;

import java.util.Arrays;
import java.util.List;

public class Demo3 {
	public static void main(String[] args) {
		List<String> al1 = Arrays.asList("hello", "java", "apple", "banana");

		al1.stream().filter(s -> s.startsWith("a") || s.startsWith("A")).forEach(System.out::println);
	}
}
