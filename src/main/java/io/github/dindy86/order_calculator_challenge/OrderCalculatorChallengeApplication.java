package io.github.dindy86.order_calculator_challenge;

import io.github.dindy86.order_calculator_challenge.entities.Order;
import io.github.dindy86.order_calculator_challenge.services.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan({"io.github.dindy86"})
public class OrderCalculatorChallengeApplication implements CommandLineRunner {
    @Autowired
    OrderService orderService;

    public static void main(String[] args) {
        SpringApplication.run(OrderCalculatorChallengeApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        Order order1 = new Order(1034, 150.00, 20.0);
        Double shippingCost1 = orderService.getTotal(order1);
        System.out.println("Order cod: " + order1.getCode() + "\n" + "Total: R$ " + String.format("%.2f", shippingCost1));

        Order order2 = new Order(2282, 800.00, 10.0);
        Double shippingCost2 = orderService.getTotal(order2);
        System.out.println("Order cod: " + order2.getCode() + "\n"
                + "Total: R$ " + String.format("%.2f", shippingCost2));

        Order order3 = new Order(1309, 95.90, 0.0);
        Double shippingCost3 = orderService.getTotal(order3);
        System.out.println("Order cod: " + order3.getCode() + "\n"
                + "Total: R$ " + String.format("%.2f", shippingCost3));
    }
}
