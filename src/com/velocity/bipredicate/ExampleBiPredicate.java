package com.velocity.bipredicate;

import java.util.function.BiPredicate;

public class ExampleBiPredicate {

	public static void main(String[] args) {

		BiPredicate<Integer, Integer> bp = (a,b) -> a > b;
		
		System.out.println(bp.test(20, 10));
	}

}
