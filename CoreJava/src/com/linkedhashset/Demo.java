package com.linkedhashset;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;

public class Demo {
	public static void main(String[] args) {
		LinkedHashSet<Integer> hs = new LinkedHashSet();
		hs.add(10);
		hs.add(20);
		hs.add(5);
		hs.add(7);

		/*
		 * Note: To convert HashSet or LinkedHashSet, we need to convert them, either
		 * into list type or treeset
		 */

		ArrayList al = new ArrayList(hs);
		Collections.sort(al);
		System.out.println(al);
		for (Object o : al) {
			System.out.println(o);
		}
	}
}
