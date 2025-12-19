package com.velocity.biconsumer;

import java.util.function.BiConsumer;

public class ExampleBiConsumer {

	public static void main(String[] args) {
		
		BiConsumer<String, String> bc = (a,b) -> System.out.println(10);
		
		bc.accept("A","B");

	}

}
