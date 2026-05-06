package com.streamAPI;

import java.util.Arrays;
import java.util.List;

public class Demo7 {
	public static void main(String[] args) {
		// 1. Convert to uppercase only strings with length>4
		// 2. Square only even numbers
		// 3. Add 5 to number divisible by 3

		List<String> al1 = Arrays.asList("java", "python", "javascript");
		al1.stream().filter(x -> x.length() > 4).map(x -> x.toUpperCase()).forEach(System.out::println);

		List<Integer> al2 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);
		al2.stream().filter(x -> x % 2 == 0).map(x -> x * x).forEach(System.out::println);

		List<Integer> al3 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);
		al3.stream().filter(x -> x % 3 == 0).map(x -> x + 5).forEach(System.out::println);
	}
}
