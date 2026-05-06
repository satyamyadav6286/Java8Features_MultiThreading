package com.multiThreading;

public class Demo2 {

	public static void main(String[] args) throws InterruptedException {
		System.out.println("Main started");

		MyThread t = new MyThread();
		t.start();
		t.join();

		for (int i = 1; i <= 50; i++) {
			System.out.println("main thread");
		}
		System.out.println("Main ended");
	}
}

class MyThread3 extends Thread {
	@Override
	public void run() {
		for (int i = 1; i <= 50; i++) {
			System.out.println("my thread");
		}
	}
}