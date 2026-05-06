package functional;

import java.util.function.Function;

public class Demo2Function {
	public static void m1(Function<String, Integer> f1) {
		System.out.println(f1.apply("java8"));
	}

	public static void main(String[] args) {
		Function<String, Integer> f1 = t -> t.length();

		System.out.println(f1.apply("java8"));

		// calling m1
		m1(t -> t.length());

		// Print square
		Function<Integer, Integer> f2 = t -> t * t;
		System.out.println(f2.apply(10));
	}
}
