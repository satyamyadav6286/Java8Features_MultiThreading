package functional;

import java.util.function.Predicate;

public class Demo1Predicate {
	public static void m1(Predicate<String> p1) {
		System.out.println(p1.test("hemanth"));
	}

	public static void main(String[] args) {
		Predicate<String> p1 = t -> t.length() > 5;
		System.out.println(p1.test("Hemanth"));

		// calling m1
		m1(t -> t.length() > 5);

		Predicate<Integer> p2 = t -> t % 2 == 0;

		int num = 12;
        //int num = 11;
		String str = p2.test(num) ? " Even" : " Odd";
		System.out.println(num + " is a" + str + " Number.");
	}
}