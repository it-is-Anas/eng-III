package facade;

public class InventoryService {
    public boolean checkStock(String orderId) {
        System.out.println("[InventoryService] Checking stock availability for order " + orderId + "... In stock.");
        return true;
    }
}
