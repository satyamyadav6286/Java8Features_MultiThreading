package com.multiThreading;

public class Demo3 {
	public static void main(String[] args) throws InterruptedException {
		System.out.println("Mains started");

		for (int i = 1; i <= 10; i++) {
			System.out.println("main thread");
			Thread.sleep(1000);
		}
		System.out.println("Main ended");
	}
}
