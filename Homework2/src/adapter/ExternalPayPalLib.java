package adapter;

/**
 * Simulated external PayPal library with an incompatible interface.
 * Must not be modified to fit the application's PaymentStrategy interface.
 */
public class ExternalPayPalLib {
    public void makeTransaction(double value, String currency) {
        System.out.printf("[ExternalPayPalLib] Processing transaction of %.2f %s via PayPal gateway.%n",
                value, currency);
    }
}
