package s1.lab2.invoice.calculation;

import s1.lab2.invoice.model.Invoice;
import s1.lab2.invoice.model.InvoiceItem;

public class InvoiceCalculator {
    public double calculateTotal(Invoice invoice) {
        double sum = 0.0;
        for (InvoiceItem item : invoice.getItems()) {
            sum += item.getPrice() * item.getQty();
        }

        if (sum > 1000.0) {
            sum = sum * 0.95;
        }

        return sum * 1.15;
    }
}
