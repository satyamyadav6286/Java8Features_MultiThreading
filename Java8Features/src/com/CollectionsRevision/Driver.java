package com.CollectionsRevision;

import java.util.ArrayList;

public class Driver {
	public static void main(String[] args) {
		ArrayList<Student> al = new ArrayList<Student>();

		al.add(new Student(101, "motu", 8.9f, 40, "furfuri"));
		al.add(new Student(121, "patlu", 9.9f, 45, "furfuri"));
		al.add(new Student(111, "jatka", 9.9f, 60, "furfuri"));
		al.add(new Student(101, "chingam", 6.9f, 50, "furfuri"));
		al.add(new Student(131, "gasita", 5.9f, 44, "furfuri"));

		for (Student s : al) {
			System.out.println(s);
		}

		Student key = new Student(111, "jatka", 9.9f, 60, "furfuri");

		System.out.println(al.contains(key));
	}
}