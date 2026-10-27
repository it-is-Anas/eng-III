package s1.lab2.invoice;

import s1.lab2.invoice.calculation.InvoiceCalculator;
import s1.lab2.invoice.formatting.InvoiceFormatter;
import s1.lab2.invoice.model.Invoice;
import s1.lab2.invoice.repository.InvoiceRepository;
import s1.lab2.notification.MessageSender;

public class InvoiceService {
    private InvoiceCalculator calculator;
    private InvoiceFormatter formatter;
    private InvoiceRepository repository;
    private MessageSender messageSender;

    public InvoiceService(InvoiceCalculator calculator,
                          InvoiceFormatter formatter,
                          InvoiceRepository repository,
                          MessageSender messageSender) {
        this.calculator = calculator;
        this.formatter = formatter;
        this.repository = repository;
        this.messageSender = messageSender;
    }

    public double calculateTotal(Invoice invoice) {
        return calculator.calculateTotal(invoice);
    }

    public String printInvoice(Invoice invoice) {
        String formatted = formatter.format(invoice);
        System.out.println(formatted);
        return formatted;
    }

    public void save(Invoice invoice) {
        double total = calculator.calculateTotal(invoice);
        repository.save(invoice, total);
    }

    public String send(Invoice invoice) {
        String invoiceContent = printInvoice(invoice);
        return messageSender.send(invoice, invoiceContent);
    }

    public void setRepository(InvoiceRepository repository) {
        this.repository = repository;
    }

    public void setMessageSender(MessageSender messageSender) {
        this.messageSender = messageSender;
    }
}
