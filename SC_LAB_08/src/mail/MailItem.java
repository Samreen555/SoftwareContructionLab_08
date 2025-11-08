package mail;

import java.time.LocalDateTime;

public class MailItem {
    private final String sender;
    private final String recipient;
    private final String subject;
    private final String body;
    private final LocalDateTime timestamp;
    private boolean read = false;

    public MailItem(String sender, String recipient, String subject, String body) {
        if (sender == null || recipient == null)
            throw new IllegalArgumentException("sender and recipient required");

        this.sender = sender;
        this.recipient = recipient;
        this.subject = subject == null ? "" : subject;
        this.body = body == null ? "" : body;
        this.timestamp = LocalDateTime.now();
    }

    public String getSender() { return sender; }
    public String getRecipient() { return recipient; }
    public String getSubject() { return subject; }
    public String getBody() { return body; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public boolean isRead() { return read; }

    public void markRead() { this.read = true; }

    @Override
    public String toString() {
        return String.format("[%s] From: %s To: %s | Subject: %s",
                timestamp, sender, recipient, subject);
    }
}