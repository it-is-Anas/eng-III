package facade;

public class NotificationService {
    public void sendOrderConfirmation(String orderId, String currentState) {
        System.out.println("[NotificationService] Notification sent to customer: Order " + orderId + " is now " + currentState + ".");
    }
}
