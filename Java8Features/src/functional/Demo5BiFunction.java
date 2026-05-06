package functional;

import java.util.function.BiFunction;

public class Demo5BiFunction {
	public static int m1(BiFunction<Integer, Integer, Integer> b1) {
		return b1.apply(12, 10);
	}

	public static void main(String[] args) {
		BiFunction<Integer, Integer, Integer> b1 = (x, y) -> x + y;

		System.out.println(b1.apply(12, 10));

		// calling m1
		System.out.println(m1((x, y) -> x + y));
	}
}
