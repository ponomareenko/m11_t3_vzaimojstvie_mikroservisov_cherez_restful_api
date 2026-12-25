package ms_orders.controller;

import ms_orders.dto.response.OrdersResponse;
import ms_common.model.Order;
import ms_orders.service.OrdersService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class OrdersController {
    private final OrdersService ordersService;

    public OrdersController(OrdersService ordersService) {
        this.ordersService = ordersService;
    }

    @GetMapping("/api/orders/by-user/{userId}")
    public ResponseEntity<OrdersResponse> getOrders(@PathVariable("userId") long userId) {
        Order order = ordersService.getOrder(userId);

        if (order == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(new OrdersResponse(
                order.orderId(),
                order.userId(),
                order.sum(),
                order.currency(),
                order.positions()
        ));
    }
}
