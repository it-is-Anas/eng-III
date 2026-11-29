package state;

import strategy.PaymentContext;
import strategy.PaymentStrategy;

public class Order {
    private final String orderId;
    private final double amount;
    private OrderState state;
    private final PaymentContext paymentContext;

    public Order(String orderId, double amount) {
        this.orderId = orderId;
        this.amount = amount;
        this.state = new PendingState();
        this.paymentContext = new PaymentContext();
    }

    public String getOrderId() {
        return orderId;
    }

    public double getAmount() {
        return amount;
    }

    public OrderState getState() {
        return state;
    }

    public void setState(OrderState state) {
        this.state = state;
    }

    public void setPaymentStrategy(PaymentStrategy strategy) {
        paymentContext.setPaymentStrategy(strategy);
    }

    public PaymentStrategy getPaymentStrategy() {
        return paymentContext.getPaymentStrategy();
    }

    public void executePayment() {
        paymentContext.executePayment(amount);
    }

    public void pay() {
        state.pay(this);
    }

    public void ship() {
        state.ship(this);
    }

    public void deliver() {
        state.deliver(this);
    }

    public void cancel() {
        state.cancel(this);
    }
}
