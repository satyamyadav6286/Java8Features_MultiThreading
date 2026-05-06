package com.streamAPI;

import java.util.Arrays;
import java.util.List;

public class Demo8 {
	public static void main(String[] args) {
		// WAJP to sort numbers in ascending order and print them
		System.out.println("Ascending order");
		List<Integer> al1 = Arrays.asList(50, 40, 100, 20);
		al1.stream().sorted().forEach(System.out::println);

		// WAJP to sort numbers in descending order and print them
		System.out.println("Descending order");
		List<Integer> al2 = Arrays.asList(50, 40, 100, 20);
		al2.stream().sorted((n1, n2) -> n2 - n1).forEach(System.out::println);

		// WAJP to sort strings in alphabetical order
		System.out.println("Alphabetical order");
		List<String> al3 = Arrays.asList("zebra", "apple", "man", "cat");
		al3.stream().sorted().forEach(System.out::println);

		// WAJP to sort strings based on length
		System.out.println("Sort strings based on length");
		List<String> al4 = Arrays.asList("zebra", "apples", "in", "cat");
		al4.stream().sorted((n1, n2) -> n1.length() - n2.length()).forEach(System.out::println);
	}
}
