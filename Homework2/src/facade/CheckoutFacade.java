package facade;

import state.Order;

public class CheckoutFacade {
    private final InventoryService inventoryService;
    private final ShippingService shippingService;
    private final NotificationService notificationService;

    public CheckoutFacade() {
        this.inventoryService = new InventoryService();
        this.shippingService = new ShippingService();
        this.notificationService = new NotificationService();
    }

    public boolean placeOrder(Order order) {
        if (order == null) {
            System.out.println("Error: Cannot place a null order.");
            return false;
        }
        if (order.getPaymentStrategy() == null) {
            System.out.println("Error: Please select a payment method before checkout.");
            return false;
        }

        System.out.println("--- Starting Checkout for Order " + order.getOrderId() + " ---");
        if (!inventoryService.checkStock(order.getOrderId())) {
            System.out.println("Error: Order " + order.getOrderId() + " is out of stock.");
            return false;
        }

        order.pay();
        if (!"Paid".equals(order.getState().getName())) {
            System.out.println("Checkout aborted for order " + order.getOrderId() + ".");
            return false;
        }

        shippingService.arrangeShipping(order.getOrderId());
        order.ship();

        notificationService.sendOrderConfirmation(order.getOrderId(), order.getState().getName());
        System.out.println("--- Checkout Completed for Order " + order.getOrderId() + " ---");
        return true;
    }
}
