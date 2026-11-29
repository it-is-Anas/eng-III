package decorator;

import state.Order;

public abstract class OrderServiceDecorator implements OrderService {
    protected final OrderService wrapped;

    protected OrderServiceDecorator(OrderService wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public boolean placeOrder(Order order) {
        return wrapped.placeOrder(order);
    }

    @Override
    public String getOrderStatus(Order order) {
        return wrapped.getOrderStatus(order);
    }
}
