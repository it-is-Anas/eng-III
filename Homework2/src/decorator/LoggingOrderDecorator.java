package decorator;

import state.Order;

public class LoggingOrderDecorator extends OrderServiceDecorator {
    public LoggingOrderDecorator(OrderService wrapped) {
        super(wrapped);
    }

    @Override
    public boolean placeOrder(Order order) {
        String orderId = (order != null) ? order.getOrderId() : "null";
        System.out.println("[LOG] Attempting placeOrder for order " + orderId + "...");
        boolean result = super.placeOrder(order);
        String state = (order != null) ? order.getState().getName() : "null";
        System.out.println("[LOG] placeOrder finished for order " + orderId
                + " | success=" + result + " | state=" + state);
        return result;
    }

    @Override
    public String getOrderStatus(Order order) {
        String orderId = (order != null) ? order.getOrderId() : "null";
        System.out.println("[LOG] Fetching status for order " + orderId + "...");
        String status = super.getOrderStatus(order);
        System.out.println("[LOG] Status for order " + orderId + " is " + status);
        return status;
    }
}
