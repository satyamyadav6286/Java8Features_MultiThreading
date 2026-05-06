package com.streamAPI;

import java.util.Arrays;
import java.util.List;

public class Demo4 {
	public static void main(String[] args) {
		List<Integer> al1 = Arrays.asList(10, 20, 30, 40, 50);

		al1.stream().map(x -> x * x).forEach(System.out::println);
	}
}
