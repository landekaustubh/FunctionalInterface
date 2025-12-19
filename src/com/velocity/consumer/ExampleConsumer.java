package com.velocity.consumer;

import java.util.function.Consumer;

public class ExampleConsumer {

	public static void main(String[] args) {

		Consumer<Integer> c1 = (num) -> System.out.println("Hello");

		c1.accept(10);

		Consumer<String> c2 = (num) -> System.out.println(20);

		c2.accept("World");
	}

}
