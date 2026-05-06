package com.collections;

import java.util.ArrayList;

public class ForEachLoop {
	public static void main(String[] args) {
		ArrayList al = new ArrayList();
		al.add(10);
		al.add("A");
		al.add("Hi");
		al.add(null);

		// Traversing using for each loop
		for (Object obj : al) {
			System.out.println(obj);
		}
	}
}
