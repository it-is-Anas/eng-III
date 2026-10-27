package s1.lab1;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Invoice {
    private String number;
    private String customerEmail;
    private List<InvoiceItem> items;

    public static List<String> DATABASE = new ArrayList<>();
    public static List<String> FILES = new ArrayList<>();

    public Invoice(String number, String customerEmail) {
        this.number = number;
        this.customerEmail = customerEmail;
        this.items = new ArrayList<>();
    }

    public void addItem(String name, double price, int qty) {
        items.add(new InvoiceItem(name, price, qty));
    }

    public List<InvoiceItem> getItems() {
        return items;
    }

    public double calculateTotal() {
        double sum = 0.0;
        for (InvoiceItem item : items) {
            sum += item.getPrice() * item.getQty();
        }

        if (sum > 1000.0) {
            sum = sum * 0.95;
        }

        return sum * 1.15;
    }

    public String printInvoice() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format(Locale.US, "INVOICE %s%n", number));
        for (InvoiceItem item : items) {
            double itemTotal = item.getPrice() * item.getQty();
            sb.append(String.format(Locale.US, "%s x%d = %.2f%n", item.getName(), item.getQty(), itemTotal));
        }
        sb.append(String.format(Locale.US, "TOTAL: %.2f", calculateTotal()));

        String text = sb.toString();
        System.out.println(text);
        return text;
    }

    public void saveToDatabase(String type) {
        double total = calculateTotal();
        String record = String.format(Locale.US, "%s;%s;%.2f", number, customerEmail, total);
        if ("DATABASE".equals(type)) {
            DATABASE.add(record);
        } else {
            FILES.add(record);
        }
    }

    public String sendEmail() {
        String invoiceText = printInvoice();
        StringBuilder sb = new StringBuilder();
        sb.append(String.format(Locale.US, "To: %s%n", customerEmail));
        sb.append(String.format(Locale.US, "Subject: Invoice %s%n%n", number));
        sb.append(invoiceText);

        System.out.println("Sending email...");
        return sb.toString();
    }

    public String sendwhatsapp() {
        String invoiceText = printInvoice();
        StringBuilder sb = new StringBuilder();
        sb.append(String.format(Locale.US, "To: sendwhatsapp%n"));
        sb.append(String.format(Locale.US, "Subject: Invoice %s%n%n", number));
        sb.append(invoiceText);

        System.out.println("Sending sendwhatsapp...");
        return sb.toString();
    }
}
