package com.hashmap;

import java.util.HashMap;
import java.util.Set;

public class Demo2 {
	public static void main(String[] args) {
		HashMap<String, Integer> hm = new HashMap();
		hm.put("Samsung", 10);
		hm.put("IPhone", 5);
		hm.put("Oppo", 3);
		hm.put("MotoG", 13);
		hm.put("Vivo", 8);
		System.out.println(hm);

		// Convert map to set using KeySet(), Only keys
		Set s = hm.keySet();
		for (Object obj : s) {
			System.out.println(obj + "->" + hm.get(obj));
		}

		// Convert map to set using entrySet(), both keys and values
		Set s1 = hm.entrySet();
		for (Object obj : s1) {
			System.out.println(obj);
		}
	}
}
