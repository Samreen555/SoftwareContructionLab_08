package mail;

public interface NotificationService {
    void notifyNewMessage(String username, MailItem message);
    void notifyDeliveryFailure(String sender, String recipient);
    void notifyLogin(String username);
    void notifyLogout(String username);
}