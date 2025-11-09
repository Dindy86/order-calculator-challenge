package io.github.dindy86.order_calculator_challenge.services;

import io.github.dindy86.order_calculator_challenge.entities.Order;
import org.springframework.stereotype.Service;

@Service
public class ShippingService {
    public Double getShippingFee(Order order) {
        if (order.getBasic() < 100.0) {
            return 20.0;
        } else if (order.getBasic() >= 100.0 && order.getBasic() < 200.0) {
            return 12.0;
        }
        return 0.0;
    }
}
