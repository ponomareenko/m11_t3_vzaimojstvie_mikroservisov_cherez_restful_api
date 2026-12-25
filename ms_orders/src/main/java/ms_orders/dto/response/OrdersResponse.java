package ms_orders.dto.response;

import java.util.List;

public record OrdersResponse(
        long orderId,
        long userId,
        int sum,
        String currency,
        List<String> positions
) {
}