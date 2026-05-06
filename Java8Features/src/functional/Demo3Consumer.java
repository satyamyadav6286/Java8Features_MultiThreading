package functional;

import java.util.function.Consumer;

public class Demo3Consumer {
	public static void m1(Consumer<String> c1) {
		c1.accept("java 8 is important");
	}

	public static void main(String[] args) {
		Consumer<String> c1 = t -> System.out.println(t);

		c1.accept("java 8 is important");

		// calling m1
		m1(t -> System.out.println(t));

		Consumer<String> c2 = System.out::println;

		c2.accept("java 8 is important but already java 25 came");
	}
}
