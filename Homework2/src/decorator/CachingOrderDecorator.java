package decorator;

import state.Order;

import java.util.HashMap;
import java.util.Map;

public class CachingOrderDecorator extends OrderServiceDecorator {
    private final Map<String, String> statusCache = new HashMap<>();

    public CachingOrderDecorator(OrderService wrapped) {
        super(wrapped);
    }

    @Override
    public boolean placeOrder(Order order) {
        boolean result = super.placeOrder(order);
        if (order != null && result) {
            statusCache.put(order.getOrderId(), order.getState().getName());
            System.out.println("[CACHE] Updated cached status for order " + order.getOrderId()
                    + " -> " + order.getState().getName());
        }
        return result;
    }

    @Override
    public String getOrderStatus(Order order) {
        if (order == null) {
            return super.getOrderStatus(null);
        }
        String orderId = order.getOrderId();
        if (statusCache.containsKey(orderId)) {
            String cached = statusCache.get(orderId);
            System.out.println("[CACHE HIT] Returning cached status for order " + orderId + ": " + cached);
            return cached;
        }
        String status = super.getOrderStatus(order);
        statusCache.put(orderId, status);
        System.out.println("[CACHE MISS] Stored status for order " + orderId + ": " + status);
        return status;
    }

    public void invalidateCache(String orderId) {
        statusCache.remove(orderId);
        System.out.println("[CACHE] Invalidated cache for order " + orderId);
    }
}
