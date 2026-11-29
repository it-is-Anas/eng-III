package state;

public class PaidState implements OrderState {
    @Override
    public void pay(Order order) {
        System.out.println("Error: Order " + order.getOrderId() + " is already Paid.");
    }

    @Override
    public void ship(Order order) {
        System.out.println("Order " + order.getOrderId() + " shipped. Transitioning: Paid -> Shipped.");
        order.setState(new ShippedState());
    }

    @Override
    public void deliver(Order order) {
        System.out.println("Error: Cannot deliver order " + order.getOrderId() + " before it is Shipped.");
    }

    @Override
    public void cancel(Order order) {
        System.out.println("Order " + order.getOrderId() + " cancelled (refund initiated). Transitioning: Paid -> Cancelled.");
        order.setState(new CancelledState());
    }

    @Override
    public String getName() {
        return "Paid";
    }
}
