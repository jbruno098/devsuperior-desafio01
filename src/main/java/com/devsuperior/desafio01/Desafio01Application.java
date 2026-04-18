package com.devsuperior.desafio01;

import com.devsuperior.desafio01.entities.Order;
import com.devsuperior.desafio01.services.OrderService;
import com.devsuperior.desafio01.services.ShippingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@SpringBootApplication
public class Desafio01Application implements CommandLineRunner {

	@Autowired
	OrderService service;

	public static void main(String[] args) {
		SpringApplication.run(Desafio01Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

		// Exemplo 1:
		Order order = new Order(1034, 150.00, 20.0);

		// Exemplo 2:
		Order order2 = new Order(2282, 800.00, 10.0);

		// Exemplo 3:
		Order order3 = new Order(1309, 95.90, 0.0);

		List<Order> orders = List.of(order, order2, order3);

		for (Order obj : orders) {
			double total = service.total(obj);
			System.out.println("Pedido código: " + obj.getCode());
			System.out.println("Valor total: R$" + String.format("%.2f", total));
			System.out.println();
		}
	}
}
