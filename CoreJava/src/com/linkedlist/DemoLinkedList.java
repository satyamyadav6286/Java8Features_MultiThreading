package com.linkedlist;

import java.util.LinkedList;

public class DemoLinkedList {
	public static void main(String[] args) {
		LinkedList l = new LinkedList();
		l.add(10);
		l.add("Hi");
		l.add(20);
		l.add(30);

		for (Object o : l) {
			System.out.println(o);
		}
	}
}
