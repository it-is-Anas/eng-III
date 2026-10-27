package s1.lab2.invoice.repository;

import s1.lab2.invoice.model.Invoice;

public interface InvoiceRepository {
    void save(Invoice invoice, double total);
}
