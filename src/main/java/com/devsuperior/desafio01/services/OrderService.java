package com.devsuperior.desafio01.services;

import com.devsuperior.desafio01.entities.Order;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    public Double total(Order order) {
        ShippingService service = new ShippingService();
        Double discount = order.getDiscount() / 100;
        return order.getBasic() - (order.getBasic() * discount)
                + service.shipment(order);
    }
}
