package s1.lab2.notification;

import s1.lab2.invoice.model.Invoice;

public interface MessageSender {
    String send(Invoice invoice, String invoiceContent);
}
