package com.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class CarDriver {
	public static void main(String[] args) {
		ArrayList<Car> al = new ArrayList<Car>();
		al.add(new Car("Tata Nexon", 700000, 2021));
		al.add(new Car("Baleno", 400000, 2022));
		al.add(new Car("Tata Punch", 600000, 2023));
		al.add(new Car("Duster", 400000, 2018));
		al.add(new Car("Kwid", 200000, 2020));
		al.add(new Car("Verna", 1000000, 2021));
		al.add(new Car("Hyrider", 900000, 2019));
		al.add(new Car("XUV 500", 650000, 2017));

//		Collections.sort(al);
//		System.out.println(al);

		Scanner sc = new Scanner(System.in);
		System.out.println("1 to sort price in ascending");
		System.out.println("2 to sort price in descending");
		System.out.println("3 to sort brand in ascending");
		System.out.println("4 to sort brand in descending");
		System.out.println("5 to sort mfg_year in ascending");
		System.out.println("6 to sort mfg_year in descending");
		System.out.println("Choose any of the following:");
		int ch = sc.nextInt();
		switch (ch) {
		case 1: {
			Collections.sort(al, new PriceAsc());

			break;
		}
		case 2: {
			Collections.sort(al, new PriceDesc());

			break;
		}
		case 3: {
			Collections.sort(al, new BrandAsc());

			break;
		}
		case 4: {
			Collections.sort(al, new BrandDesc());

			break;
		}
		case 5: {
			Collections.sort(al, new Mfg_YearAsc());

			break;
		}
		case 6: {
			Collections.sort(al, new Mfg_YearDesc());

			break;
		}
		default: {
			System.out.println("Choose from available options");
		}
		}
		for (Car c : al) {
			System.out.println(c);
		}
	}
}
