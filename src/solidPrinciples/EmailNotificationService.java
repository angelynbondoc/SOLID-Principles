package solidPrinciples;

public class EmailNotificationService implements NotificationService {
	@Override
    public void sendNotification(String recipient) {
        System.out.println("Email notification sent to: " + recipient);
    }
}
