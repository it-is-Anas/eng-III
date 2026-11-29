package state;

public class PendingState implements OrderState {
    @Override
    public void pay(Order order) {
        if (order.getPaymentStrategy() == null) {
            System.out.println("Error: No payment method selected for order " + order.getOrderId() + ". Please select a payment method first.");
            return;
        }
        order.executePayment();
        System.out.println("Order " + order.getOrderId() + " paid. Transitioning: Pending -> Paid.");
        order.setState(new PaidState());
    }

    @Override
    public void ship(Order order) {
        System.out.println("Error: Cannot ship order " + order.getOrderId() + " while it is Pending. Please pay first.");
    }

    @Override
    public void deliver(Order order) {
        System.out.println("Error: Cannot deliver order " + order.getOrderId() + " while it is Pending.");
    }

    @Override
    public void cancel(Order order) {
        System.out.println("Order " + order.getOrderId() + " cancelled. Transitioning: Pending -> Cancelled.");
        order.setState(new CancelledState());
    }

    @Override
    public String getName() {
        return "Pending";
    }
}
