package mail;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryMessageStorage implements MessageStorage {
    private final Map<String, List<MailItem>> userInboxes = new ConcurrentHashMap<>();

    @Override
    public void saveMessage(String username, MailItem message) {
        if (username == null || message == null) return;

        userInboxes.computeIfAbsent(username, k -> Collections.synchronizedList(new ArrayList<>()))
                .add(message);
    }

    @Override
    public List<MailItem> getMessages(String username) {
        if (username == null) return new ArrayList<>();

        List<MailItem> messages = userInboxes.get(username);
        return messages != null ?
                Collections.unmodifiableList(new ArrayList<>(messages)) :
                new ArrayList<>();
    }

    @Override
    public int getUnreadCount(String username) {
        List<MailItem> messages = userInboxes.get(username);
        if (messages == null) return 0;

        return (int) messages.stream()
                .filter(item -> !item.isRead())
                .count();
    }

    @Override
    public void clearMessages(String username) {
        userInboxes.remove(username);
    }

    @Override
    public boolean hasMessages(String username) {
        List<MailItem> messages = userInboxes.get(username);
        return messages != null && !messages.isEmpty();
    }
}