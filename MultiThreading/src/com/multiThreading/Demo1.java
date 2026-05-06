package com.multiThreading;

public class Demo1 {
	public static void main(String[] args) {
		System.out.println("Main started");

		MyThread t = new MyThread();
		MyThread t2 = new MyThread();
		t.start();

		// t.start(); -> IllegalThreadStateException if executed again
		// Note: we cannot execute same thread object again, it becomes dead state

		t2.start();
		for (int i = 1; i <= 50; i++) {
			System.out.println("main thread");
		}
		System.out.println("Main ended");
	}
}

class MyThread extends Thread {
	@Override
	public void run() {
		for (int i = 1; i <= 50; i++) {
			System.out.println("my thread");
		}
	}
}
