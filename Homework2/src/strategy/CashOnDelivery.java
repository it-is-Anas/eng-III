package strategy;

public class CashOnDelivery implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.printf("Scheduled Cash on Delivery payment of $%.2f (to be collected upon delivery).%n", amount);
    }

    @Override
    public String getMethodName() {
        return "Cash on Delivery";
    }
}
