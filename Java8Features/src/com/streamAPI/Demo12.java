package com.streamAPI;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Demo12 {
	public static void main(String[] args) {
		//
		List<Integer> al = Arrays.asList(10, 4, 10, 12, 4, 34);
		int max = al.stream().max(Integer::compareTo).get();
		int min = al.stream().min(Integer::compareTo).get();

		System.out.println("Max = " + max);
		System.out.println("Min = " + min);
	}
}
