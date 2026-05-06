package com.comparator_comparable;

public class StudentComparable implements Comparable<StudentComparable> {
	int age;
	String name;

	public StudentComparable(int age, String name) {
		super();
		this.age = age;
		this.name = name;
	}

	@Override
	public String toString() {
		return "Student [age=" + age + ", name=" + name + "]";
	}

	@Override
	public int compareTo(StudentComparable that) {
		if(this.age > that.age) {
			return 1;
		}else {
			return -1;
		}
	}
}
