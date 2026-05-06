package com.hashmap;

import java.util.HashMap;

public class Demo {
	public static void main(String[] args) {
		HashMap hm = new HashMap();
		hm.put(10, "Hello");
		hm.put("Hi", 12.5);
		hm.put(true, "Arjun");
		hm.put(10.5, 400);
		hm.put(null, 'A');
		hm.put('Z', false);

		System.out.println(hm);

		HashMap hm1 = new HashMap();
		hm1.putAll(hm);
		hm1.remove(10.5);
		System.out.println(hm1);
		System.out.println(hm1.containsKey('A'));
		System.out.println(hm1.containsValue('A'));
		System.out.println(hm1.containsKey('Z'));
		System.out.println(hm1.size());
		System.out.println(hm.size());

		System.out.println(hm1.get(10));
		hm1.clear();
		System.out.println(hm1.isEmpty());
		System.out.println(hm.isEmpty());
	}
}
