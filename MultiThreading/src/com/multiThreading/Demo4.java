package com.multiThreading;

public class Demo4 {
	public static void main(String[] args) {
		Thread t = Thread.currentThread();
		t.setPriority(10);
		System.out.println(t.getPriority());

		System.out.println(t.getId());

		t.setName("newName");
		System.out.println(t.getName());
	}
}
