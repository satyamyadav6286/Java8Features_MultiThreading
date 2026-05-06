package com.multiThreading;

public class Demo {

	public static void m1() {
		for (int i = 1; i <= 10; i++) {
			System.out.println(i);
		}
	}

	public static void main(String[] args) {
		System.out.println("Main started");

		Thread t = Thread.currentThread();
		System.out.println(t.getId());
		System.out.println(t.getName());
		System.out.println(t.getPriority());

		m1();

		for (int i = 1; i <= 10; i++) {
			System.out.println("main thread");
		}
		System.out.println("Main Ended");
	}
}