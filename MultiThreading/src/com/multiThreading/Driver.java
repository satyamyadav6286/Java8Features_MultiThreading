package com.multiThreading;

public class Driver {
	public static void main(String[] args) {
		Thread t = Thread.currentThread();
		System.out.println("Thread Id: " + t.getId());
		System.out.println("Thread Name: " + t.getName());
		System.out.println("Thread priority: " + t.getPriority());
		System.out.println("======================");

		MyThread2 m1 = new MyThread2();
		System.out.println("Thread Id: " + m1.getId());
		System.out.println("Thread Name: " + m1.getName());
		System.out.println("Thread priority: " + m1.getPriority());
		System.out.println("======================");

		MyThread2 m2 = new MyThread2();
		System.out.println("Thread Id: " + m2.getId());
		System.out.println("Thread Name: " + m2.getName());
		System.out.println("Thread priority: " + m2.getPriority());
		System.out.println("======================");
	}
}

class MyThread2 extends Thread {
	@Override
	public void run() {
		for (int i = 1; i <= 50; i++) {
			System.out.println("my thread");
		}
	}
}
