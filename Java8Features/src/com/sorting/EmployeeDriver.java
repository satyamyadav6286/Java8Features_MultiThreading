package com.sorting;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class EmployeeDriver {
	public static void main(String[] args) {
		Employee e1 = new Employee(1, "Sachit", 25);
		Employee e2 = new Employee(3, "Kunal", 21);
		Employee e3 = new Employee(4, "Sumit", 28);
		Employee e4 = new Employee(2, "Pushpa", 31);
		Employee e5 = new Employee(5, "Manas", 18);

		System.out.println(e2.compareTo(e1));
		System.out.println(e2.compareTo(e3));

		List<Employee> li = new ArrayList<>();
		li.add(e1);
		li.add(e2);
		li.add(e3);
		li.add(e4);
		li.add(e5);

		Collections.sort(li);
		print(li);

		// Using comparator (Ascending)
		Collections.sort(li, (a, b) -> {
			if (a.getAge() == b.getAge()) {
				return 0;
			} else if (a.getAge() > b.getAge()) {
				return 1;
			} else {
				return -1;
			}
		});

		print(li);

		// Using comparator (Descending)
		Collections.sort(li, (a, b) -> {
			if (a.getAge() == b.getAge()) {
				return 0;
			} else if (a.getAge() > b.getAge()) {
				return -1;
			} else {
				return 1;
			}
		});

		print(li);

		/*
		 * Note: Whenever we are using comparator and comparable together, then more
		 * priority is given to the comparator interface.
		 */
	}

	public static void print(List<Employee> li) {
		for (Employee e : li) {
			System.out.println("Id: " + e.getId() + " Name: " + e.getName() + " Age: " + e.getAge());
		}
		System.out.println("=============================");
	}
}
