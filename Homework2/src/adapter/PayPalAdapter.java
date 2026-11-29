package adapter;

import strategy.PaymentStrategy;

public class PayPalAdapter implements PaymentStrategy {
    private final ExternalPayPalLib externalPayPalLib;
    private final String currency;

    public PayPalAdapter(ExternalPayPalLib externalPayPalLib, String currency) {
        this.externalPayPalLib = externalPayPalLib;
        this.currency = currency;
    }

    @Override
    public void pay(double amount) {
        externalPayPalLib.makeTransaction(amount, currency);
    }

    @Override
    public String getMethodName() {
        return "PayPal (" + currency + ")";
    }
}
