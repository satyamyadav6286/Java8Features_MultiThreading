package functional;

import java.util.function.Supplier;

public class Demo4Supplier {
	public static void m1(Supplier<String> s1) {
		System.out.println(s1.get());
	}

	public static void main(String[] args) {
		Supplier<String> s1 = () -> "hello world";

		System.out.println(s1.get());

		// calling m1
		m1(() -> "hello world");
	}
}
