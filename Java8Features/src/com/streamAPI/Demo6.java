package com.streamAPI;

import java.util.Arrays;
import java.util.List;

public class Demo6 {
	public static void main(String[] args) {
		// WAJP to double only numbers greater than 10 and print them.
		List<Integer> al1 = Arrays.asList(9, 11, 20, 40, 8, 100, 5);

		al1.stream().filter(x -> x > 10).map(x -> x * 2).forEach(System.out::println);
	}
}
