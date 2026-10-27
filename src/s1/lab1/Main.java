package s1.lab1;

import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        // Invoice 1: INV-1
        Invoice inv1 = new Invoice("INV-1", "lina@uni.edu");
        inv1.addItem("Book", 100.0, 2);

        inv1.printInvoice();
        inv1.saveToDatabase("DATABASE");
        System.out.println("DATABASE: " + Invoice.DATABASE);
        System.out.println("FILES: " + Invoice.FILES);
        inv1.sendEmail();
        inv1.sendwhatsapp();
        System.out.printf(Locale.US, "Calculated Total: %.2f%n%n", inv1.calculateTotal());

        // Invoice 2: INV-2
        Invoice inv2 = new Invoice("INV-2", "khalid@uni.edu");
        inv2.addItem("Laptop", 1200.0, 1);

        inv2.printInvoice();
        inv2.saveToDatabase("FILES");
        System.out.println("DATABASE: " + Invoice.DATABASE);
        System.out.println("FILES: " + Invoice.FILES);
        inv2.sendEmail();
        inv2.sendwhatsapp();
        System.out.printf(Locale.US, "Calculated Total: %.2f%n", inv2.calculateTotal());
    }
}
