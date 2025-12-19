package com.velocity.supplier;

import java.util.function.Supplier;

public class ExampleSupplier {

	public static void main(String[] args) {

		Supplier<Integer> s1 = () -> 1;

		System.out.println(s1.get());

		Supplier<String> s2 = () -> "A";

		System.out.println(s2.get());
	}

}
