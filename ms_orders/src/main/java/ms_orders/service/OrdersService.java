package ms_orders.service;

import ms_common.model.Order;
import ms_orders.repository.OrdersRepository;
import org.springframework.stereotype.Service;

@Service
public class OrdersService {
    private final OrdersRepository ordersRepository;

    public OrdersService(OrdersRepository ordersRepository) {
        this.ordersRepository = ordersRepository;
    }

    public Order getOrder(long userId) {
        return ordersRepository.getOrder(userId);
    }
}
