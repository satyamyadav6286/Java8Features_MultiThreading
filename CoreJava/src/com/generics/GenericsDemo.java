package com.generics;

import java.util.ArrayList;

public class GenericsDemo {
	public static void main(String[] args) {
		ArrayList<Integer> al = new ArrayList<Integer>();
		al.add(10);
		al.add(20);
		al.add(80);
		al.add(40);

		// Traversing using for each loop
		for (Integer i : al) {
			if (i > 10)
				System.out.println(i);
		}
	}
}
