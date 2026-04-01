package solidPrinciples;

public class OrderProcessor {
    private final Order order;
    private final InvoiceService invoiceService;
    private final NotificationService notificationService;

    public OrderProcessor(Order order, InvoiceService invoiceService, NotificationService notificationService) {
        this.order = order;
        this.invoiceService = invoiceService;
        this.notificationService = notificationService;
    }

    public void process(double price, int quantity, String customerName, String address, String invoiceFile, String recipient) {
        order.calculateTotal(price, quantity);
        order.placeOrder(customerName, address);
        invoiceService.generateInvoice(invoiceFile);
        notificationService.sendNotification(recipient);
    }
}