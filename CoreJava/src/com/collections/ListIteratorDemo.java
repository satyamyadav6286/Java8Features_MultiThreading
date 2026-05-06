package com.collections;

import java.util.ArrayList;
import java.util.ListIterator;

public class ListIteratorDemo {
	public static void main(String[] args) {
		ArrayList al = new ArrayList();
		al.add(10);
		al.add("A");
		al.add("Hi");
		al.add(null);

		// Iterating/traversing collection using for ListIterator
		// Iterating in first forward and then backward direction
		ListIterator li = al.listIterator();
		while (li.hasNext()) {
			System.out.println(li.next());
		}
		while (li.hasPrevious()) {
			System.out.println(li.previous());
		}
		System.out.println("================================");

		// Iterating in backward direction
		ListIterator li2 = al.listIterator(al.size());
		while (li2.hasPrevious()) {
			System.out.println(li2.previous());
		}
	}
}