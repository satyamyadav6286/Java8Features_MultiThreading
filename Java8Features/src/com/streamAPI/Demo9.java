package com.streamAPI;

import java.util.Arrays;
import java.util.List;

public class Demo9 {
	public static void main(String[] args) {
		// WAJP to remove duplicate elements from a list and print them.
		System.out.println("Remove duplicate elements");
		List<Integer> al1 = Arrays.asList(15, 12, 13, 13, 14, 14, 10);
		al1.stream().distinct().forEach(System.out::println);

		// Remove Duplicates and sort the result
		System.out.println("Remove duplicates and sort");
		List<Integer> al2 = Arrays.asList(10, 12, 13, 13, 14, 14, 15);
		al2.stream().distinct().sorted().forEach(System.out::println);

		// Remove duplicate strings
		System.out.println("Remove duplicate strings");
		List<String> al3 = Arrays.asList("java", "python", "javascript", "java", "python");
		al3.stream().distinct().forEach(System.out::println);
	}
}
