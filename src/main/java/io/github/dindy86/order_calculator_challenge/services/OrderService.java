package io.github.dindy86.order_calculator_challenge.services;

import io.github.dindy86.order_calculator_challenge.entities.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    @Autowired
    ShippingService shippingService;

    public Double getTotal(Order order) {
        Double discount = (order.getDiscount() > 0) ? order.getBasic() * order.getDiscount() / 100 : 0.0;
        return order.getBasic() - discount + shippingService.getShippingFee(order);
    }
}
