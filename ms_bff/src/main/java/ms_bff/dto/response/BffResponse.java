package ms_bff.dto.response;

import java.util.List;

public record BffResponse(
        long userId,
        String fio,
        String address,
        String phone,
        String email,
        long orderId,
//        long userId,
        int sum,
        String currency,
        List<String> positions
) {
}
