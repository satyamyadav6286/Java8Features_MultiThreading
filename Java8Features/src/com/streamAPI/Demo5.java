package com.streamAPI;

import java.util.Arrays;
import java.util.List;

public class Demo5 {
	public static void main(String[] args) {
		// 1. Convert all strings to lowercase
		// 2. Add 10 to each number
		// 3. Get length of each string

		List<String> al1 = Arrays.asList("Satyam", "yadav");
		al1.stream().map(x -> x.toUpperCase()).forEach(System.out::println);

		List<Integer> al2 = Arrays.asList(10, 20, 30, 40, 50);
		al2.stream().map(x -> x + 10).forEach(System.out::println);

		List<String> al3 = Arrays.asList("Satyam", "YADAV");
		al3.stream().map(x -> x.length()).forEach(System.out::println);
	}
}
