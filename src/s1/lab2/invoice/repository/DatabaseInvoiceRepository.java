package s1.lab2.invoice.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import s1.lab2.invoice.model.Invoice;

public class DatabaseInvoiceRepository implements InvoiceRepository {
    public static List<String> DATABASE = new ArrayList<>();

    @Override
    public void save(Invoice invoice, double total) {
        String record = String.format(Locale.US, "%s;%s;%.2f", invoice.getNumber(), invoice.getCustomerEmail(), total);
        DATABASE.add(record);
    }
}
