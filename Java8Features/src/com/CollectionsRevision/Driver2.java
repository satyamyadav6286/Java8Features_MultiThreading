package com.CollectionsRevision;

import java.util.ArrayList;

public class Driver2 {
	public static void main(String[] args) {
		ArrayList<Student> al = new ArrayList<Student>();

		al.add(new Student(101, "motu", 8.9f, 40, "furfuri"));
		al.add(new Student(121, "patlu", 9.9f, 45, "furfuri"));
		al.add(new Student(111, "jatka", 9.9f, 60, "furfuri"));
		al.add(new Student(101, "chingam", 6.9f, 50, "furfuri"));
		al.add(new Student(131, "gasita", 5.9f, 44, "furfuri"));

//		// 1.Searching the attribute is present in a object or not
//		System.out.println("Searching attributes in an object");
//		int keyId = 121;
//
//		boolean found = false;
//		for (Student s : al) {
//			if (s.id == keyId) {
//				System.out.println(s);
//				found = true;
//				break;
//			}
//		}
//
//		if (!found) {
//			System.out.println("Element not exist");
//		}

//		// 2.Removing the attributes matching objects in an objects
//		// Note: It is not recommended to use loops for removing or adding objects in a
//		// collection
//		// We might get ConcurrentModificationException
//		System.out.println("Removing attributes matching object in an objects");
//		int keyId = 121;
//
//		boolean found = false;
//		for (Student s : al) {
//			if (s.id == keyId) {
//				al.remove(s);
//				found = true;
//				break;
//			}
//		}
//
//		if (!found) {
//			System.out.println("Element not exist");
//		}
//		System.out.println(al);

		// 3.Removing the object by storing the address found in a loop
		System.out.println("Removing the object by storing the address found in a loop");
		int keyId = 121;

		Student toberemoved = null;
		for (Student s : al) {
			if (s.id == keyId) {
				toberemoved = s;
				break;
			}
		}

		if (toberemoved != null) {
			al.remove(toberemoved);
		} else {
			System.out.println("Element not exist");

		}
		System.out.println(al);
	}
}
