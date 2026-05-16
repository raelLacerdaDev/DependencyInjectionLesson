package com.raellacerda.dependencyinjection;

import org.jspecify.annotations.NonNull;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Locale;

@SpringBootApplication
public class DependencyInjectionApplication implements CommandLineRunner {
    private final OrderService orderService;

    public DependencyInjectionApplication(OrderService orderService) {
        this.orderService = orderService;
    }

    public static void main(String[] args) {
        SpringApplication.run(DependencyInjectionApplication.class, args);
    }

    @Override
    public void run(String @NonNull ... args) throws Exception {

        Locale.setDefault(Locale.US);

        System.out.println("\n--- RESULTADO DOS EXEMPLOS ---");

        // Exemplo 1
        Order order1 = new Order(1034, 150.00, 20.0);
        printOrderResult(order1);

        // Exemplo 2
        Order order2 = new Order(2282, 800.00, 10.0);
        printOrderResult(order2);

        // Exemplo 3
        Order order3 = new Order(1309, 95.90, 0.0);
        printOrderResult(order3);

        System.out.println("------------------------------\n");
    }

    private void printOrderResult(Order order) {
        double total = orderService.total(order);
        System.out.printf("Pedido código %d%n", order.getCode());
        System.out.printf("Valor total: R$ %.2f%n%n", total);
    }


}
