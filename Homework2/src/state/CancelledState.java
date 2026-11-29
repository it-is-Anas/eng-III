package state;

public class CancelledState implements OrderState {
    @Override
    public void pay(Order order) {
        System.out.println("Error: Cannot pay for order " + order.getOrderId() + " because it is Cancelled.");
    }

    @Override
    public void ship(Order order) {
        System.out.println("Error: Cannot ship order " + order.getOrderId() + " because it is Cancelled.");
    }

    @Override
    public void deliver(Order order) {
        System.out.println("Error: Cannot deliver order " + order.getOrderId() + " because it is Cancelled.");
    }

    @Override
    public void cancel(Order order) {
        System.out.println("Error: Order " + order.getOrderId() + " is already Cancelled.");
    }

    @Override
    public String getName() {
        return "Cancelled";
    }
}
