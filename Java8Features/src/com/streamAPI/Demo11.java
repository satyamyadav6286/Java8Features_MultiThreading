package com.streamAPI;

import java.util.Arrays;
import java.util.List;

public class Demo11 {

	public static void main(String[] args) {
		// Sum of all elements present in the arraylist
		List<Integer> al = Arrays.asList(10, 4, 10, 12, 4, 34);
		int sum = al.stream().reduce(0, (a, b) -> a + b);
		System.out.println("Sum = " + sum);
	}

}
