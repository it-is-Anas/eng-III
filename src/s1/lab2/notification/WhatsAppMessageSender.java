package s1.lab2.notification;

import java.util.Locale;
import s1.lab2.invoice.model.Invoice;

public class WhatsAppMessageSender implements MessageSender {
    @Override
    public String send(Invoice invoice, String invoiceContent) {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format(Locale.US, "To: sendwhatsapp%n"));
        sb.append(String.format(Locale.US, "Subject: Invoice %s%n%n", invoice.getNumber()));
        sb.append(invoiceContent);

        System.out.println("Sending sendwhatsapp...");
        return sb.toString();
    }
}
