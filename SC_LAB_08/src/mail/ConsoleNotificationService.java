package mail;

public class ConsoleNotificationService implements NotificationService {

    @Override
    public void notifyNewMessage(String username, MailItem message) {
        System.out.println("New message for " + username + " from " + message.getSender());
        System.out.println("   Subject: " + message.getSubject());
    }

    @Override
    public void notifyDeliveryFailure(String sender, String recipient) {
        System.out.println("Delivery failed from " + sender + " to " + recipient);
    }

    @Override
    public void notifyLogin(String username) {
        System.out.println("✓ " + username + " logged in successfully");
    }

    @Override
    public void notifyLogout(String username) {
        System.out.println("✓ " + username + " logged out");
    }
}