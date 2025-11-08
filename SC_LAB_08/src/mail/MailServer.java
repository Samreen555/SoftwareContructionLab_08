package mail;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class MailServer {
    private final Map<String, MailClient> clients = new ConcurrentHashMap<>();
    private final NotificationService notificationService;
    private final AuthenticationService authService;

    public MailServer(NotificationService notificationService, AuthenticationService authService) {
        this.notificationService = notificationService;
        this.authService = authService;
    }

    public void registerClient(MailClient client) {
        if (client == null) return;

        String username = client.getUsername();
        clients.put(username, client);

        if (authService.login(username)) {
            notificationService.notifyLogin(username);
        }
    }

    public void deregisterClient(String username) {
        if (username != null) {
            clients.remove(username);
            authService.logout(username);
            notificationService.notifyLogout(username);
        }
    }

    public boolean isClientRegistered(String username) {
        return clients.containsKey(username);
    }

    public void routeMail(MailItem item) {
        if (item == null) {
            throw new IllegalArgumentException("Mail item cannot be null");
        }

        MailClient recipient = clients.get(item.getRecipient());

        if (recipient == null) {
            // Delivery failure handling
            notificationService.notifyDeliveryFailure(item.getSender(), item.getRecipient());

            // Bounce message to sender
            bounceMessageToSender(item);
            return;
        }

        // Successful delivery
        recipient.receiveMessage(item);
        notificationService.notifyNewMessage(item.getRecipient(), item);
    }

    private void bounceMessageToSender(MailItem originalItem) {
        MailClient sender = clients.get(originalItem.getSender());
        if (sender != null) {
            MailItem bounce = new MailItem(
                    "MAILER-DAEMON",
                    originalItem.getSender(),
                    "Delivery Failed: " + originalItem.getRecipient(),
                    "The message could not be delivered to: " + originalItem.getRecipient() +
                            "\nRecipient not found or not registered."
            );
            sender.receiveMessage(bounce);
            notificationService.notifyNewMessage(originalItem.getSender(), bounce);
        }
    }
}