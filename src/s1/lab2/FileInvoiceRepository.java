package s1.lab2;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class FileInvoiceRepository implements InvoiceRepository {
    public static List<String> FILES = new ArrayList<>();

    @Override
    public void save(Invoice invoice, double total) {
        String record = String.format(Locale.US, "%s;%s;%.2f", invoice.getNumber(), invoice.getCustomerEmail(), total);
        FILES.add(record);
    }
}
