package ms_bff.model;

import ms_common.model.Order;
import ms_common.model.User;

public record Bff(User user, Order order) {}