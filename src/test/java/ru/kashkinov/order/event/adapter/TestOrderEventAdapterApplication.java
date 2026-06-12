package ru.kashkinov.order.event.adapter;

import org.springframework.boot.SpringApplication;

public class TestOrderEventAdapterApplication {

	public static void main(String[] args) {
		SpringApplication.from(OrderEventAdapterApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
