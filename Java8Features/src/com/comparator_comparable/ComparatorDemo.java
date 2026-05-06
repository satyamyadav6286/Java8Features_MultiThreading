package com.comparator_comparable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ComparatorDemo {
	// Comparator Demo
	public static void main(String[] args) {

		Comparator<Integer> com = new Comparator<Integer>() {
			public int compare(Integer i, Integer j) {
				if (i % 10 > j % 10) {
					return 1;
				} else {
					return -1;
				}
			}
		};

		List<Integer> nums = new ArrayList<>();
		nums.add(43);
		nums.add(31);
		nums.add(72);
		nums.add(29);

		// Simple sorting
		Collections.sort(nums);
		System.out.println(nums);

		// Based on modulo logic
		Collections.sort(nums, com);
		System.out.println(nums);
	}
}
