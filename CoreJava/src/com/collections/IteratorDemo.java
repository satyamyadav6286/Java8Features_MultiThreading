package com.collections;

import java.util.ArrayList;
import java.util.Iterator;

public class IteratorDemo {
	public static void main(String[] args) {
		ArrayList al = new ArrayList();
		al.add(10);
		al.add("A");
		al.add("Hi");
		al.add(null);

		// Iterating/traversing collection using for loop
		for (int i = 0; i < al.size(); i++) {
			System.out.println(al.get(i));
		}

		// Iterating/traversing collection using for iterator
		Iterator i = al.iterator();
		while (i.hasNext()) {
			System.out.println(i.next());
		}

	}
}
