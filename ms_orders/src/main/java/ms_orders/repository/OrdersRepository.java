package ms_orders.repository;

import ms_orders.model.Order;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class OrdersRepository {
    private final List<Order> orders = new ArrayList<>(List.of(
            new Order(1, 3, 200, "$", new ArrayList<>(List.of("Туалетная бумага", "Молоко", "Хлопья"))),
            new Order(2, 2, 350, "$", new ArrayList<>(List.of("Хлеб", "Сыр", "Яйца"))),
            new Order(3, 1, 150, "$", new ArrayList<>(List.of("Кофе", "Сахар", "Печенье")))
    ));

    public Order getOrder(long userId) {
        for (Order order : orders) {
            if (userId == order.userId()) {
                return order;
            }
        }
        return null;
    }
}
