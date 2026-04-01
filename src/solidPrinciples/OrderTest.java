package solidPrinciples;

public class OrderTest {
    public static void main(String[] args) {
        Order order = new OrderAction();
        InvoiceService invoiceService = new PdfInvoiceService();
        NotificationService notificationService = new EmailNotificationService();

        OrderProcessor processor = new OrderProcessor(order, invoiceService, notificationService);
        processor.process(10.0, 2, "John Doe", "123 Main St", "order_123.pdf", "johndoe@example.com");
    }
}
