package com.comparator_comparable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class StudentComparableDriver {
	public static void main(String[] args) {
		
		List<StudentComparable> li = new ArrayList<StudentComparable>();
		li.add(new StudentComparable(21, "Navin"));
		li.add(new StudentComparable(12, "John"));
		li.add(new StudentComparable(18, "Parul"));
		li.add(new StudentComparable(20, "Kiran"));

		Collections.sort(li);
		for (StudentComparable s : li) {
			System.out.println(s);
		}
	}
}
