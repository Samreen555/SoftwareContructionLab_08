package mail;

import java.util.List;

public class MailClient {
    private final String username;
    private final MessageStorage storage;
    private final AuthenticationService authService;

    public MailClient(String username, MessageStorage storage, AuthenticationService authService) {
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("Username is required");
        }
        this.username = username;
        this.storage = storage;
        this.authService = authService;
    }

    public String getUsername() {
        return username;
    }

    public boolean isLoggedIn() {
        return authService.isLoggedIn(username);
    }

    public void sendMessage(String recipient, String subject, String body, MailServer server) {
        if (!isLoggedIn()) {
            throw new IllegalStateException("Please login first");
        }
        if (recipient == null || recipient.isBlank()) {
            throw new IllegalArgumentException("Recipient is required");
        }

        MailItem item = new MailItem(this.username, recipient, subject, body);
        server.routeMail(item);
    }

    public void receiveMessage(MailItem item) {
        if (item != null) {
            storage.saveMessage(username, item);
        }
    }

    public List<MailItem> getInbox() {
        return storage.getMessages(username);
    }

    public MailItem readMessage(int index) {
        List<MailItem> inbox = storage.getMessages(username);
        if (index < 0 || index >= inbox.size()) {
            throw new IllegalArgumentException("Invalid message index: " + index);
        }
        MailItem item = inbox.get(index);
        item.markRead();
        return item;
    }

    public int getUnreadCount() {
        return storage.getUnreadCount(username);
    }

    public boolean hasMessages() {
        return storage.hasMessages(username);
    }
}