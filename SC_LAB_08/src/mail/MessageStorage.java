package mail;

import java.util.List;

public interface MessageStorage {
    void saveMessage(String username, MailItem message);
    List<MailItem> getMessages(String username);
    int getUnreadCount(String username);
    void clearMessages(String username);
    boolean hasMessages(String username);
}