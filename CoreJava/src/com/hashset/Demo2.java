package com.hashset;

import java.util.Arrays;
import java.util.HashSet;

public class Demo2 {
	public static void main(String[] args) {
		int[] arr = { 10, 20, 30, 40, 50 };
		HashSet<Integer> hs = new HashSet();
		for (int i = 0; i < arr.length; i++) {
			hs.add(arr[i]);
		}
		System.out.println(hs);

		// Using for each loop
		for (Integer i : hs) {
			System.out.println(i);
		}
	}
}
