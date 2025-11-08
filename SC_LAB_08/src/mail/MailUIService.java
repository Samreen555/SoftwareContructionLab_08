package mail;

import java.util.List;
import java.util.Scanner;

public class MailUIService {
    private final Scanner scanner;

    public MailUIService() {
        this.scanner = new Scanner(System.in);
    }

    public void displayInbox(MailClient client) {
        if (client == null) return;

        List<MailItem> inbox = client.getInbox();
        int unreadCount = client.getUnreadCount();

        System.out.println("\n=== " + client.getUsername() + "'s Inbox (" + unreadCount + " unread) ===");

        if (!client.hasMessages()) {
            System.out.println("No messages in inbox");
            return;
        }

        for (int i = 0; i < inbox.size(); i++) {
            MailItem item = inbox.get(i);
            String status = item.isRead() ? "READ" : "UNREAD";
            String preview = item.getBody().length() > 30 ?
                    item.getBody().substring(0, 30) + "..." : item.getBody();

            System.out.printf("[%d] %-6s | From: %-10s | Subject: %-20s | %s%n",
                    i, status, item.getSender(), item.getSubject(), preview);
        }
    }

    public void displayMessage(MailItem message) {
        if (message == null) {
            System.out.println("Message not found");
            return;
        }

        System.out.println("\n" + "=".repeat(50));
        System.out.println("FROM:    " + message.getSender());
        System.out.println("TO:      " + message.getRecipient());
        System.out.println("TIME:    " + message.getTimestamp());
        System.out.println("SUBJECT: " + message.getSubject());
        System.out.println("-".repeat(50));
        System.out.println(message.getBody());
        System.out.println("=".repeat(50));
    }

    public String getInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    public int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number");
            }
        }
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }

    public void close() {
        scanner.close();
    }
}