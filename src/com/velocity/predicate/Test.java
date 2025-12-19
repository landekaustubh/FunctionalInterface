package com.velocity.predicate;

import java.util.function.Predicate;

public class Test {

	public static void main(String[] args) {

		Predicate<Integer> p1 = (num) -> num > 2;

		System.out.println(p1.test(10));
	}

}
