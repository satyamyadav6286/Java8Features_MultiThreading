package com.streamAPI;

import java.util.Arrays;
import java.util.List;

public class Demo2 {
	public static void main(String[] args) {
		List<Integer> al1 = Arrays.asList(15, 12, 30, 150);

		al1.stream().filter(x -> x % 3 == 0 && x % 5 == 0).forEach(System.out::println);
	}
}
