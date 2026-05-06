package com.hashset;

import java.util.HashSet;
import java.util.Iterator;

public class HashSetDemo {
	public static void main(String[] args) {
		HashSet hs = new HashSet();
		hs.add(10);
		hs.add(20);
		hs.add("Hi");
		hs.add(12);
		hs.add(null);
		hs.add(null);
		hs.add('A');
		System.out.println(hs);

		Iterator i = hs.iterator();
		while (i.hasNext()) {
			System.out.println(i.next());
		}
		System.out.println("==================");
		for(Object o: hs) {
			System.out.println(o);
		}
	}
}
