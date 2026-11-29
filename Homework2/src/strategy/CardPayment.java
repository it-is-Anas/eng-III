package strategy;

public class CardPayment implements PaymentStrategy {
    private final String cardNumber;

    public CardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public void pay(double amount) {
        String masked = cardNumber.length() >= 4
                ? "****" + cardNumber.substring(cardNumber.length() - 4)
                : cardNumber;
        System.out.printf("Paid $%.2f using Credit/Debit Card (%s).%n", amount, masked);
    }

    @Override
    public String getMethodName() {
        return "Card Payment";
    }
}
