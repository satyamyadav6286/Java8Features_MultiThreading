package com.streamAPI;

import java.util.Arrays;
import java.util.List;

public class Demo10 {
	public static void main(String[] args) {
		// WAJP to print only the first 3 elements from a list.
		System.out.println("Only First 3 elements");
		List<Integer> al1 = Arrays.asList(10, 12, 15, 17, 9, 2);
		al1.stream().limit(3).forEach(System.out::println);

		// Print first 2 even numbers
		System.out.println("First 2 even numbers");
		List<Integer> al2 = Arrays.asList(10, 12, 15, 17, 9, 2);
		al2.stream().filter(x -> x % 2 == 0).limit(2).forEach(System.out::println);

		// Convert first 3 strings to uppercase
		System.out.println("First 3 strings to uppercase");
		List<String> al3 = Arrays.asList("java", "python", "javascript", "ruby");
		al3.stream().limit(3).map(x -> x.toUpperCase()).forEach(System.out::println);

		// sort and then print first 4 smallest numbers
		System.out.println("Sort and print first 4 smallest numbers");
		List<Integer> al4 = Arrays.asList(9, 8, 11, 4, 7, 12);
		al4.stream().sorted().limit(4).forEach(System.out::println);
	}
}
