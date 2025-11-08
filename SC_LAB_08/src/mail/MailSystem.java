package mail;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
public class MailSystem {
    private final MailServer server;
    private final AuthenticationService authService;
    private final MessageStorage storage;
    private final NotificationService notificationService;
    private final MailUIService uiService;
    private final Map<String, MailClient> clients;
    private MailClient currentUser;

    public MailSystem() {
        this.authService = new SimpleAuthService();
        this.storage = new InMemoryMessageStorage();
        this.notificationService = new ConsoleNotificationService();
        this.uiService = new MailUIService();
        this.server = new MailServer(notificationService, authService);
        this.clients = new ConcurrentHashMap<>();

        initializeSampleClients();
    }

    private void initializeSampleClients() {
        String[] sampleUsers = {"alice", "bob", "charlie", "diana"};
        for (String user : sampleUsers) {
            MailClient client = new MailClient(user, storage, authService);
            clients.put(user, client);
        }
        uiService.displayMessage("✓ Mail system initialized with sample users");
    }

    public void start() {
        try {
            boolean running = true;

            while (running) {
                if (currentUser == null) {
                    running = showMainMenu();
                } else {
                    running = showUserMenu();
                }
            }
        } finally {
            uiService.close();
        }
    }

    private boolean showMainMenu() {
        uiService.displayMessage("\n=== MAIL SYSTEM ===");
        uiService.displayMessage("1. Login");
        uiService.displayMessage("2. Register");
        uiService.displayMessage("3. Exit");

        String choice = uiService.getInput("Choose option: ");

        switch (choice) {
            case "1": login(); break;
            case "2": register(); break;
            case "3":
                uiService.displayMessage("Goodbye!");
                return false;
            default:
                uiService.displayMessage("Invalid option");
        }
        return true;
    }

    private boolean showUserMenu() {
        uiService.displayMessage("\n=== MAIL SYSTEM - Logged in as: " + currentUser.getUsername() + " ===");
        uiService.displayMessage("1. Send Email");
        uiService.displayMessage("2. Check Inbox");
        uiService.displayMessage("3. Read Message");
        uiService.displayMessage("4. Logout");

        String choice = uiService.getInput("Choose option: ");

        switch (choice) {
            case "1": sendEmail(); break;
            case "2": checkInbox(); break;
            case "3": readMessage(); break;
            case "4": logout(); break;
            default:
                uiService.displayMessage("Invalid option");
        }
        return true;
    }

    private void login() {
        String username = uiService.getInput("Enter username: ").toLowerCase();

        MailClient client = clients.get(username);
        if (client == null) {
            uiService.displayMessage("User not found. Please register first.");
            return;
        }

        server.registerClient(client);
        currentUser = client;
    }

    private void register() {
        String username = uiService.getInput("Enter new username: ").toLowerCase();

        if (username.isBlank()) {
            uiService.displayMessage("Username cannot be empty");
            return;
        }

        if (clients.containsKey(username)) {
            uiService.displayMessage("Username already exists");
            return;
        }

        MailClient newClient = new MailClient(username, storage, authService);
        clients.put(username, newClient);
        ((SimpleAuthService) authService).registerUser(username);
        uiService.displayMessage("✓ Account created for " + username);
    }

    private void logout() {
        if (currentUser != null) {
            server.deregisterClient(currentUser.getUsername());
            currentUser = null;
        }
    }

    private void sendEmail() {
        String recipient = uiService.getInput("To: ").toLowerCase();
        String subject = uiService.getInput("Subject: ");
        String body = uiService.getInput("Body: ");

        try {
            currentUser.sendMessage(recipient, subject, body, server);
            uiService.displayMessage("✓ Message sent to " + recipient);
        } catch (Exception e) {
            uiService.displayMessage("Error: " + e.getMessage());
        }
    }

    private void checkInbox() {
        uiService.displayInbox(currentUser);
    }

    private void readMessage() {
        if (!currentUser.hasMessages()) {
            uiService.displayMessage("No messages in inbox");
            return;
        }

        uiService.displayInbox(currentUser);
        int index = uiService.getIntInput("Enter message number to read: ");

        try {
            MailItem message = currentUser.readMessage(index);
            uiService.displayMessage(message);
        } catch (IllegalArgumentException e) {
            uiService.displayMessage("Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        MailSystem mailSystem = new MailSystem();
        mailSystem.start();
    }
}