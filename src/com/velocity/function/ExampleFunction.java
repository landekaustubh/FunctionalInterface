package com.velocity.function;

import java.util.function.Function;

public class ExampleFunction {

	public static void main(String[] args) {

		Function<Integer, String> f1 = (num) -> "Akash"; 
		
		System.out.println(f1.apply(10));
	}

}
