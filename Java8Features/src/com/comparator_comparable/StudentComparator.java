package com.comparator_comparable;

public class StudentComparator {
	int age;
	String name;
	
	public StudentComparator(int age, String name) {
		super();
		this.age = age;
		this.name = name;
	}

	@Override
	public String toString() {
		return "Student [age=" + age + ", name=" + name + "]";
	}
}
