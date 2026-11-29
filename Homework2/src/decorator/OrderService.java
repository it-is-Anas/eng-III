package decorator;

import state.Order;

public interface OrderService {
    boolean placeOrder(Order order);
    String getOrderStatus(Order order);
}
