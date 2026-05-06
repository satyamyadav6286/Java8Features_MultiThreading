package com.streamAPI;

import java.util.Arrays;
import java.util.List;

public class Demo1 {
	public static void main(String[] args) {
		List<Integer> al1 = Arrays.asList(101, 102, 103, 104, 105);

		al1.stream().filter(x -> x % 2 == 0).forEach(System.out::println);
	}
}
