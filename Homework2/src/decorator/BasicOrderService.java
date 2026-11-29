package decorator;

import facade.CheckoutFacade;
import state.Order;

public class BasicOrderService implements OrderService {
    private final CheckoutFacade checkoutFacade;

    public BasicOrderService(CheckoutFacade checkoutFacade) {
        this.checkoutFacade = checkoutFacade;
    }

    @Override
    public boolean placeOrder(Order order) {
        return checkoutFacade.placeOrder(order);
    }

    @Override
    public String getOrderStatus(Order order) {
        if (order == null) {
            return "Unknown";
        }
        return order.getState().getName();
    }
}
