package com.collections;

import java.util.Comparator;

class PriceAsc implements Comparator<Car> {
	// Sort the price in ascending
	@Override
	public int compare(Car c1, Car c2) {
		return (int) (c1.price - c2.price);
	}
}

class PriceDesc implements Comparator<Car> {
	// Sort the price in descending
	@Override
	public int compare(Car c1, Car c2) {
		return (int) (c2.price - c1.price);
	}
}

class BrandAsc implements Comparator<Car> {
	// Sort the Brand in ascending
	@Override
	public int compare(Car c1, Car c2) {
		return c1.brand.compareTo(c2.brand);
	}
}

class BrandDesc implements Comparator<Car> {
	// Sort the Brand in descending
	@Override
	public int compare(Car c1, Car c2) {
		return c2.brand.compareTo(c1.brand);
	}
}

class Mfg_YearAsc implements Comparator<Car> {
	// Sort the price in ascending
	@Override
	public int compare(Car c1, Car c2) {
		return c1.mfg_year - c2.mfg_year;
	}
}

class Mfg_YearDesc implements Comparator<Car> {
	// Sort the price in descending
	@Override
	public int compare(Car c1, Car c2) {
		return c2.mfg_year - c1.mfg_year;
	}
}
