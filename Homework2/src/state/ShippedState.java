package state;

public class ShippedState implements OrderState {
    @Override
    public void pay(Order order) {
        System.out.println("Error: Order " + order.getOrderId() + " is already Paid and Shipped.");
    }

    @Override
    public void ship(Order order) {
        System.out.println("Error: Order " + order.getOrderId() + " is already Shipped.");
    }

    @Override
    public void deliver(Order order) {
        System.out.println("Order " + order.getOrderId() + " delivered. Transitioning: Shipped -> Delivered.");
        order.setState(new DeliveredState());
    }

    @Override
    public void cancel(Order order) {
        System.out.println("Error: Cannot cancel order " + order.getOrderId() + " because it has already been Shipped.");
    }

    @Override
    public String getName() {
        return "Shipped";
    }
}
