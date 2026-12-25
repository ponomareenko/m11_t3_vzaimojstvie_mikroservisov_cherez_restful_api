package ms_bff.model;

import ms_common.model.Order;
import ms_common.model.User;


//public class Bff {
//    private final Map<User, List<Order>> userAndOrders = new HashMap<>();
//}

//public class Bff {
//    private final User user;
//    private final List<Order> order;
//
//    public Bff(User user, List<Order> order) {
//        this.user = user;
//        this.order = order;
//    }
//}

public record Bff(User user, Order order) {}