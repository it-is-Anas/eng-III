package s1.lab2;

import java.util.Locale;

public class InvoiceFormatter {
    private InvoiceCalculator calculator;

    public InvoiceFormatter(InvoiceCalculator calculator) {
        this.calculator = calculator;
    }

    public String format(Invoice invoice) {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format(Locale.US, "INVOICE %s%n", invoice.getNumber()));
        for (InvoiceItem item : invoice.getItems()) {
            double itemTotal = item.getPrice() * item.getQty();
            sb.append(String.format(Locale.US, "%s x%d = %.2f%n", item.getName(), item.getQty(), itemTotal));
        }
        sb.append(String.format(Locale.US, "TOTAL: %.2f", calculator.calculateTotal(invoice)));
        return sb.toString();
    }
}
