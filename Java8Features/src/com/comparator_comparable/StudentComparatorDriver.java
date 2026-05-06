package com.comparator_comparable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class StudentComparatorDriver {
	public static void main(String[] args) {

		Comparator<StudentComparator> com = new Comparator<StudentComparator>() {
			public int compare(StudentComparator i, StudentComparator j) {
				if (i.age > j.age) {
					return 1;
				} else {
					return -1;
				}
			}
		};

//		Comparator<StudentComparator> com = (StudentComparator i, StudentComparator j) -> i.age > j.age ? 1 : -1;

		List<StudentComparator> li = new ArrayList<StudentComparator>();
		li.add(new StudentComparator(21, "Navin"));
		li.add(new StudentComparator(12, "John"));
		li.add(new StudentComparator(18, "Parul"));
		li.add(new StudentComparator(20, "Kiran"));

		Collections.sort(li, com);
		for (StudentComparator s : li) {
			System.out.println(s);
		}
	}
}
