package com.foreachloop;

import java.util.ArrayList;

public class Demo2 {
	public static void main(String[] args) {
		ArrayList al = new ArrayList();
		al.add(10);
		al.add(20);
		al.add("Hello");
		al.add(30);
		al.add(40);

		for (Object obj : al) {
			// Only cast if the object is actually an Integer
			if (obj instanceof Integer) {
				Integer i = (Integer) obj;    // Downcasting
				System.out.println(i);
			}
		}
	}
}