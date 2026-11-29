import adapter.ExternalPayPalLib;
import adapter.PayPalAdapter;
import decorator.BasicOrderService;
import decorator.CachingOrderDecorator;
import decorator.LoggingOrderDecorator;
import decorator.OrderService;
import facade.CheckoutFacade;
import state.Order;
import strategy.CardPayment;
import strategy.CashOnDelivery;
import strategy.PaymentStrategy;

import java.util.Scanner;

public class Main {
    private static Order currentOrder;
    private static int orderCounter = 1;

    private static final CheckoutFacade checkoutFacade = new CheckoutFacade();
    private static final CachingOrderDecorator cachingDecorator =
            new CachingOrderDecorator(new BasicOrderService(checkoutFacade));
    private static final OrderService orderService =
            new LoggingOrderDecorator(cachingDecorator);

    public static void main(String[] args) {
        if (args.length > 0 && "--demo".equalsIgnoreCase(args[0])) {
            runDemoScenarios();
            return;
        }

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    createOrder(scanner);
                    break;
                case "2":
                    choosePaymentMethod(scanner);
                    break;
                case "3":
                    if (ensureOrderExists()) {
                        currentOrder.pay();
                        cachingDecorator.invalidateCache(currentOrder.getOrderId());
                    }
                    break;
                case "4":
                    if (ensureOrderExists()) {
                        currentOrder.ship();
                        cachingDecorator.invalidateCache(currentOrder.getOrderId());
                    }
                    break;
                case "5":
                    if (ensureOrderExists()) {
                        currentOrder.deliver();
                        cachingDecorator.invalidateCache(currentOrder.getOrderId());
                    }
                    break;
                case "6":
                    if (ensureOrderExists()) {
                        currentOrder.cancel();
                        cachingDecorator.invalidateCache(currentOrder.getOrderId());
                    }
                    break;
                case "7":
                    if (ensureOrderExists()) {
                        System.out.println("Order " + currentOrder.getOrderId()
                                + " | Amount: $" + String.format("%.2f", currentOrder.getAmount())
                                + " | State: " + orderService.getOrderStatus(currentOrder));
                    }
                    break;
                case "8":
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                case "9":
                    if (ensureOrderExists()) {
                        orderService.placeOrder(currentOrder);
                    }
                    break;
                case "0":
                    runDemoScenarios();
                    break;
                default:
                    System.out.println("Invalid option. Please choose 0-9.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n=== Order Management System ===");
        System.out.println("1) Create order");
        System.out.println("2) Choose payment method");
        System.out.println("3) Pay");
        System.out.println("4) Ship");
        System.out.println("5) Deliver");
        System.out.println("6) Cancel");
        System.out.println("7) Show state");
        System.out.println("8) Exit");
        System.out.println("9) Checkout (Facade + Decorators)");
        System.out.println("0) Run full demo scenarios");
        System.out.print("Select an option: ");
    }

    private static void createOrder(Scanner scanner) {
        System.out.print("Enter order amount (e.g., 150.00): ");
        double amount;
        try {
            amount = Double.parseDouble(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount. Defaulting to $100.00.");
            amount = 100.00;
        }
        String orderId = "ORD-" + (orderCounter++);
        currentOrder = new Order(orderId, amount);
        System.out.println("Created order " + orderId + " ($" + String.format("%.2f", amount)
                + ") in state: " + currentOrder.getState().getName());
    }

    private static void choosePaymentMethod(Scanner scanner) {
        if (!ensureOrderExists()) {
            return;
        }
        System.out.println("Choose payment method:");
        System.out.println("1) Card Payment");
        System.out.println("2) Cash on Delivery");
        System.out.println("3) PayPal (via Adapter)");
        System.out.print("Select method: ");
        String method = scanner.nextLine().trim();

        PaymentStrategy strategy;
        if ("1".equals(method)) {
            System.out.print("Enter card number: ");
            String card = scanner.nextLine().trim();
            strategy = new CardPayment(card.isEmpty() ? "4111222233334444" : card);
        } else if ("2".equals(method)) {
            strategy = new CashOnDelivery();
        } else if ("3".equals(method)) {
            strategy = new PayPalAdapter(new ExternalPayPalLib(), "USD");
        } else {
            System.out.println("Invalid payment method selection.");
            return;
        }
        currentOrder.setPaymentStrategy(strategy);
        System.out.println("Payment method set to: " + strategy.getMethodName());
    }

    private static boolean ensureOrderExists() {
        if (currentOrder == null) {
            System.out.println("Error: No active order. Please create an order first (option 1).");
            return false;
        }
        return true;
    }

    public static void runDemoScenarios() {
        System.out.println("====================================================");
        System.out.println("1. STRATEGY SWITCHING ON SAME ORDER");
        System.out.println("====================================================");
        Order switchOrder = new Order("ORD-100", 75.50);
        switchOrder.setPaymentStrategy(new CardPayment("4111222233339876"));
        System.out.println("Selected: " + switchOrder.getPaymentStrategy().getMethodName());
        switchOrder.executePayment();

        switchOrder.setPaymentStrategy(new CashOnDelivery());
        System.out.println("Switched to: " + switchOrder.getPaymentStrategy().getMethodName());
        switchOrder.executePayment();

        switchOrder.setPaymentStrategy(new PayPalAdapter(new ExternalPayPalLib(), "USD"));
        System.out.println("Switched to: " + switchOrder.getPaymentStrategy().getMethodName());
        switchOrder.executePayment();

        System.out.println("\n====================================================");
        System.out.println("2. FULL VALID LIFECYCLE - CARD PAYMENT");
        System.out.println("====================================================");
        Order cardOrder = new Order("ORD-101", 120.00);
        cardOrder.setPaymentStrategy(new CardPayment("5500111122223333"));
        cardOrder.pay();
        cardOrder.ship();
        cardOrder.deliver();

        System.out.println("\n====================================================");
        System.out.println("3. FULL VALID LIFECYCLE - CASH ON DELIVERY");
        System.out.println("====================================================");
        Order codOrder = new Order("ORD-102", 45.00);
        codOrder.setPaymentStrategy(new CashOnDelivery());
        codOrder.pay();
        codOrder.ship();
        codOrder.deliver();

        System.out.println("\n====================================================");
        System.out.println("4. FULL VALID LIFECYCLE - PAYPAL (ADAPTER + FACADE + DECORATOR)");
        System.out.println("====================================================");
        Order paypalOrder = new Order("ORD-103", 250.00);
        paypalOrder.setPaymentStrategy(new PayPalAdapter(new ExternalPayPalLib(), "USD"));
        orderService.placeOrder(paypalOrder);
        // Demonstrate cache miss then cache hit
        orderService.getOrderStatus(paypalOrder);
        paypalOrder.deliver();
        cachingDecorator.invalidateCache(paypalOrder.getOrderId());
        orderService.getOrderStatus(paypalOrder);
        orderService.getOrderStatus(paypalOrder);

        System.out.println("\n====================================================");
        System.out.println("5. INVALID STATE TRANSITIONS");
        System.out.println("====================================================");
        Order invalidOrder = new Order("ORD-104", 60.00);
        invalidOrder.ship();     // Pending -> Ship (disallowed)
        invalidOrder.deliver();  // Pending -> Deliver (disallowed)
        paypalOrder.ship();      // Delivered -> Ship (disallowed)
        paypalOrder.cancel();    // Delivered -> Cancel (disallowed)
        invalidOrder.cancel();   // Pending -> Cancelled (allowed)
        invalidOrder.pay();      // Cancelled -> Pay (disallowed)
    }
}
