package ms_common.model;

import java.util.List;

public record Order(
        long orderId,
        long userId,
        int sum,
        String currency,
        List<String> positions
) {
}
