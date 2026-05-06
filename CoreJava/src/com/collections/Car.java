package com.collections;

public class Car implements Comparable<Car> {
	String brand;
	double price;
	int mfg_year;

	public Car(String brand, double price, int mfg_year) {
		super();
		this.brand = brand;
		this.price = price;
		this.mfg_year = mfg_year;
	}

	@Override
	public String toString() {
		return "Car [brand=" + brand + ", price=" + price + ", mfg_year=" + mfg_year + "]";
	}

	public int compareTo(Car c) {
		return this.mfg_year - c.mfg_year;
	}
}