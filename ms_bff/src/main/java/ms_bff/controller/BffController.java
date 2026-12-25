package ms_bff.controller;

import ms_bff.dto.response.BffResponse;
import ms_bff.model.Bff;
import ms_common.model.Order;
import ms_common.model.User;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.client.RestClient;

@Controller
public class BffController {
    private final RestClient restClient = RestClient.create();

    @GetMapping("/api/site-bff/user/{userId}")
    public ResponseEntity<BffResponse> getBff(@PathVariable("userId") long userId) {
        User user = restClient.get()
                .uri("http://localhost:8081/api/users/{userId}", userId)
                .retrieve()
                .body(User.class);

        Order order = restClient.get()
                .uri("http://localhost:8082/api/orders/by-user/{userId}", userId)
                .retrieve()
                .body(Order.class);

        Bff bff = new Bff(user, order);

        if (bff == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(new BffResponse(
                bff.user().userId(),
                bff.user().fio(),
                bff.user().address(),
                bff.user().phone(),
                bff.user().email(),
                bff.order().orderId(),
                bff.order().sum(),
                bff.order().currency(),
                bff.order().positions()
        ));
    }
}
