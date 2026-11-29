package facade;

public class ShippingService {
    public void arrangeShipping(String orderId) {
        System.out.println("[ShippingService] Shipping label generated and courier scheduled for order " + orderId + ".");
    }
}
