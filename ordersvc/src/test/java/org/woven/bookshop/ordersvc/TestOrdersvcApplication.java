package org.woven.bookshop.ordersvc;

import org.springframework.boot.SpringApplication;

public class TestOrdersvcApplication {

	public static void main(String[] args) {
		SpringApplication.from(OrdersvcApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
