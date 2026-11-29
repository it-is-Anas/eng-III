package state;

public class DeliveredState implements OrderState {
    @Override
    public void pay(Order order) {
        System.out.println("Error: Order " + order.getOrderId() + " is already Delivered.");
    }

    @Override
    public void ship(Order order) {
        System.out.println("Error: Cannot ship order " + order.getOrderId() + " because it is already Delivered.");
    }

    @Override
    public void deliver(Order order) {
        System.out.println("Error: Order " + order.getOrderId() + " is already Delivered.");
    }

    @Override
    public void cancel(Order order) {
        System.out.println("Error: Cannot cancel order " + order.getOrderId() + " because it is already Delivered.");
    }

    @Override
    public String getName() {
        return "Delivered";
    }
}
