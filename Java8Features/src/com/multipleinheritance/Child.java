package com.multipleinheritance;

class Parent1 {
	public void m1() {
		System.out.println("Parent 1 M1");
	}
}

interface Parent2 {
	default void m1() {
		System.out.println("Parent 2 M2");
	}
}

//Priority given to method of class
public class Child extends Parent1 implements Parent2 {
	public static void main(String[] args) {
		Child c = new Child();
		c.m1();
	}
}
