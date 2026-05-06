package com.CollectionsRevision;

import java.util.Objects;

public class Student {
	int id;
	String name;
	float cgpa;
	int age;
	String branch;

	public Student(int id, String name, float cgpa, int age, String branch) {
		super();
		this.id = id;
		this.name = name;
		this.cgpa = cgpa;
		this.age = age;
		this.branch = branch;
	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", cgpa=" + cgpa + ", age=" + age + ", branch=" + branch + "]";
	}

	@Override
	public int hashCode() {
		// Objects.hash() generates unique integer based on data
		// but Object.hashCode() generates unique integer based on original addresses.
		return Objects.hash(id, name, cgpa, age, branch);
	}

	@Override
	public boolean equals(Object obj) {
		return this.hashCode() == obj.hashCode();
	}

}
