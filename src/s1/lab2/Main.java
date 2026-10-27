package s1.lab2;

import java.util.Locale;
import s1.lab2.invoice.InvoiceService;
import s1.lab2.invoice.calculation.InvoiceCalculator;
import s1.lab2.invoice.formatting.InvoiceFormatter;
import s1.lab2.invoice.model.Invoice;
import s1.lab2.invoice.repository.DatabaseInvoiceRepository;
import s1.lab2.invoice.repository.FileInvoiceRepository;
import s1.lab2.notification.EmailMessageSender;
import s1.lab2.notification.WhatsAppMessageSender;

public class Main {
    public static void main(String[] args) {
        InvoiceCalculator calculator = new InvoiceCalculator();
        InvoiceFormatter formatter = new InvoiceFormatter(calculator);
        DatabaseInvoiceRepository dbRepo = new DatabaseInvoiceRepository();
        FileInvoiceRepository fileRepo = new FileInvoiceRepository();
        EmailMessageSender emailSender = new EmailMessageSender();
        WhatsAppMessageSender whatsappSender = new WhatsAppMessageSender();

        // Service instance initialized with Database repo and Email sender
        InvoiceService service = new InvoiceService(calculator, formatter, dbRepo, emailSender);

        // Invoice 1: INV-1
        Invoice inv1 = new Invoice("INV-1", "lina@uni.edu");
        inv1.addItem("Book", 100.0, 2);

        service.printInvoice(inv1);
        service.setRepository(dbRepo);
        service.save(inv1);
        System.out.println("DATABASE: " + DatabaseInvoiceRepository.DATABASE);
        System.out.println("FILES: " + FileInvoiceRepository.FILES);

        service.setMessageSender(emailSender);
        service.send(inv1);

        service.setMessageSender(whatsappSender);
        service.send(inv1);

        System.out.printf(Locale.US, "Calculated Total: %.2f%n%n", service.calculateTotal(inv1));

        // Invoice 2: INV-2
        Invoice inv2 = new Invoice("INV-2", "khalid@uni.edu");
        inv2.addItem("Laptop", 1200.0, 1);

        service.printInvoice(inv2);
        service.setRepository(fileRepo);
        service.save(inv2);
        System.out.println("DATABASE: " + DatabaseInvoiceRepository.DATABASE);
        System.out.println("FILES: " + FileInvoiceRepository.FILES);

        service.setMessageSender(emailSender);
        service.send(inv2);

        service.setMessageSender(whatsappSender);
        service.send(inv2);

        System.out.printf(Locale.US, "Calculated Total: %.2f%n", service.calculateTotal(inv2));
    }
}
