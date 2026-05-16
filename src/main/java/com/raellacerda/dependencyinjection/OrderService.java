package com.raellacerda.dependencyinjection;

import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final ShippingService shippingService;

    public OrderService(ShippingService shippingService) {
        this.shippingService = shippingService;
    }

    public Double total(Order order) {
        double discountAmount = order.getBasic() * (order.getDiscount() / 100.0);
        double basicWithDiscount = order.getBasic() - discountAmount;
        double shipment = shippingService.shipment(order);
        return basicWithDiscount + shipment;
    }
}