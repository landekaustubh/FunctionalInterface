package com.velocity.bifunction;

import java.util.function.BiFunction;

public class ExampleBiFunction {

	public static void main(String[] args) {

		BiFunction<Integer, Integer, Integer> bf = (a,b) -> a * b;
		
		System.out.println(bf.apply(10, 5));
	}

}
